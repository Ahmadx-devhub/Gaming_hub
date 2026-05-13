package com.gamereverse.hub.ui;

import com.gamereverse.hub.utils.ColorUtils;
import com.gamereverse.hub.utils.FontUtils;
import com.gamereverse.hub.utils.AnimationUtils;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * SplashScreen - Animated splash/loading screen shown at app startup
 * Demonstrates advanced graphics, animations, and loading sequences
 */
public class SplashScreen extends JFrame {
    private float animationProgress = 0;
    private Timer animationTimer;
    private ParticleEffect particleEffect;
    private List<String> loadingSteps;
    private int currentLoadingStep = 0;
    private long startTime;

    public SplashScreen() {
        this.particleEffect = new ParticleEffect(ColorUtils.NEON_CYAN, 200);
        this.loadingSteps = new ArrayList<>();
        this.startTime = System.currentTimeMillis();

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setUndecorated(true);

        // Set up loading steps
        loadingSteps.add("Initializing GameVerse Hub...");
        loadingSteps.add("Loading Game Engines...");
        loadingSteps.add("Setting up UI Components...");
        loadingSteps.add("Preparing Dashboard...");
        loadingSteps.add("Ready to Play!");

        startAnimation();
    }

    /**
     * Start animation
     */
    private void startAnimation() {
        animationTimer = new Timer(16, e -> {
            animationProgress = Math.min(1.0f, animationProgress + 0.01f);

            // Update loading step
            currentLoadingStep = (int) (animationProgress * loadingSteps.size());
            if (currentLoadingStep >= loadingSteps.size()) {
                currentLoadingStep = loadingSteps.size() - 1;
            }

            // Emit particles
            for (int i = 0; i < 2; i++) {
                int x = (int) (Math.random() * getWidth());
                int y = (int) (Math.random() * getHeight());
                particleEffect.emit(x, y);
            }
            particleEffect.update();

            if (animationProgress >= 1.0f) {
                animationTimer.stop();
            }

            repaint();
        });
        animationTimer.start();
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();

        // Draw background gradient
        GradientPaint gradient = new GradientPaint(0, 0, ColorUtils.DARK_BG,
                width, height, ColorUtils.NAVY);
        g2d.setPaint(gradient);
        g2d.fillRect(0, 0, width, height);

        // Draw animated background elements
        drawAnimatedShapes(g2d);

        // Draw title
        drawTitle(g2d);

        // Draw loading bar
        drawLoadingBar(g2d);

        // Draw loading text
        drawLoadingText(g2d);

        // Draw particles
        particleEffect.draw(g2d);

        // Draw version info
        g2d.setFont(FontUtils.getSmallFont(10));
        g2d.setColor(ColorUtils.TEXT_GRAY);
        g2d.drawString("v1.0.0 | Powered by Java Swing", 20, getHeight() - 15);
    }

    /**
     * Draw animated background shapes
     */
    private void drawAnimatedShapes(Graphics2D g2d) {
        long time = System.currentTimeMillis() - startTime;
        float progress = (time % 4000) / 4000.0f;

        for (int i = 0; i < 3; i++) {
            float x = (float) (Math.sin(progress * 2 + i) * 150 + getWidth() / 2);
            float y = (float) (Math.cos(progress * 1.5 + i) * 120 + 100);
            int size = 40 + (int) (Math.sin(progress * 2 + i) * 15);

            Color color = i == 0 ? ColorUtils.NEON_PURPLE :
                         i == 1 ? ColorUtils.NEON_CYAN : ColorUtils.ACCENT_PINK;
            g2d.setColor(ColorUtils.withAlpha(color, 25));
            g2d.fillOval((int) (x - size / 2), (int) (y - size / 2), size, size);
        }
    }

    /**
     * Draw title with animation
     */
    private void drawTitle(Graphics2D g2d) {
        g2d.setFont(FontUtils.getTitleFont(52));

        // Animated color shift
        float colorProgress = (float) Math.sin(System.currentTimeMillis() / 1000.0f) * 0.5f + 0.5f;
        Color titleColor = ColorUtils.blend(ColorUtils.NEON_CYAN, ColorUtils.NEON_PURPLE, colorProgress);
        g2d.setColor(titleColor);

        // Apply scale animation
        String title = "GameVerse Hub";
        FontMetrics fm = g2d.getFontMetrics();
        int textX = (getWidth() - fm.stringWidth(title)) / 2;
        int textY = 100;

        g2d.drawString(title, textX, textY);

        // Draw glow effect
        for (int i = 1; i <= 3; i++) {
            g2d.setColor(ColorUtils.withAlpha(titleColor, 50 / i));
            g2d.setStroke(new BasicStroke(i * 0.5f));
            g2d.drawString(title, textX - i, textY - i);
        }
    }

    /**
     * Draw animated loading bar
     */
    private void drawLoadingBar(Graphics2D g2d) {
        int barWidth = 300;
        int barHeight = 8;
        int barX = (getWidth() - barWidth) / 2;
        int barY = 220;

        // Background
        g2d.setColor(ColorUtils.DARK_NAVY);
        g2d.fillRoundRect(barX, barY, barWidth, barHeight, 4, 4);

        // Progress bar with gradient
        float progress = AnimationUtils.easeOutCubic(animationProgress);
        int filledWidth = (int) (barWidth * progress);

        GradientPaint barGradient = new GradientPaint(barX, barY,
                ColorUtils.NEON_PURPLE, barX + filledWidth, barY, ColorUtils.NEON_CYAN);
        g2d.setPaint(barGradient);
        g2d.fillRoundRect(barX, barY, filledWidth, barHeight, 4, 4);

        // Border
        g2d.setColor(ColorUtils.GLOW_CYAN);
        g2d.setStroke(new BasicStroke(1.5f));
        g2d.drawRoundRect(barX, barY, barWidth, barHeight, 4, 4);

        // Percentage
        g2d.setFont(FontUtils.getBodyFont(14));
        g2d.setColor(ColorUtils.WHITE_TEXT);
        String percentText = String.format("%d%%", (int) (animationProgress * 100));
        FontMetrics fm = g2d.getFontMetrics();
        g2d.drawString(percentText, (getWidth() - fm.stringWidth(percentText)) / 2, barY - 10);
    }

    /**
     * Draw loading text
     */
    private void drawLoadingText(Graphics2D g2d) {
        g2d.setFont(FontUtils.getBodyFont(14));
        g2d.setColor(ColorUtils.WHITE_TEXT);

        String loadingText = loadingSteps.get(currentLoadingStep);
        FontMetrics fm = g2d.getFontMetrics();
        int textX = (getWidth() - fm.stringWidth(loadingText)) / 2;
        g2d.drawString(loadingText, textX, 280);

        // Draw loading dots animation
        long time = System.currentTimeMillis();
        int dotCount = (int) ((time / 300) % 4);
        String dots = ".".repeat(dotCount);
        g2d.drawString(dots, textX + fm.stringWidth(loadingText) + 5, 280);
    }

    /**
     * Close splash screen
     */
    public void closeSplash() {
        if (animationTimer != null) {
            animationTimer.stop();
        }
        dispose();
    }

    /**
     * Wait for splash to complete
     */
    public void waitForCompletion() {
        try {
            while (animationProgress < 1.0f) {
                Thread.sleep(50);
            }
            Thread.sleep(500); // Show complete screen for a moment
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
