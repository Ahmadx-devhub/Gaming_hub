package com.gamereverse.hub.ui;

import com.gamereverse.hub.utils.ColorUtils;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

/**
 * GradientPanel - Custom JPanel with animated gradient backgrounds
 * Demonstrates Graphics2D usage for advanced rendering
 */
public class GradientPanel extends JPanel {
    private Color color1;
    private Color color2;
    private int roundCorners;
    private float animationProgress;
    private boolean animateColorShift;

    public GradientPanel(Color color1, Color color2) {
        this(color1, color2, 0);
    }

    public GradientPanel(Color color1, Color color2, int roundCorners) {
        this.color1 = color1;
        this.color2 = color2;
        this.roundCorners = roundCorners;
        this.animationProgress = 0;
        this.animateColorShift = true;
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();

        // Create gradient paint
        GradientPaint gradient = new GradientPaint(0, 0, color1, width, height, color2);
        g2d.setPaint(gradient);

        // Draw with rounded corners if specified
        if (roundCorners > 0) {
            RoundRectangle2D shape = new RoundRectangle2D.Double(0, 0, width, height, roundCorners, roundCorners);
            g2d.fillRect(0, 0, width, height);
            g2d.setColor(getBackground());
        } else {
            g2d.fillRect(0, 0, width, height);
        }
    }

    /**
     * Set gradient colors
     */
    public void setGradientColors(Color c1, Color c2) {
        this.color1 = c1;
        this.color2 = c2;
        repaint();
    }

    /**
     * Set corner rounding radius
     */
    public void setRoundCorners(int radius) {
        this.roundCorners = radius;
        repaint();
    }

    /**
     * Enable/disable color animation
     */
    public void setAnimateColorShift(boolean animate) {
        this.animateColorShift = animate;
    }

    /**
     * Update animation progress
     */
    public void updateAnimation(float progress) {
        this.animationProgress = progress;
        if (animateColorShift) {
            // Smoothly transition between color1 and color2
            this.color2 = ColorUtils.blend(color1, color2, progress);
            repaint();
        }
    }
}
