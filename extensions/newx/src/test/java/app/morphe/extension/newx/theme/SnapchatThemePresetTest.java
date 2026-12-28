package app.morphe.extension.newx.theme;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public final class SnapchatThemePresetTest {

    @Test
    public void everyPresetResolvesByIdAndNormalizesInDynamicColorPalette() {
        String[] expectedIds = {
                "wicked",
                "cotton_candy",
                "black_cherry",
                "lavender_field",
                "midnight",
                "mint",
                "sunset",
                "blush"
        };
        assertEquals(expectedIds.length, SnapchatThemePreset.values().length);
        for (String id : expectedIds) {
            SnapchatThemePreset preset = SnapchatThemePreset.fromId(id);
            assertNotNull("Expected preset for " + id, preset);
            assertEquals(id, preset.id());
            assertEquals(id, DynamicColorPalette.normalizeThemeStyle(id));
        }
        assertNull(SnapchatThemePreset.fromId("unknown_theme"));
        assertEquals("contrast", DynamicColorPalette.normalizeThemeStyle("unknown_theme"));
    }

    @Test
    public void everyPresetCoversAllPaletteTokensAndAccentTonesInLightAndDark() {
        for (SnapchatThemePreset preset : SnapchatThemePreset.values()) {
            for (boolean dark : new boolean[]{false, true}) {
                for (boolean liquidGlass : new boolean[]{false, true}) {
                    for (int token = DynamicColorPalette.PRIMARY; token <= DynamicColorPalette.BORDER; token++) {
                        int color = preset.paletteColor(token, dark, liquidGlass);
                        int alpha = (color >>> 24) & 0xFF;
                        assertTrue("Token " + token + " should have non-zero alpha", alpha > 0);
                    }
                }
                for (int tone = 0; tone <= 12; tone++) {
                    int toneColor = preset.accentTone(tone, dark);
                    assertEquals(0xFF, (toneColor >>> 24) & 0xFF);
                }
                // Tone 0 is pure white, tone 7 is primary anchor, tone 12 is pure black.
                assertEquals(0xFFFFFFFF, preset.accentTone(0, dark));
                assertEquals(preset.variant(dark).primary, preset.accentTone(7, dark));
                assertEquals(0xFF000000, preset.accentTone(12, dark));
            }
        }
    }

    @Test
    public void liquidGlassChangesGlassSurfaceBorderAndChromeTranslucency() {
        for (SnapchatThemePreset preset : SnapchatThemePreset.values()) {
            for (boolean dark : new boolean[]{false, true}) {
                int standardGlass = preset.paletteColor(DynamicColorPalette.GLASS_BACKGROUND, dark, false);
                int liquidGlass = preset.paletteColor(DynamicColorPalette.GLASS_BACKGROUND, dark, true);
                assertTrue(
                        "Liquid Glass should be more translucent than standard glass for " + preset.id(),
                        ((liquidGlass >>> 24) & 0xFF) < ((standardGlass >>> 24) & 0xFF)
                );

                int standardBorder = preset.paletteColor(DynamicColorPalette.GLASS_BORDER, dark, false);
                int liquidBorder = preset.paletteColor(DynamicColorPalette.GLASS_BORDER, dark, true);
                assertNotEquals(standardBorder, liquidBorder);

                int standardChrome = preset.chromeBackground(dark, false);
                int liquidChrome = preset.chromeBackground(dark, true);
                assertEquals(0xFF, (standardChrome >>> 24) & 0xFF);
                assertTrue(((liquidChrome >>> 24) & 0xFF) < 0xFF);
            }
        }
    }

    @Test
    public void wickedPresetMatchesRoseChromeAndEmeraldAccent() {
        SnapchatThemePreset wicked = SnapchatThemePreset.WICKED;
        SnapchatThemePreset.Variant dark = wicked.variant(true);
        assertEquals(0xFF5B2340, dark.chrome);
        assertEquals(0xFF46D42E, dark.primary);
        assertNotEquals(0, wicked.ambientTopTint());
        assertNotEquals(0, wicked.ambientBottomTint());
    }

    @Test
    public void noisyTextureGeneratorProducesBalancedSubtleGrain() {
        int[] pixels = SurfaceEffectsOverlay.generateNoisePixels(128, 0x51A7C0DE);
        assertEquals(128 * 128, pixels.length);
        int transparentCount = 0;
        int brightCount = 0;
        int darkCount = 0;
        for (int argb : pixels) {
            int alpha = (argb >>> 24) & 0xFF;
            if (alpha == 0) {
                transparentCount++;
            } else {
                assertTrue("Noise grain alpha must stay subtle (<= 24)", alpha <= 24);
                int red = (argb >>> 16) & 0xFF;
                int green = (argb >>> 8) & 0xFF;
                int blue = argb & 0xFF;
                assertEquals("Noise grain must be monochrome", red, green);
                assertEquals("Noise grain must be monochrome", green, blue);
                if (red > 128) brightCount++;
                else darkCount++;
            }
        }
        assertTrue("Noise tile should contain transparent pixels", transparentCount > 3000);
        assertTrue("Noise tile should contain bright speckles", brightCount > 2000);
        assertTrue("Noise tile should contain dark speckles", darkCount > 2000);
    }

    @Test
    public void iosUiProducesUltraClearGlassHairlineDividersAndSupportsDefaultAndDimVariants() {
        for (SnapchatThemePreset preset : SnapchatThemePreset.values()) {
            for (boolean dark : new boolean[]{false, true}) {
                int standardGlass = preset.paletteColor(DynamicColorPalette.GLASS_BACKGROUND, dark, true, false);
                int iosGlass = preset.paletteColor(DynamicColorPalette.GLASS_BACKGROUND, dark, false, true);
                assertTrue(
                        "X iOS UI glass should be clearer than standard Liquid Glass for " + preset.id(),
                        ((iosGlass >>> 24) & 0xFF) < ((standardGlass >>> 24) & 0xFF)
                );

                int normalDivider = preset.paletteColor(DynamicColorPalette.DIVIDER, dark, false, false);
                int iosDivider = preset.paletteColor(DynamicColorPalette.DIVIDER, dark, false, true);
                assertEquals(0xFF, (normalDivider >>> 24) & 0xFF);
                assertTrue("X iOS UI divider must be a delicate hairline", ((iosDivider >>> 24) & 0xFF) <= 0x22);

                int iosChrome = preset.chromeBackground(dark, false, true);
                assertTrue("X iOS UI chrome should be translucent", ((iosChrome >>> 24) & 0xFF) < 0xA0);
            }
        }

        SnapchatThemePreset.Variant[] iosStaticVariants = {
                SnapchatThemePreset.IOS_DEFAULT_LIGHT,
                SnapchatThemePreset.IOS_DEFAULT_DARK,
                SnapchatThemePreset.IOS_DIM_DARK
        };
        for (SnapchatThemePreset.Variant variant : iosStaticVariants) {
            boolean dark = variant != SnapchatThemePreset.IOS_DEFAULT_LIGHT;
            for (int token = DynamicColorPalette.PRIMARY; token <= DynamicColorPalette.BORDER; token++) {
                int color = SnapchatThemePreset.variantPaletteColor(variant, token, dark, false, true);
                assertTrue(((color >>> 24) & 0xFF) > 0);
            }
            assertEquals(variant.primary, SnapchatThemePreset.accentToneForColor(variant.primary, 7));
        }
    }
}
