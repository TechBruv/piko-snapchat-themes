package app.morphe.extension.newx.theme;

/**
 * Curated Snapchat+ inspired color theme presets for NewX, including the Wicked (rose-to-emerald)
 * theme. Each preset defines matched light and dark palettes covering all 17 Compose Horizon
 * tokens, XDS chrome/foreground colors, Piko settings colors, and a 13-step primary accent ramp
 * without requiring Android 12+ Material You resources.
 */
public enum SnapchatThemePreset {
    WICKED(
            "wicked",
            // Light mode: crisp pearl-sage base, soft Glinda rose top chrome, Elphaba emerald accent.
            new Variant(
                    /* primary */ 0xFF248A18,
                    /* onPrimary */ 0xFFFFFFFF,
                    /* link */ 0xFFB03471,
                    /* primaryText */ 0xFF122312,
                    /* secondaryText */ 0xFF4B614C,
                    /* surface */ 0xFFF5FBF4,
                    /* elevated */ 0xFFE6F3E4,
                    /* variant */ 0xFFF4DCE8,
                    /* chrome */ 0xFFF3D5E4,
                    /* unread */ 0xFFF6D6E6,
                    /* divider */ 0xFFCEE0CC,
                    /* outline */ 0xFFB45B84
            ),
            // Dark mode: sampled from Snapchat+ Wicked — berry-rose header/chrome (#5B2340/#B85C81),
            // deep forest-emerald body (#122411), elevated emerald cards (#1B3518), vivid emerald FAB (#46D42E).
            new Variant(
                    /* primary */ 0xFF46D42E,
                    /* onPrimary */ 0xFF062104,
                    /* link */ 0xFFE86FA8,
                    /* primaryText */ 0xFFF6FBF5,
                    /* secondaryText */ 0xFFADC2AA,
                    /* surface */ 0xFF122411,
                    /* elevated */ 0xFF1B3518,
                    /* variant */ 0xFF3E1F32,
                    /* chrome */ 0xFF5B2340,
                    /* unread */ 0xFF4A1E37,
                    /* divider */ 0xFF2A4728,
                    /* outline */ 0xFFB85C81
            ),
            /* ambientTopTint */ 0x2AB85C81,
            /* ambientBottomTint */ 0x26268A18
    ),
    COTTON_CANDY(
            "cotton_candy",
            new Variant(
                    /* primary */ 0xFFE13C94,
                    /* onPrimary */ 0xFFFFFFFF,
                    /* link */ 0xFF2797D6,
                    /* primaryText */ 0xFF271529,
                    /* secondaryText */ 0xFF6B516E,
                    /* surface */ 0xFFFFF6FB,
                    /* elevated */ 0xFFFCE8F4,
                    /* variant */ 0xFFE3F4FF,
                    /* chrome */ 0xFFFDE4F2,
                    /* unread */ 0xFFDDF2FF,
                    /* divider */ 0xFFF0CFE3,
                    /* outline */ 0xFFE489BE
            ),
            new Variant(
                    /* primary */ 0xFFFF7AC6,
                    /* onPrimary */ 0xFF33061F,
                    /* link */ 0xFF7AD7FF,
                    /* primaryText */ 0xFFFDF2F8,
                    /* secondaryText */ 0xFFC5B0CC,
                    /* surface */ 0xFF171221,
                    /* elevated */ 0xFF231B31,
                    /* variant */ 0xFF2C2240,
                    /* chrome */ 0xFF221830,
                    /* unread */ 0xFF352248,
                    /* divider */ 0xFF342947,
                    /* outline */ 0xFFC87BB0
            ),
            /* ambientTopTint */ 0x1FFF7AC6,
            /* ambientBottomTint */ 0x1C7AD7FF
    ),
    BLACK_CHERRY(
            "black_cherry",
            new Variant(
                    /* primary */ 0xFFC41E4A,
                    /* onPrimary */ 0xFFFFFFFF,
                    /* link */ 0xFFB31740,
                    /* primaryText */ 0xFF2B0D16,
                    /* secondaryText */ 0xFF754956,
                    /* surface */ 0xFFFFF5F7,
                    /* elevated */ 0xFFFAE3E8,
                    /* variant */ 0xFFF6D4DC,
                    /* chrome */ 0xFFF8DCE3,
                    /* unread */ 0xFFFBD4DE,
                    /* divider */ 0xFFEAC5CE,
                    /* outline */ 0xFFD6738E
            ),
            new Variant(
                    /* primary */ 0xFFFF4D79,
                    /* onPrimary */ 0xFF2D040E,
                    /* link */ 0xFFFF7094,
                    /* primaryText */ 0xFFFCEEF1,
                    /* secondaryText */ 0xFFC79EA9,
                    /* surface */ 0xFF160A0E,
                    /* elevated */ 0xFF261118,
                    /* variant */ 0xFF331620,
                    /* chrome */ 0xFF240F16,
                    /* unread */ 0xFF421726,
                    /* divider */ 0xFF3B1E28,
                    /* outline */ 0xFFC25775
            ),
            /* ambientTopTint */ 0x1CC41E4A,
            /* ambientBottomTint */ 0x00000000
    ),
    LAVENDER_FIELD(
            "lavender_field",
            new Variant(
                    /* primary */ 0xFF7C4DFF,
                    /* onPrimary */ 0xFFFFFFFF,
                    /* link */ 0xFF6B3EEB,
                    /* primaryText */ 0xFF1E1533,
                    /* secondaryText */ 0xFF5E527A,
                    /* surface */ 0xFFF9F6FF,
                    /* elevated */ 0xFFEFE8FF,
                    /* variant */ 0xFFE5DBFF,
                    /* chrome */ 0xFFECE4FF,
                    /* unread */ 0xFFE6DBFF,
                    /* divider */ 0xFFD9CCF5,
                    /* outline */ 0xFFA68CEB
            ),
            new Variant(
                    /* primary */ 0xFFB58CFF,
                    /* onPrimary */ 0xFF1F0A47,
                    /* link */ 0xFFC7A8FF,
                    /* primaryText */ 0xFFF5F1FF,
                    /* secondaryText */ 0xFFB2A8CE,
                    /* surface */ 0xFF13101F,
                    /* elevated */ 0xFF1E1930,
                    /* variant */ 0xFF282140,
                    /* chrome */ 0xFF1C172E,
                    /* unread */ 0xFF312650,
                    /* divider */ 0xFF2F2847,
                    /* outline */ 0xFF9378CC
            ),
            /* ambientTopTint */ 0x1AB58CFF,
            /* ambientBottomTint */ 0x00000000
    ),
    MIDNIGHT(
            "midnight",
            new Variant(
                    /* primary */ 0xFF1B66D6,
                    /* onPrimary */ 0xFFFFFFFF,
                    /* link */ 0xFF155BC4,
                    /* primaryText */ 0xFF0E1A30,
                    /* secondaryText */ 0xFF4E607D,
                    /* surface */ 0xFFF4F8FF,
                    /* elevated */ 0xFFE5EEFF,
                    /* variant */ 0xFFD9E6FF,
                    /* chrome */ 0xFFE2ECFF,
                    /* unread */ 0xFFD6E7FF,
                    /* divider */ 0xFFC7D7F2,
                    /* outline */ 0xFF7CA4DE
            ),
            new Variant(
                    /* primary */ 0xFF5BA4FF,
                    /* onPrimary */ 0xFF041D3D,
                    /* link */ 0xFF7AB8FF,
                    /* primaryText */ 0xFFEEF4FF,
                    /* secondaryText */ 0xFF95A7C7,
                    /* surface */ 0xFF0B1020,
                    /* elevated */ 0xFF131B33,
                    /* variant */ 0xFF1A2545,
                    /* chrome */ 0xFF10182E,
                    /* unread */ 0xFF1B2E59,
                    /* divider */ 0xFF202D4F,
                    /* outline */ 0xFF5A7DB8
            ),
            /* ambientTopTint */ 0x1A5BA4FF,
            /* ambientBottomTint */ 0x00000000
    ),
    MINT(
            "mint",
            new Variant(
                    /* primary */ 0xFF0B9E70,
                    /* onPrimary */ 0xFFFFFFFF,
                    /* link */ 0xFF088C62,
                    /* primaryText */ 0xFF0D261F,
                    /* secondaryText */ 0xFF4A7065,
                    /* surface */ 0xFFF2FDF9,
                    /* elevated */ 0xFFE0F7EE,
                    /* variant */ 0xFFD1F2E6,
                    /* chrome */ 0xFFDCF5EC,
                    /* unread */ 0xFFCFF5E7,
                    /* divider */ 0xFFC0E6D8,
                    /* outline */ 0xFF6CC2A5
            ),
            new Variant(
                    /* primary */ 0xFF3EE6B0,
                    /* onPrimary */ 0xFF03291D,
                    /* link */ 0xFF66F0C4,
                    /* primaryText */ 0xFFECFFF9,
                    /* secondaryText */ 0xFF93BFB2,
                    /* surface */ 0xFF0C1916,
                    /* elevated */ 0xFF142722,
                    /* variant */ 0xFF1B342E,
                    /* chrome */ 0xFF11241F,
                    /* unread */ 0xFF173E33,
                    /* divider */ 0xFF213C35,
                    /* outline */ 0xFF57A88E
            ),
            /* ambientTopTint */ 0x183EE6B0,
            /* ambientBottomTint */ 0x00000000
    ),
    SUNSET(
            "sunset",
            new Variant(
                    /* primary */ 0xFFE05228,
                    /* onPrimary */ 0xFFFFFFFF,
                    /* link */ 0xFFD1451D,
                    /* primaryText */ 0xFF2E1610,
                    /* secondaryText */ 0xFF7A564C,
                    /* surface */ 0xFFFFF8F4,
                    /* elevated */ 0xFFFDEBE2,
                    /* variant */ 0xFFFADFD2,
                    /* chrome */ 0xFFFCE6DA,
                    /* unread */ 0xFFFFE0D1,
                    /* divider */ 0xFFF0D0C0,
                    /* outline */ 0xFFE5977B
            ),
            new Variant(
                    /* primary */ 0xFFFF7B54,
                    /* onPrimary */ 0xFF360E03,
                    /* link */ 0xFFFF9B78,
                    /* primaryText */ 0xFFFFF3EE,
                    /* secondaryText */ 0xFFCCA79D,
                    /* surface */ 0xFF1C1110,
                    /* elevated */ 0xFF2B1B19,
                    /* variant */ 0xFF382320,
                    /* chrome */ 0xFF291716,
                    /* unread */ 0xFF47241D,
                    /* divider */ 0xFF402926,
                    /* outline */ 0xFFC77B63
            ),
            /* ambientTopTint */ 0x1EFF7B54,
            /* ambientBottomTint */ 0x16FFB347
    ),
    BLUSH(
            "blush",
            new Variant(
                    /* primary */ 0xFFD64576,
                    /* onPrimary */ 0xFFFFFFFF,
                    /* link */ 0xFFC23866,
                    /* primaryText */ 0xFF2D141E,
                    /* secondaryText */ 0xFF785260,
                    /* surface */ 0xFFFFF7F9,
                    /* elevated */ 0xFFFCE8EE,
                    /* variant */ 0xFFF8DCE5,
                    /* chrome */ 0xFFFAE2E9,
                    /* unread */ 0xFFFCD8E4,
                    /* divider */ 0xFFECCBD6,
                    /* outline */ 0xFFE08CA8
            ),
            new Variant(
                    /* primary */ 0xFFFF8FB1,
                    /* onPrimary */ 0xFF360818,
                    /* link */ 0xFFFFADC6,
                    /* primaryText */ 0xFFFFF2F6,
                    /* secondaryText */ 0xFFC8A5B2,
                    /* surface */ 0xFF1B1015,
                    /* elevated */ 0xFF2A1A21,
                    /* variant */ 0xFF36222B,
                    /* chrome */ 0xFF26161E,
                    /* unread */ 0xFF452333,
                    /* divider */ 0xFF3E2732,
                    /* outline */ 0xFFC47C96
            ),
            /* ambientTopTint */ 0x1CFF8FB1,
            /* ambientBottomTint */ 0x00000000
    );

