package app.morphe.extension.newx.theme;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;

import java.util.WeakHashMap;

/**
 * Lightweight, non-interactive {@link android.view.ViewOverlay} renderer for NewX appearance
 * effects:
 * <ul>
 *     <li><b>X iOS UI (2026 redesign)</b> ({@code newx.theme.ios_ui}): edge-to-edge transparent
 *     system bars, floating bottom glass capsule specular rim & soft halo framing, and API 31+
 *     window blur on sheets.</li>
 *     <li><b>Noisy texture</b> ({@code newx.theme.noisy_texture}): seamless tileable monochrome
 *     film-grain noise overlaid across the app surface without intercepting touches or layout.</li>
 *     <li><b>Liquid Glass</b> ({@code newx.theme.liquid_glass}): delicate luminous specular edge
 *     sheen framing top/bottom translucent bars and optional API 31+ window blur on sheets.</li>
 *     <li><b>Snapchat+ ambient edge glaze</b>: subtle top/bottom edge-only aura for multi-tone
 *     presets such as Wicked (rose-to-emerald), leaving the center feed completely clear.</li>
 * </ul>
 */
public final class SurfaceEffectsOverlay {
    private static final int NOISE_TILE_SIZE = 128;
    private static final int NOISE_SEED = 0x51A7C0DE;
    private static final int SHEET_BLUR_RADIUS_PX = 36;

    private static final WeakHashMap<Activity, Attachment> ATTACHMENTS = new WeakHashMap<>();
    private static boolean installed;
    private static Bitmap cachedNoiseTile;

    private SurfaceEffectsOverlay() {
    }

    /** Registers once on the host {@link Application} to keep overlays synced across activities. */
    public static synchronized void install(Context context) {
        if (installed || context == null) return;
        Context appContext = context.getApplicationContext();
        if (!(appContext instanceof Application application)) return;

        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() {
            @Override
            public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
            }

            @Override
            public void onActivityStarted(Activity activity) {
                syncActivity(activity);
            }

            @Override
            public void onActivityResumed(Activity activity) {
                syncActivity(activity);
            }

            @Override
            public void onActivityPaused(Activity activity) {
            }

            @Override
            public void onActivityStopped(Activity activity) {
            }

            @Override
            public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            }

