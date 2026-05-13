package com.gamereverse.hub.ui;

import com.gamereverse.hub.utils.ColorUtils;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

/**
 * GlassPanel - Custom panel with glassmorphism effect
 * Modern glass-like panel with semi-transparency and color tinting
 */
public class GlassPanel extends JPanel {
    private float transparency;
    private Color glassColor;
    private int cornerRadius;
    private float borderThickness;
    private Color borderColor;
    private boolean drawBorder;

    public GlassPanel(float transparency) {
        this(transparency, ColorUtils.withAlpha(ColorUtils.NAVY, 150), 20);
    }

    public GlassPanel(float transparency, Color glassColor, int cornerRadius) {
        this.transparency = transparency;
        this.glassColor = glassColor;
        this.cornerRadius = cornerRadius;
        this.borderThickness = 2.0f;
        this.borderColor = ColorUtils.NEON_CYAN;
        this.drawBorder = true;
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();

        // Create glass effect with semi-transparent color
        Color glassEffect = ColorUtils.withAlpha(glassColor, (int) (transparency * 255));
        g2d.setColor(glassEffect);

        RoundRectangle2D glassShape = new RoundRectangle2D.Double(0, 0, width, height, cornerRadius, cornerRadius);
        g2d.fillRoundRect(0, 0, width, height, cornerRadius, cornerRadius);

        // Draw border if enabled
        if (drawBorder) {
            g2d.setStroke(new BasicStroke(borderThickness));
            g2d.setColor(ColorUtils.withAlpha(borderColor, (int) (transparency * 200)));
            g2d.drawRoundRect((int) (borderThickness / 2), (int) (borderThickness / 2),
                    width - (int) borderThickness, height - (int) borderThickness,
                    cornerRadius, cornerRadius);
        }

        // Add subtle highlight at top for glass effect
        GradientPaint highlight = new GradientPaint(0, 0,
                ColorUtils.withAlpha(Color.WHITE, 50),
                0, height / 3,
                ColorUtils.withAlpha(Color.WHITE, 0));
        g2d.setPaint(highlight);
        g2d.fillRoundRect(0, 0, width, height / 3, cornerRadius, cornerRadius);
    }

    /**
     * Set transparency level (0.0 to 1.0)
     */
    public void setTransparency(float transparency) {
        this.transparency = Math.max(0, Math.min(1, transparency));
        repaint();
    }

    /**
     * Set glass color
     */
    public void setGlassColor(Color color) {
        this.glassColor = color;
        repaint();
    }

    /**
     * Set corner radius
     */
    public void setCornerRadius(int radius) {
        this.cornerRadius = radius;
        repaint();
    }

    /**
     * Set border color
     */
    public void setBorderColor(Color color) {
        this.borderColor = color;
        repaint();
    }

    /**
     * Enable/disable border
     */
    public void setDrawBorder(boolean draw) {
        this.drawBorder = draw;
        repaint();
    }

    /**
     * Set border thickness
     */
    public void setBorderThickness(float thickness) {
        this.borderThickness = thickness;
        repaint();
    }
}
