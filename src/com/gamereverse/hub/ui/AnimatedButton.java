package com.gamereverse.hub.ui;

import com.gamereverse.hub.utils.ColorUtils;
import com.gamereverse.hub.utils.AnimationUtils;
import com.gamereverse.hub.utils.FontUtils;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

/**
 * AnimatedButton - Custom button with smooth hover and click animations
 * Demonstrates event handling and smooth transitions
 */
public class AnimatedButton extends JButton {
    private Color baseColor;
    private Color hoverColor;
    private Color clickColor;
    private float hoverProgress = 0;
    private float clickProgress = 0;
    private Timer animationTimer;
    private boolean isHovered = false;
    private int cornerRadius = 15;
    private float glowIntensity = 0;

    public AnimatedButton(String text) {
        this(text, ColorUtils.NEON_PURPLE, ColorUtils.CYAN);
    }

    public AnimatedButton(String text, Color baseColor, Color hoverColor) {
        super(text);
        this.baseColor = baseColor;
        this.hoverColor = hoverColor;
        this.clickColor = ColorUtils.lighter(hoverColor, 0.3f);

        // Setup button styling
        setFont(FontUtils.getBoldFont(16));
        setForeground(ColorUtils.WHITE_TEXT);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setPreferredSize(new Dimension(200, 50));

        // Add mouse listeners for hover effects
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                isHovered = true;
                startAnimation();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                isHovered = false;
                startAnimation();
            }

            @Override
            public void mousePressed(MouseEvent e) {
                clickProgress = 0;
            }
        });

        // Setup animation timer
        animationTimer = new Timer(16, e -> {
            updateAnimation();
            repaint();
        });
        animationTimer.setRepeats(false);
    }

    /**
     * Start animation timer
     */
    private void startAnimation() {
        if (animationTimer.isRunning()) {
            animationTimer.stop();
        }
        animationTimer.start();
    }

    /**
     * Update animation progress
     */
    private void updateAnimation() {
        if (isHovered) {
            hoverProgress = Math.min(1.0f, hoverProgress + 0.1f);
        } else {
            hoverProgress = Math.max(0.0f, hoverProgress - 0.1f);
        }

        glowIntensity = hoverProgress * 0.5f;

        if (hoverProgress > 0 && hoverProgress < 1) {
            animationTimer.start();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();

        // Interpolate color based on hover progress
        Color currentColor = ColorUtils.blend(baseColor, hoverColor, hoverProgress);

        // Draw button background
        RoundRectangle2D buttonShape = new RoundRectangle2D.Double(0, 0, width, height, cornerRadius, cornerRadius);

        // Draw glow effect
        if (glowIntensity > 0) {
            g2d.setColor(ColorUtils.withAlpha(hoverColor, (int) (100 * glowIntensity)));
            for (int i = 5; i > 0; i--) {
                RoundRectangle2D glowShape = new RoundRectangle2D.Double(
                        -i * glowIntensity, -i * glowIntensity,
                        width + 2 * i * glowIntensity, height + 2 * i * glowIntensity,
                        cornerRadius, cornerRadius
                );
                g2d.fillRoundRect((int) glowShape.getX(), (int) glowShape.getY(),
                        (int) glowShape.getWidth(), (int) glowShape.getHeight(), cornerRadius, cornerRadius);
            }
        }

        // Draw main button
        g2d.setColor(currentColor);
        g2d.fillRoundRect(0, 0, width, height, cornerRadius, cornerRadius);

        // Draw border
        g2d.setStroke(new BasicStroke(2.0f));
        g2d.setColor(ColorUtils.lighter(currentColor, 0.5f));
        g2d.drawRoundRect(1, 1, width - 2, height - 2, cornerRadius, cornerRadius);

        // Draw text
        FontMetrics fm = g2d.getFontMetrics(getFont());
        g2d.setFont(getFont());
        g2d.setColor(getForeground());

        int textX = (width - fm.stringWidth(getText())) / 2;
        int textY = ((height - fm.getHeight()) / 2) + fm.getAscent();

        g2d.drawString(getText(), textX, textY);
    }

    /**
     * Set corner radius
     */
    public void setCornerRadius(int radius) {
        this.cornerRadius = radius;
        repaint();
    }

    /**
     * Set colors
     */
    public void setButtonColors(Color base, Color hover) {
        this.baseColor = base;
        this.hoverColor = hover;
        this.clickColor = ColorUtils.lighter(hover, 0.3f);
        repaint();
    }
}