    /**
     * Tonal interpolation weights matching NewX's 13-step accent ramp (tone 0 = lightest / primary100
     * down to tone 12 = darkest / primary0). Positive values blend toward white; negative values
     * blend toward black; zero is the preset's primary color.
     */
    private static final float[] ACCENT_RAMP_SHIFTS = {
            1.00f,  // 0: primary100
            0.94f,  // 1: primary99
            0.84f,  // 2: primary95
            0.70f,  // 3: primary90
            0.46f,  // 4: primary80
            0.24f,  // 5: primary70
            0.08f,  // 6: primary60
            0.00f,  // 7: primary50 (anchor)
            -0.14f, // 8: primary40
            -0.32f, // 9: primary30
            -0.54f, // 10: primary20
            -0.76f, // 11: primary10
            -1.00f, // 12: primary0
    };

    private static final int ALPHA_STANDARD_TRANSLUCENT = 0xBF;
    private static final int ALPHA_STANDARD_GLASS = 0xCC;
    private static final int ALPHA_LIQUID_GLASS_SURFACE_DARK = 0x78;
    private static final int ALPHA_LIQUID_GLASS_SURFACE_LIGHT = 0x8C;
    private static final int ALPHA_LIQUID_GLASS_TRANSLUCENT_DARK = 0x8F;
    private static final int ALPHA_LIQUID_GLASS_TRANSLUCENT_LIGHT = 0x9E;
    private static final int ALPHA_LIQUID_GLASS_CHROME_DARK = 0xA8;
    private static final int ALPHA_LIQUID_GLASS_CHROME_LIGHT = 0xB8;
    private static final int ALPHA_LIQUID_GLASS_ELEVATED_DARK = 0xC4;
    private static final int ALPHA_LIQUID_GLASS_ELEVATED_LIGHT = 0xD2;
    // X iOS 2026 Liquid Glass redesign: ultra-clear floating tab capsule & chrome translucency,
    // specular capsule rim, and delicate hairline post dividers.
    private static final int ALPHA_IOS_GLASS_SURFACE_DARK = 0x5C;
    private static final int ALPHA_IOS_GLASS_SURFACE_LIGHT = 0x6E;
    private static final int ALPHA_IOS_TRANSLUCENT_DARK = 0x78;
    private static final int ALPHA_IOS_TRANSLUCENT_LIGHT = 0x8C;
    private static final int ALPHA_IOS_CHROME_DARK = 0x8A;
    private static final int ALPHA_IOS_CHROME_LIGHT = 0x9C;
    private static final int ALPHA_IOS_ELEVATED_DARK = 0xB8;
    private static final int ALPHA_IOS_ELEVATED_LIGHT = 0xCC;
    private static final int ALPHA_IOS_HAIRLINE_DIVIDER_DARK = 0x22;
    private static final int ALPHA_IOS_HAIRLINE_DIVIDER_LIGHT = 0x1A;
    private static final int ALPHA_LIGHT_GLASS_SHADOW = 0x26;
    private static final int ALPHA_DARK_GLASS_SHADOW = 0x50;
    private static final int ALPHA_LIQUID_LIGHT_GLASS_SHADOW = 0x36;
    private static final int ALPHA_LIQUID_DARK_GLASS_SHADOW = 0x70;

