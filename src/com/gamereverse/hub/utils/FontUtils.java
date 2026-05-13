package com.gamereverse.hub.utils;

import java.awt.*;

/**
 * FontUtils - Utility class for font management
 * Provides consistent typography throughout the application
 */
public class FontUtils {
    // Modern gaming fonts
    private static final String[] PREFERRED_FONTS = {
            "Segoe UI", "Arial", "Helvetica Neue", "Sans-serif"
    };

    /**
     * Get a large display font for titles
     */
    public static Font getTitleFont(int size) {
        return new Font(getFontName(), Font.BOLD, size);
    }

    /**
     * Get a medium font for headings
     */
    public static Font getHeadingFont(int size) {
        return new Font(getFontName(), Font.BOLD, size);
    }

    /**
     * Get a regular font for body text
     */
    public static Font getBodyFont(int size) {
        return new Font(getFontName(), Font.PLAIN, size);
    }

    /**
     * Get a small font for labels and hints
     */
    public static Font getSmallFont(int size) {
        return new Font(getFontName(), Font.PLAIN, size);
    }

    /**
     * Get a bold font
     */
    public static Font getBoldFont(int size) {
        return new Font(getFontName(), Font.BOLD, size);
    }

    /**
     * Get a monospace font (for code/numbers)
     */
    public static Font getMonospaceFont(int size) {
        return new Font("Courier New", Font.PLAIN, size);
    }

    /**
     * Find the best available font from preferred list
     */
    private static String getFontName() {
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        String[] availableFonts = ge.getAvailableFontFamilyNames();

        for (String preferred : PREFERRED_FONTS) {
            for (String available : availableFonts) {
                if (available.equalsIgnoreCase(preferred)) {
                    return preferred;
                }
            }
        }

        // Fallback to a default font
        return "SansSerif";
    }

    /**
     * Create a custom font with specific style
     */
    public static Font createFont(String fontName, int style, int size) {
        return new Font(fontName, style, size);
    }
}
