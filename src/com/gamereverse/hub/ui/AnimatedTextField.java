package com.gamereverse.hub.ui;

import com.gamereverse.hub.utils.ColorUtils;
import com.gamereverse.hub.utils.FontUtils;
import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.geom.RoundRectangle2D;

/**
 * AnimatedTextField - Custom text field with focus animation and modern styling
 */
public class AnimatedTextField extends JTextField {
    private float focusProgress = 0;
    private boolean isFocused = false;
    private Timer animationTimer;
    private String placeholder = "";
    private Color focusColor = ColorUtils.NEON_CYAN;
    private Color baseColor = ColorUtils.SEMI_WHITE;
    private int cornerRadius = 10;

    public AnimatedTextField() {
        this("");
    }

    public AnimatedTextField(String placeholder) {
        super();
        this.placeholder = placeholder;

        setFont(FontUtils.getBodyFont(16));
        setForeground(ColorUtils.WHITE_TEXT);
        setBackground(ColorUtils.withAlpha(ColorUtils.NAVY, 200));
        setCaretColor(ColorUtils.NEON_CYAN);
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                isFocused = true;
                startAnimation();
            }

            @Override
            public void focusLost(FocusEvent e) {
                isFocused = false;
                startAnimation();
            }
        });

        animationTimer = new Timer(16, e -> {
            updateAnimation();
            repaint();
        });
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
        if (isFocused) {
            focusProgress = Math.min(1.0f, focusProgress + 0.1f);
        } else {
            focusProgress = Math.max(0.0f, focusProgress - 0.1f);
        }

        if (focusProgress > 0 && focusProgress < 1) {
            animationTimer.start();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();

        // Draw background with rounded corners
        g2d.setColor(getBackground());
        g2d.fillRoundRect(0, 0, width, height, cornerRadius, cornerRadius);

        // Draw focus border
        if (focusProgress > 0) {
            float strength = focusProgress;
            g2d.setStroke(new BasicStroke(2.0f));
            g2d.setColor(ColorUtils.withAlpha(focusColor, (int) (255 * strength)));
            g2d.drawRoundRect(1, 1, width - 2, height - 2, cornerRadius, cornerRadius);
        } else {
            g2d.setStroke(new BasicStroke(1.5f));
            g2d.setColor(ColorUtils.withAlpha(baseColor, 100));
            g2d.drawRoundRect(1, 1, width - 2, height - 2, cornerRadius, cornerRadius);
        }

        super.paintComponent(g);
    }

    /**
     * Set placeholder text
     */
    public void setPlaceholder(String placeholder) {
        this.placeholder = placeholder;
        repaint();
    }

    /**
     * Set focus color
     */
    public void setFocusColor(Color color) {
        this.focusColor = color;
    }

    /**
     * Set corner radius
     */
    public void setCornerRadius(int radius) {
        this.cornerRadius = radius;
        repaint();
    }
}