    /** Authentic X for iOS (Dec 2026) native palette variants for Default and Dim modes. */
    public static final Variant IOS_DEFAULT_LIGHT = new Variant(
            /* primary */ 0xFF1D9BF0,
            /* onPrimary */ 0xFFFFFFFF,
            /* link */ 0xFF1D9BF0,
            /* primaryText */ 0xFF0F1419,
            /* secondaryText */ 0xFF536471,
            /* surface */ 0xFFFFFFFF,
            /* elevated */ 0xFFF2F4F7,
            /* variant */ 0xFFEFF3F4,
            /* chrome */ 0xFFF7F9FA,
            /* unread */ 0xFFE8F5FD,
            /* divider */ 0xFFEFF3F4,
            /* outline */ 0xFFCFD9DE
    );

    public static final Variant IOS_DEFAULT_DARK = new Variant(
            /* primary */ 0xFF1D9BF0,
            /* onPrimary */ 0xFFFFFFFF,
            /* link */ 0xFF1D9BF0,
            /* primaryText */ 0xFFE7E9EA,
            /* secondaryText */ 0xFF71767B,
            /* surface */ 0xFF000000,
            /* elevated */ 0xFF16181C,
            /* variant */ 0xFF1D1F23,
            /* chrome */ 0xFF0C0E12,
            /* unread */ 0xFF0D2538,
            /* divider */ 0xFF2F3336,
            /* outline */ 0xFF3E4144
    );