            @Override
            public void onActivityDestroyed(Activity activity) {
                detachActivity(activity);
            }
        });
        installed = true;
    }

    /** Applies OS window backdrop blur on API 31+ dialogs/sheets when Liquid Glass or X iOS UI is active. */
    public static void applyDialogWindowBlur(Window window) {
        if (window == null) return;
        if (!DynamicColorPalette.isLiquidGlassEnabled() && !DynamicColorPalette.isIosUiEnabled()) {
            return;
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            try {
                window.addFlags(WindowManager.LayoutParams.FLAG_BLUR_BEHIND);
                window.setBackgroundBlurRadius(SHEET_BLUR_RADIUS_PX);
            } catch (RuntimeException ignored) {
                // Some OEM ROMs throw if blur is unsupported on a specific window type.
            }
        }
    }

    /** Refreshes the active overlay drawable on {@code activity} based on current settings. */
    public static void syncActivity(Activity activity) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) return;
        Window window = activity.getWindow();
        if (window == null) return;
        View decorView = window.getDecorView();
        if (decorView == null) return;

        boolean iosUi = DynamicColorPalette.isIosUiEnabled();
        boolean noisyTexture = DynamicColorPalette.isNoisyTextureEnabled();
        boolean liquidGlass = DynamicColorPalette.isLiquidGlassEnabled();
        SnapchatThemePreset preset = DynamicColorPalette.activePreset();
        boolean hasAmbientGlaze = preset != null
                && (preset.ambientTopTint() != 0 || preset.ambientBottomTint() != 0);

        if (iosUi) {
            applyEdgeToEdgeSystemBars(window);
        }

        if (!iosUi && !noisyTexture && !liquidGlass && !hasAmbientGlaze) {
            detachActivity(activity);
            return;
        }

        boolean isDark = TwitterTheme.fromContext(activity).isDark();
        int accent = preset != null
                ? preset.variant(isDark).primary
                : TwitterTheme.accent(activity).primaryColor();
        int topTint = hasAmbientGlaze ? preset.ambientTopTint() : 0;
        int bottomTint = hasAmbientGlaze ? preset.ambientBottomTint() : 0;
        int bottomInsetPx = resolveBottomSystemInset(decorView);

        Attachment attachment = ATTACHMENTS.get(activity);
        if (attachment == null || attachment.decorView != decorView) {
            detachActivity(activity);
            EffectDrawable drawable = new EffectDrawable(
                    iosUi,
                    noisyTexture,
                    liquidGlass,
                    isDark,
                    accent,
                    topTint,
                    bottomTint,
                    activity.getResources().getDisplayMetrics().density,
                    bottomInsetPx
            );
            drawable.setBounds(0, 0, decorView.getWidth(), decorView.getHeight());
            decorView.getOverlay().add(drawable);

            View.OnLayoutChangeListener listener = (v, left, top, right, bottom, ol, ot, or, ob) -> {
                drawable.setBottomInset(resolveBottomSystemInset(v));
                drawable.setBounds(0, 0, right - left, bottom - top);
                drawable.invalidateSelf();
            };
            decorView.addOnLayoutChangeListener(listener);
            ATTACHMENTS.put(activity, new Attachment(decorView, drawable, listener));
        } else {
            attachment.drawable.update(
                    iosUi,
                    noisyTexture,
                    liquidGlass,
                    isDark,
                    accent,
                    topTint,
                    bottomTint,
                    bottomInsetPx
            );
            attachment.drawable.setBounds(0, 0, decorView.getWidth(), decorView.getHeight());
            decorView.invalidate();
        }
    }

    @SuppressWarnings("deprecation")
    private static void applyEdgeToEdgeSystemBars(Window window) {
        try {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarColor(Color.TRANSPARENT);
            window.setNavigationBarColor(Color.TRANSPARENT);
        } catch (RuntimeException ignored) {
            // Keep host window configuration intact on ROMs that restrict bar color changes.
        }
    }

    @SuppressWarnings("deprecation")
    private static int resolveBottomSystemInset(View view) {
        if (view == null) return 0;
        WindowInsets insets = view.getRootWindowInsets();
        if (insets == null) return 0;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            return insets.getInsets(WindowInsets.Type.navigationBars()).bottom;
        }
        return insets.getSystemWindowInsetBottom();
    }

    private static void detachActivity(Activity activity) {
        if (activity == null) return;
        Attachment attachment = ATTACHMENTS.remove(activity);
        if (attachment == null) return;
        attachment.decorView.removeOnLayoutChangeListener(attachment.layoutListener);
        attachment.decorView.getOverlay().remove(attachment.drawable);
    }

    /**
     * Generates a seamless 128x128 tileable monochrome film-grain ARGB array.
     * Pure deterministic PRNG (xorshift32) with zero Android dependencies so it is unit-testable.
     */
    static int[] generateNoisePixels(int size, int seed) {
        int[] pixels = new int[size * size];
        int state = seed != 0 ? seed : 0x13579BDF;
        for (int i = 0; i < pixels.length; i++) {
            state ^= (state << 13);
            state ^= (state >>> 17);
            state ^= (state << 5);
            // Map to balanced bright/dark grain speckles with subtle organic alpha distribution.
            int sample = state & 0xFF;
            int magnitude = (state >>> 8) & 0xFF;
            // ~55% of pixels carry subtle visible grain; rest stay transparent for natural texture.
            if (magnitude < 115) {
                pixels[i] = 0x00000000;
            } else {
                boolean bright = (sample & 1) == 0;
                int intensity = bright ? (210 + (sample & 0x2D)) : (18 + (sample & 0x2A));
                // Subtle alpha in [8..22] (~3% to ~8.6%) for tactile matte/film-grain feel.
                int alpha = 8 + ((magnitude - 115) * 14) / 140;
                pixels[i] = (alpha << 24) | (intensity << 16) | (intensity << 8) | intensity;
            }
        }
        return pixels;
    }

    private static synchronized Bitmap noiseTile() {
        if (cachedNoiseTile != null && !cachedNoiseTile.isRecycled()) {
            return cachedNoiseTile;
        }
        int[] pixels = generateNoisePixels(NOISE_TILE_SIZE, NOISE_SEED);
        cachedNoiseTile = Bitmap.createBitmap(
                pixels,
                NOISE_TILE_SIZE,
                NOISE_TILE_SIZE,
                Bitmap.Config.ARGB_8888
        );
        return cachedNoiseTile;
    }

    private static final class Attachment {
        final View decorView;
        final EffectDrawable drawable;
        final View.OnLayoutChangeListener layoutListener;

        Attachment(View decorView, EffectDrawable drawable, View.OnLayoutChangeListener listener) {
            this.decorView = decorView;
            this.drawable = drawable;
            this.layoutListener = listener;
        }
    }

    private static final class EffectDrawable extends Drawable {
        private final Paint noisePaint = new Paint();
        private final Paint ambientPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint glassSheenPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint glassRimPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint iosCapsuleFillPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint iosCapsuleRimPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final RectF iosCapsuleRect = new RectF();
        private final float density;

        private boolean iosUi;
        private boolean noisyTexture;
        private boolean liquidGlass;
        private boolean isDark;
        private int accent;
        private int ambientTopTint;
        private int ambientBottomTint;
        private int bottomInsetPx;
        private int cachedHeight = -1;
        private int cachedWidth = -1;

        EffectDrawable(
                boolean iosUi,
                boolean noisyTexture,
                boolean liquidGlass,
                boolean isDark,
                int accent,
                int ambientTopTint,
                int ambientBottomTint,
                float density,
                int bottomInsetPx
        ) {
            this.density = density > 0f ? density : 1f;
            this.iosUi = iosUi;
            this.noisyTexture = noisyTexture;
            this.liquidGlass = liquidGlass;
            this.isDark = isDark;
            this.accent = accent;
            this.ambientTopTint = ambientTopTint;
            this.ambientBottomTint = ambientBottomTint;
            this.bottomInsetPx = Math.max(0, bottomInsetPx);

            // Keep pixel grain crisp rather than blurred when repeated.
            this.noisePaint.setFilterBitmap(false);
            this.noisePaint.setDither(false);
            this.iosCapsuleRimPaint.setStyle(Paint.Style.STROKE);
            if (noisyTexture) {
                ensureNoiseShader();
            }
        }

        void setBottomInset(int bottomInsetPx) {
            int clamped = Math.max(0, bottomInsetPx);
            if (this.bottomInsetPx != clamped) {
                this.bottomInsetPx = clamped;
                this.cachedHeight = -1;
            }
        }

        void update(
                boolean iosUi,
                boolean noisyTexture,
                boolean liquidGlass,
                boolean isDark,
                int accent,
                int ambientTopTint,
                int ambientBottomTint,
                int bottomInsetPx
        ) {
            int clampedInset = Math.max(0, bottomInsetPx);
            boolean changed = this.iosUi != iosUi
                    || this.noisyTexture != noisyTexture
                    || this.liquidGlass != liquidGlass
                    || this.isDark != isDark
                    || this.accent != accent
                    || this.ambientTopTint != ambientTopTint
                    || this.ambientBottomTint != ambientBottomTint
                    || this.bottomInsetPx != clampedInset;
            if (!changed) return;

            this.iosUi = iosUi;
            this.noisyTexture = noisyTexture;
            this.liquidGlass = liquidGlass;
            this.isDark = isDark;
            this.accent = accent;
            this.ambientTopTint = ambientTopTint;
            this.ambientBottomTint = ambientBottomTint;
            this.bottomInsetPx = clampedInset;
            if (noisyTexture) {
                ensureNoiseShader();
            }
            this.cachedHeight = -1;
            this.cachedWidth = -1;
            invalidateSelf();
        }

        private void ensureNoiseShader() {
            if (noisePaint.getShader() == null) {
                Bitmap tile = noiseTile();
                noisePaint.setShader(new BitmapShader(tile, Shader.TileMode.REPEAT, Shader.TileMode.REPEAT));
            }
        }

        @Override
        protected void onBoundsChange(Rect bounds) {
            super.onBoundsChange(bounds);
            rebuildShaders(bounds.width(), bounds.height());
        }

        private void rebuildShaders(int width, int height) {
            if (width <= 0 || height <= 0) return;
            if (width == cachedWidth && height == cachedHeight) return;
            cachedWidth = width;
            cachedHeight = height;

            if (ambientTopTint != 0 || ambientBottomTint != 0) {
                int topColor = scaleAlpha(ambientTopTint, isDark ? 1.0f : 0.60f);
                int bottomColor = scaleAlpha(ambientBottomTint, isDark ? 1.0f : 0.55f);
                ambientPaint.setShader(new LinearGradient(
                        0f, 0f, 0f, height,
                        new int[]{topColor, 0x00000000, 0x00000000, bottomColor},
                        new float[]{0.0f, 0.17f, 0.83f, 1.0f},
                        Shader.TileMode.CLAMP
                ));
            } else {
                ambientPaint.setShader(null);
            }

            boolean glass = liquidGlass || iosUi;
            if (glass) {
                int specularTop = SnapchatThemePreset.withAlpha(
                        SnapchatThemePreset.blendArgb(0xFFFFFFFF, accent, iosUi ? 0.10f : 0.18f),
                        iosUi ? (isDark ? 0x24 : 0x38) : (isDark ? 0x1E : 0x30)
                );
                int specularBottom = SnapchatThemePreset.withAlpha(
                        SnapchatThemePreset.blendArgb(0xFFFFFFFF, accent, iosUi ? 0.14f : 0.24f),
                        iosUi ? (isDark ? 0x20 : 0x2E) : (isDark ? 0x18 : 0x26)
                );
                glassSheenPaint.setShader(new LinearGradient(
                        0f, 0f, 0f, height,
                        new int[]{specularTop, 0x00FFFFFF, 0x00FFFFFF, specularBottom},
                        new float[]{0.0f, 0.11f, 0.88f, 1.0f},
                        Shader.TileMode.CLAMP
                ));
                int rimEdge = SnapchatThemePreset.withAlpha(
                        SnapchatThemePreset.blendArgb(0xFFFFFFFF, accent, iosUi ? 0.12f : 0.20f),
                        iosUi ? (isDark ? 0x58 : 0x7E) : (isDark ? 0x42 : 0x64)
                );
                glassRimPaint.setShader(new LinearGradient(
                        0f, 0f, width, 0f,
                        new int[]{0x00FFFFFF, rimEdge, 0x00FFFFFF},
                        new float[]{0.0f, 0.5f, 1.0f},
                        Shader.TileMode.CLAMP
                ));
            } else {
                glassSheenPaint.setShader(null);
                glassRimPaint.setShader(null);
            }

            if (iosUi) {
                float horizontalMargin = 14f * density;
                float capsuleHeight = 56f * density;
                float bottomMargin = Math.max(bottomInsetPx, Math.round(10f * density)) + 6f * density;
                float bottom = height - bottomMargin;
                float top = bottom - capsuleHeight;
                iosCapsuleRect.set(horizontalMargin, top, width - horizontalMargin, bottom);

                int topHighlight = SnapchatThemePreset.withAlpha(
                        0xFFFFFFFF,
                        isDark ? 0x1C : 0x3A
                );
                int bottomTintGlass = SnapchatThemePreset.withAlpha(
                        SnapchatThemePreset.blendArgb(isDark ? 0xFF14181F : 0xFFFFFFFF, accent, 0.08f),
                        isDark ? 0x16 : 0x1E
                );
                iosCapsuleFillPaint.setShader(new LinearGradient(
                        0f, top, 0f, bottom,
                        new int[]{topHighlight, 0x00FFFFFF, bottomTintGlass},
                        new float[]{0.0f, 0.45f, 1.0f},
                        Shader.TileMode.CLAMP
                ));

                int rimTop = SnapchatThemePreset.withAlpha(
                        SnapchatThemePreset.blendArgb(0xFFFFFFFF, accent, 0.12f),
                        isDark ? 0x66 : 0x9E
                );
                int rimBottom = SnapchatThemePreset.withAlpha(
                        0xFFFFFFFF,
                        isDark ? 0x24 : 0x44
                );
                iosCapsuleRimPaint.setStrokeWidth(Math.max(1f, 1.1f * density));
                iosCapsuleRimPaint.setShader(new LinearGradient(
                        0f, top, 0f, bottom,
                        new int[]{rimTop, rimBottom},
                        null,
                        Shader.TileMode.CLAMP
                ));
            } else {
                iosCapsuleFillPaint.setShader(null);
                iosCapsuleRimPaint.setShader(null);
            }
        }

        @Override
        public void draw(Canvas canvas) {
            Rect bounds = getBounds();
            if (bounds.isEmpty()) return;
            rebuildShaders(bounds.width(), bounds.height());

            if (ambientPaint.getShader() != null) {
                canvas.drawRect(bounds, ambientPaint);
            }
            if ((liquidGlass || iosUi) && glassSheenPaint.getShader() != null) {
                canvas.drawRect(bounds, glassSheenPaint);
                // Hairline specular glass refraction rim along the top viewport edge.
                float rimHeight = Math.max(1f, density);
                canvas.drawRect(bounds.left, bounds.top, bounds.right, bounds.top + rimHeight, glassRimPaint);
            }
            if (iosUi && iosCapsuleFillPaint.getShader() != null && iosCapsuleRect.width() > 0f) {
                float cornerRadius = iosCapsuleRect.height() * 0.5f;
                canvas.drawRoundRect(iosCapsuleRect, cornerRadius, cornerRadius, iosCapsuleFillPaint);
                canvas.drawRoundRect(iosCapsuleRect, cornerRadius, cornerRadius, iosCapsuleRimPaint);
            }
            if (noisyTexture) {
                ensureNoiseShader();
                noisePaint.setAlpha(isDark ? 255 : 210);
                canvas.drawRect(bounds, noisePaint);
            }
        }

        @Override
        public void setAlpha(int alpha) {
            noisePaint.setAlpha(alpha);
        }

        @Override
        public void setColorFilter(ColorFilter colorFilter) {
            noisePaint.setColorFilter(colorFilter);
        }

        @Override
        @SuppressWarnings("deprecation")
        public int getOpacity() {
            return PixelFormat.TRANSLUCENT;
        }

        private static int scaleAlpha(int argb, float factor) {
            int alpha = Math.round(((argb >>> 24) & 0xFF) * factor);
            return SnapchatThemePreset.withAlpha(argb, Math.max(0, Math.min(255, alpha)));
        }
    }
}
