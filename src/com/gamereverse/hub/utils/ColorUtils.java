package com.gamereverse.hub.utils;

import java.awt.*;

/**
 * ColorUtils - Utility class for color management
 * Provides modern gaming color palette and color manipulation
 */
public class ColorUtils {
    // Modern Gaming Color Palette
    public static final Color DARK_BG = new Color(10, 15, 35);              // Very dark blue-black
    public static final Color NAVY = new Color(20, 30, 60);                 // Navy blue
    public static final Color DARK_NAVY = new Color(15, 25, 50);            // Darker navy
    public static final Color PURPLE = new Color(138, 43, 226);             // Vivid purple
    public static final Color NEON_PURPLE = new Color(200, 50, 255);        // Neon purple
    public static final Color CYAN = new Color(0, 255, 255);                // Bright cyan
    public static final Color NEON_CYAN = new Color(0, 200, 255);           // Neon cyan
    public static final Color SOFT_BLUE = new Color(100, 150, 255);         // Soft blue
    public static final Color ACCENT_PINK = new Color(255, 20, 147);        // Deep pink accent
    public static final Color GLOW_CYAN = new Color(100, 255, 255);         // Glowing cyan
    public static final Color WHITE_TEXT = new Color(220, 220, 220);        // Light text
    public static final Color SEMI_WHITE = new Color(180, 180, 180);        // Semi-transparent white
    public static final Color TEXT_GRAY = new Color(150, 150, 150);         // Gray text
    public static final Color HOVER_HIGHLIGHT = new Color(100, 180, 255);   // Hover effect color
    public static final Color SUCCESS_GREEN = new Color(0, 220, 100);       // Success state
    public static final Color ERROR_RED = new Color(255, 50, 50);           // Error state
    public static final Color WARNING_ORANGE = new Color(255, 150, 0);      // Warning state

    /**
     * Create a semi-transparent color by applying alpha
     */
    public static Color withAlpha(Color color, int alpha) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), alpha);
    }

    /**
     * Blend two colors
     */
    public static Color blend(Color color1, Color color2, float ratio) {
        ratio = Math.max(0, Math.min(1, ratio));
        int r = (int) (color1.getRed() * (1 - ratio) + color2.getRed() * ratio);
        int g = (int) (color1.getGreen() * (1 - ratio) + color2.getGreen() * ratio);
        int b = (int) (color1.getBlue() * (1 - ratio) + color2.getBlue() * ratio);
        return new Color(r, g, b);
    }

    /**
     * Create a lighter version of a color
     */
    public static Color lighter(Color color, float factor) {
        return blend(color, Color.WHITE, factor);
    }

    /**
     * Create a darker version of a color
     */
    public static Color darker(Color color, float factor) {
        return blend(color, Color.BLACK, factor);
    }

    /**
     * Get a glow color for neon effect
     */
    public static Color getGlowColor(Color baseColor, float intensity) {
        return new Color(
                Math.min(255, (int) (baseColor.getRed() * (1 + intensity))),
                Math.min(255, (int) (baseColor.getGreen() * (1 + intensity))),
                Math.min(255, (int) (baseColor.getBlue() * (1 + intensity)))
        );
    }

    /**
     * Create gradient paint between two colors
     */
    public static Paint createGradient(int x1, int y1, int x2, int y2, Color c1, Color c2) {
        return new GradientPaint(x1, y1, c1, x2, y2, c2);
    }

    /**
     * Get interpolated color based on progress (0.0 to 1.0)
     */
    public static Color interpolateColor(Color startColor, Color endColor, float progress) {
        progress = Math.max(0, Math.min(1, progress));
        return new Color(
                (int) (startColor.getRed() + (endColor.getRed() - startColor.getRed()) * progress),
                (int) (startColor.getGreen() + (endColor.getGreen() - startColor.getGreen()) * progress),
                (int) (startColor.getBlue() + (endColor.getBlue() - startColor.getBlue()) * progress)
        );
    }
}