    public static final Variant IOS_DIM_DARK = new Variant(
            /* primary */ 0xFF1D9BF0,
            /* onPrimary */ 0xFFFFFFFF,
            /* link */ 0xFF1D9BF0,
            /* primaryText */ 0xFFF7F9F9,
            /* secondaryText */ 0xFF8B98A5,
            /* surface */ 0xFF15202B,
            /* elevated */ 0xFF1E2732,
            /* variant */ 0xFF22303C,
            /* chrome */ 0xFF15202B,
            /* unread */ 0xFF1A3248,
            /* divider */ 0xFF38444D,
            /* outline */ 0xFF4B5B67
    );

    private final String id;
    private final Variant light;
    private final Variant dark;
    private final int ambientTopTint;
    private final int ambientBottomTint;

    SnapchatThemePreset(
            String id,
            Variant light,
            Variant dark,
            int ambientTopTint,
            int ambientBottomTint
    ) {
        this.id = id;
        this.light = light;
        this.dark = dark;
        this.ambientTopTint = ambientTopTint;
        this.ambientBottomTint = ambientBottomTint;
    }

    public String id() {
        return id;
    }

    public Variant variant(boolean isDark) {
        return isDark ? dark : light;
    }

    public int ambientTopTint() {
        return ambientTopTint;
    }

