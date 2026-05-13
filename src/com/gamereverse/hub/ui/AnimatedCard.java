package com.gamereverse.hub.ui;

import com.gamereverse.hub.utils.ColorUtils;
import com.gamereverse.hub.utils.FontUtils;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

/**
 * AnimatedCard - Animated card component for displaying games
 * Demonstrates hover effects, scaling, and glow effects
 */
public class AnimatedCard extends JPanel {
    private String title;
    private Color cardColor;
    private Color accentColor;
    private float hoverProgress = 0;
    private float scaleProgress = 1.0f;
    private boolean isHovered = false;
    private Timer animationTimer;
    private Runnable onClickListener;
    private int cornerRadius = 15;
    private float glowIntensity = 0;

    public AnimatedCard(String title, Color cardColor, Color accentColor) {
        this.title = title;
        this.cardColor = cardColor;
        this.accentColor = accentColor;

        setPreferredSize(new Dimension(200, 250));
        setBackground(new Color(0, 0, 0, 0));
        setOpaque(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));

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
            public void mouseClicked(MouseEvent e) {
                if (onClickListener != null) {
                    onClickListener.run();
                }
            }
        });

        animationTimer = new Timer(16, e -> {
            updateAnimation();
            repaint();
        });
    }

    /**
     * Start animation
     */
    private void startAnimation() {
        if (animationTimer.isRunning()) {
            animationTimer.stop();
        }
        animationTimer.start();
    }

    /**
     * Update animation state
     */
    private void updateAnimation() {
        if (isHovered) {
            hoverProgress = Math.min(1.0f, hoverProgress + 0.1f);
            scaleProgress = Math.min(1.1f, scaleProgress + 0.01f);
        } else {
            hoverProgress = Math.max(0.0f, hoverProgress - 0.1f);
            scaleProgress = Math.max(1.0f, scaleProgress - 0.01f);
        }

        glowIntensity = hoverProgress * 0.8f;

        if (hoverProgress > 0 && hoverProgress < 1 || scaleProgress > 1.0f && scaleProgress < 1.1f) {
            animationTimer.start();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();
        int centerX = width / 2;
        int centerY = height / 2;

        // Calculate scaled dimensions
        int scaledWidth = (int) (width * scaleProgress);
        int scaledHeight = (int) (height * scaleProgress);
        int offsetX = (width - scaledWidth) / 2;
        int offsetY = (height - scaledHeight) / 2;

        // Draw glow effect
        if (glowIntensity > 0) {
            for (int i = 8; i > 0; i--) {
                g2d.setColor(ColorUtils.withAlpha(accentColor, (int) (50 * glowIntensity / i)));
                g2d.drawRoundRect(offsetX - i * 2, offsetY - i * 2,
                        scaledWidth + i * 4, scaledHeight + i * 4,
                        cornerRadius + i, cornerRadius + i);
            }
        }

        // Draw card background
        GradientPaint cardGradient = new GradientPaint(offsetX, offsetY, cardColor,
                offsetX + scaledWidth, offsetY + scaledHeight,
                ColorUtils.blend(cardColor, accentColor, 0.3f));
        g2d.setPaint(cardGradient);
        g2d.fillRoundRect(offsetX, offsetY, scaledWidth, scaledHeight, cornerRadius, cornerRadius);

        // Draw border
        g2d.setStroke(new BasicStroke(2.0f));
        g2d.setColor(ColorUtils.blend(accentColor, Color.WHITE, hoverProgress * 0.5f));
        g2d.drawRoundRect(offsetX, offsetY, scaledWidth, scaledHeight, cornerRadius, cornerRadius);

        // Draw title text
        g2d.setFont(FontUtils.getHeadingFont(18));
        g2d.setColor(ColorUtils.WHITE_TEXT);
        FontMetrics fm = g2d.getFontMetrics();
        String wrappedTitle = title;
        if (fm.stringWidth(title) > scaledWidth - 20) {
            wrappedTitle = title.substring(0, Math.min(title.length(), 15)) + "...";
        }

        int textX = offsetX + (scaledWidth - fm.stringWidth(wrappedTitle)) / 2;
        int textY = offsetY + scaledHeight / 2;
        g2d.drawString(wrappedTitle, textX, textY);

        // Draw icon placeholder
        g2d.setStroke(new BasicStroke(1.5f));
        g2d.setColor(ColorUtils.withAlpha(accentColor, 100));
        int iconSize = 30;
        g2d.drawOval(centerX - iconSize / 2, offsetY + 20, iconSize, iconSize);
    }

    /**
     * Set click listener
     */
    public void setOnClickListener(Runnable listener) {
        this.onClickListener = listener;
    }

    /**
     * Set card color
     */
    public void setCardColor(Color color) {
        this.cardColor = color;
        repaint();
    }

    /**
     * Set accent color
     */
    public void setAccentColor(Color color) {
        this.accentColor = color;
        repaint();
    }
}