    public int ambientBottomTint() {
        return ambientBottomTint;
    }

    public static SnapchatThemePreset fromId(String id) {
        if (id == null) return null;
        for (SnapchatThemePreset preset : values()) {
            if (preset.id.equals(id)) return preset;
        }
        return null;
    }

    /** Resolves one of the 17 Compose Horizon palette tokens as 0xAARRGGBB. */
    public int paletteColor(int token, boolean isDark, boolean liquidGlass) {
        return paletteColor(token, isDark, liquidGlass, false);
    }

    /** Resolves one of the 17 Compose Horizon palette tokens with optional Liquid Glass & X iOS UI. */
    public int paletteColor(int token, boolean isDark, boolean liquidGlass, boolean iosUi) {
        return variantPaletteColor(variant(isDark), token, isDark, liquidGlass, iosUi);
    }

    /** Shared 17-token resolver for any {@link Variant} (Snapchat+ preset or iOS native variant). */
    public static int variantPaletteColor(
            Variant v,
            int token,
            boolean isDark,
            boolean liquidGlass,
            boolean iosUi
    ) {
        boolean glass = liquidGlass || iosUi;
        return switch (token) {
            case DynamicColorPalette.PRIMARY -> v.primary;
            case DynamicColorPalette.LINK -> v.link;
            case DynamicColorPalette.PRIMARY_TEXT -> v.primaryText;
            case DynamicColorPalette.SECONDARY_TEXT, DynamicColorPalette.TERTIARY -> v.secondaryText;
            case DynamicColorPalette.ON_PRIMARY -> v.onPrimary;
            case DynamicColorPalette.DIVIDER -> iosUi ? iosHairlineDivider(v.divider, isDark) : v.divider;
            case DynamicColorPalette.BORDER -> glass ? glassBorder(v.primary, isDark, iosUi) : v.divider;
            case DynamicColorPalette.CELL_BACKGROUND, DynamicColorPalette.APP_BACKGROUND -> v.surface;
            case DynamicColorPalette.CELL_BACKGROUND_TRANSLUCENT -> withAlpha(
                    v.elevated,
                    iosUi
                            ? (isDark ? ALPHA_IOS_TRANSLUCENT_DARK : ALPHA_IOS_TRANSLUCENT_LIGHT)
                            : (liquidGlass
                                    ? (isDark ? ALPHA_LIQUID_GLASS_TRANSLUCENT_DARK : ALPHA_LIQUID_GLASS_TRANSLUCENT_LIGHT)
                                    : ALPHA_STANDARD_TRANSLUCENT)
            );
            case DynamicColorPalette.HIGHLIGHT_BACKGROUND, DynamicColorPalette.TOMBSTONE ->
                    glass
                            ? withAlpha(
                                    blendArgb(v.elevated, v.primary, isDark ? 0.08f : 0.05f),
                                    iosUi
                                            ? (isDark ? ALPHA_IOS_ELEVATED_DARK : ALPHA_IOS_ELEVATED_LIGHT)
                                            : (isDark ? ALPHA_LIQUID_GLASS_ELEVATED_DARK : ALPHA_LIQUID_GLASS_ELEVATED_LIGHT)
                            )
                            : v.elevated;
            case DynamicColorPalette.UNREAD -> v.unread;
            case DynamicColorPalette.GLASS_BORDER ->
                    glass ? glassBorder(v.primary, isDark, iosUi) : v.outline;
            case DynamicColorPalette.GLASS_BACKGROUND ->
                    glass
                            ? glassSurface(v.chrome, v.primary, isDark, iosUi)
                            : withAlpha(v.chrome, ALPHA_STANDARD_GLASS);
            case DynamicColorPalette.GLASS_SHADOW ->
                    (glass
                            ? (isDark ? ALPHA_LIQUID_DARK_GLASS_SHADOW : ALPHA_LIQUID_LIGHT_GLASS_SHADOW)
                            : (isDark ? ALPHA_DARK_GLASS_SHADOW : ALPHA_LIGHT_GLASS_SHADOW)) << 24;
            default -> throw new IllegalArgumentException("Unknown NewX dynamic color token: " + token);
        };
    }

    /** Resolves the XDS chrome background (top bar / bottom nav Haze surface) as 0xAARRGGBB. */
    public int chromeBackground(boolean isDark, boolean liquidGlass) {
        return chromeBackground(isDark, liquidGlass, false);
    }

    /** Resolves the XDS chrome background with optional Liquid Glass and X iOS UI translucency. */
    public int chromeBackground(boolean isDark, boolean liquidGlass, boolean iosUi) {
        return variantChromeBackground(variant(isDark), isDark, liquidGlass, iosUi);
    }

    public static int variantChromeBackground(
            Variant v,
            boolean isDark,
            boolean liquidGlass,
            boolean iosUi
    ) {
        if (!liquidGlass && !iosUi) return v.chrome;
        int tinted = blendArgb(v.chrome, v.primary, isDark ? 0.08f : 0.05f);
        int alpha = iosUi
                ? (isDark ? ALPHA_IOS_CHROME_DARK : ALPHA_IOS_CHROME_LIGHT)
                : (isDark ? ALPHA_LIQUID_GLASS_CHROME_DARK : ALPHA_LIQUID_GLASS_CHROME_LIGHT);
        return withAlpha(tinted, alpha);
    }

    /** Resolves one tone from NewX's 13-step accent ramp (0 = lightest, 12 = darkest). */
    public int accentTone(int tone, boolean isDark) {
        return accentToneForColor(variant(isDark).primary, tone);
    }

    /** Computes a 13-step tonal ramp around any anchor primary ARGB color. */
    public static int accentToneForColor(int primaryArgb, int tone) {
        if (tone < 0 || tone >= ACCENT_RAMP_SHIFTS.length) {
            throw new IllegalArgumentException("Unknown NewX accent tone: " + tone);
        }
        float shift = ACCENT_RAMP_SHIFTS[tone];
        if (shift > 0f) return blendArgb(primaryArgb, 0xFFFFFFFF, shift);
        if (shift < 0f) return blendArgb(primaryArgb, 0xFF000000, -shift);
        return primaryArgb;
    }

    /** Builds a luminous frosted liquid-glass surface color for any base surface & accent. */
    public static int liquidGlassSurface(int baseSurface, int accent, boolean isDark) {
        return glassSurface(baseSurface, accent, isDark, false);
    }

    public static int glassSurface(int baseSurface, int accent, boolean isDark, boolean iosUi) {
        int lifted = isDark
                ? blendArgb(blendArgb(baseSurface, 0xFFFFFFFF, iosUi ? 0.14f : 0.10f), accent, iosUi ? 0.06f : 0.09f)
                : blendArgb(blendArgb(baseSurface, 0xFFFFFFFF, iosUi ? 0.34f : 0.28f), accent, 0.04f);
        int alpha = iosUi
                ? (isDark ? ALPHA_IOS_GLASS_SURFACE_DARK : ALPHA_IOS_GLASS_SURFACE_LIGHT)
                : (isDark ? ALPHA_LIQUID_GLASS_SURFACE_DARK : ALPHA_LIQUID_GLASS_SURFACE_LIGHT);
        return withAlpha(lifted, alpha);
    }

    /** Builds a luminous specular rim highlight for Liquid Glass & iOS glass capsule borders. */
    public static int liquidGlassBorder(Variant v, boolean isDark) {
        return liquidGlassBorder(v.primary, isDark);
    }

    public static int liquidGlassBorder(int accent, boolean isDark) {
        return glassBorder(accent, isDark, false);
    }

    public static int glassBorder(int accent, boolean isDark, boolean iosUi) {
        int rim = blendArgb(0xFFFFFFFF, accent, iosUi ? (isDark ? 0.14f : 0.10f) : (isDark ? 0.24f : 0.16f));
        int alpha = iosUi ? (isDark ? 0x7A : 0xB2) : (isDark ? 0x6E : 0x99);
        return withAlpha(rim, alpha);
    }

    /** Translucent frosted chrome tint for Liquid Glass / X iOS UI on non-preset themes. */
    public static int liquidGlassChrome(int baseSurface, boolean isDark) {
        return chromeGlass(baseSurface, isDark, false);
    }

    public static int chromeGlass(int baseSurface, boolean isDark, boolean iosUi) {
        int lifted = isDark
                ? blendArgb(baseSurface, 0xFFFFFFFF, iosUi ? 0.09f : 0.07f)
                : blendArgb(baseSurface, 0xFFFFFFFF, iosUi ? 0.28f : 0.22f);
        int alpha = iosUi
                ? (isDark ? ALPHA_IOS_CHROME_DARK : ALPHA_IOS_CHROME_LIGHT)
                : (isDark ? ALPHA_LIQUID_GLASS_CHROME_DARK : ALPHA_LIQUID_GLASS_CHROME_LIGHT);
        return withAlpha(lifted, alpha);
    }

    /** Delicate iOS-style hairline timeline divider. */
    public static int iosHairlineDivider(int baseDivider, boolean isDark) {
        return withAlpha(
                baseDivider,
                isDark ? ALPHA_IOS_HAIRLINE_DIVIDER_DARK : ALPHA_IOS_HAIRLINE_DIVIDER_LIGHT
        );
    }

    public static int withAlpha(int argb, int alpha) {
        return (argb & 0x00FFFFFF) | ((alpha & 0xFF) << 24);
    }

    public static int blendArgb(int c1, int c2, float ratio) {
        float clamped = Math.max(0f, Math.min(1f, ratio));
        float inv = 1f - clamped;
        int a = Math.round(((c1 >>> 24) & 0xFF) * inv + ((c2 >>> 24) & 0xFF) * clamped);
        int r = Math.round(((c1 >>> 16) & 0xFF) * inv + ((c2 >>> 16) & 0xFF) * clamped);
        int g = Math.round(((c1 >>> 8) & 0xFF) * inv + ((c2 >>> 8) & 0xFF) * clamped);
        int b = Math.round((c1 & 0xFF) * inv + (c2 & 0xFF) * clamped);
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    public static final class Variant {
        public final int primary;
        public final int onPrimary;
        public final int link;
        public final int primaryText;
        public final int secondaryText;
        public final int surface;
        public final int elevated;
        public final int variant;
        public final int chrome;
        public final int unread;
        public final int divider;
        public final int outline;

        Variant(
                int primary,
                int onPrimary,
                int link,
                int primaryText,
                int secondaryText,
                int surface,
                int elevated,
                int variant,
                int chrome,
                int unread,
                int divider,
                int outline
        ) {
            this.primary = primary;
            this.onPrimary = onPrimary;
            this.link = link;
            this.primaryText = primaryText;
            this.secondaryText = secondaryText;
            this.surface = surface;
            this.elevated = elevated;
            this.variant = variant;
            this.chrome = chrome;
            this.unread = unread;
            this.divider = divider;
            this.outline = outline;
        }
    }
}
