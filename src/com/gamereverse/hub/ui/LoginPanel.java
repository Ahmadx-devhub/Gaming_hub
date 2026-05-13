package com.gamereverse.hub.ui;

import com.gamereverse.hub.services.AuthenticationService;
import com.gamereverse.hub.utils.ColorUtils;
import com.gamereverse.hub.utils.FontUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.geom.Ellipse2D;

/**
 * LoginPanel - Modern animated login screen
 * Demonstrates custom UI rendering, animations, and event handling
 */
public class LoginPanel extends JPanel {
    private AnimatedTextField usernameField;
    private JPasswordField passwordField;
    private JCheckBox robotCheckBox;
    private AnimatedButton loginButton;
    private AnimatedButton exitButton;
    private JLabel titleLabel;
    private JLabel errorLabel;
    private ParticleEffect particleEffect;
    private Timer animationTimer;
    private long startTime;
    private Runnable onLoginSuccess;

    public LoginPanel(Runnable onLoginSuccess) {
        this.onLoginSuccess = onLoginSuccess;
        this.particleEffect = new ParticleEffect(ColorUtils.NEON_CYAN, 100);
        this.startTime = System.currentTimeMillis();

        setLayout(null);
        setOpaque(true);
        initUI();
        startAnimation();
    }

    /**
     * Initialize UI components
     */
    private void initUI() {
        setBackground(ColorUtils.DARK_BG);

        // Title
        titleLabel = new JLabel("GameVerse Hub");
        titleLabel.setFont(FontUtils.getTitleFont(48));
        titleLabel.setForeground(ColorUtils.NEON_CYAN);
        titleLabel.setBounds(150, 80, 500, 80);
        add(titleLabel);

        // Glass panel for login form
        GlassPanel glassPanel = new GlassPanel(0.8f, ColorUtils.DARK_NAVY, 20);
        glassPanel.setBounds(200, 200, 400, 350);
        add(glassPanel);

        // Username field
        usernameField = new AnimatedTextField("Username");
        usernameField.setBounds(220, 250, 360, 50);
        usernameField.setFont(FontUtils.getBodyFont(14));
        add(usernameField);

        // Password field
        passwordField = new JPasswordField();
        passwordField.setBounds(220, 320, 360, 50);
        passwordField.setFont(FontUtils.getBodyFont(14));
        passwordField.setBackground(ColorUtils.withAlpha(ColorUtils.NAVY, 200));
        passwordField.setForeground(ColorUtils.WHITE_TEXT);
        passwordField.setCaretColor(ColorUtils.NEON_CYAN);
        passwordField.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        add(passwordField);

        // Robot checkbox
        robotCheckBox = new JCheckBox("I am not a robot");
        robotCheckBox.setFont(FontUtils.getBodyFont(12));
        robotCheckBox.setForeground(ColorUtils.WHITE_TEXT);
        robotCheckBox.setBackground(new Color(0, 0, 0, 0));
        robotCheckBox.setFocusPainted(false);
        robotCheckBox.setBounds(220, 390, 200, 30);
        add(robotCheckBox);

        // Error label
        errorLabel = new JLabel();
        errorLabel.setFont(FontUtils.getBodyFont(12));
        errorLabel.setForeground(ColorUtils.ERROR_RED);
        errorLabel.setBounds(220, 420, 360, 20);
        add(errorLabel);

        // Login button
        loginButton = new AnimatedButton("LOGIN", ColorUtils.NEON_PURPLE, ColorUtils.NEON_CYAN);
        loginButton.setBounds(220, 460, 100, 45);
        loginButton.addActionListener(e -> handleLogin());
        add(loginButton);

        // Exit button
        exitButton = new AnimatedButton("EXIT", ColorUtils.ACCENT_PINK, ColorUtils.ERROR_RED);
        exitButton.setBounds(330, 460, 100, 45);
        exitButton.addActionListener(e -> handleExit());
        add(exitButton);

        // Demo users label
        JLabel demoLabel = new JLabel("Demo: admin | player | gamer (password: same + 123)");
        demoLabel.setFont(FontUtils.getSmallFont(10));
        demoLabel.setForeground(ColorUtils.TEXT_GRAY);
        demoLabel.setBounds(200, 550, 400, 20);
        add(demoLabel);
    }

    /**
     * Start animation loop
     */
    private void startAnimation() {
        animationTimer = new Timer(16, e -> {
            // Emit particles at mouse/random positions
            if (Math.random() < 0.3) {
                int x = (int) (Math.random() * getWidth());
                int y = (int) (Math.random() * getHeight());
                particleEffect.emit(x, y);
            }

            particleEffect.update();
            repaint();
        });
        animationTimer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw animated background gradient
        int width = getWidth();
        int height = getHeight();
        long time = System.currentTimeMillis() - startTime;
        float animProgress = (time % 5000) / 5000.0f;

        GradientPaint gradient = new GradientPaint(0, 0, ColorUtils.DARK_BG,
                width, height, ColorUtils.NAVY);
        g2d.setPaint(gradient);
        g2d.fillRect(0, 0, width, height);

        // Draw animated background shapes
        drawAnimatedShapes(g2d, animProgress);

        // Draw particle effects
        particleEffect.draw(g2d);
    }

    /**
     * Draw animated background shapes
     */
    private void drawAnimatedShapes(Graphics2D g2d, float progress) {
        // Draw floating circles with animation
        for (int i = 0; i < 3; i++) {
            float x = (float) (Math.sin(progress * 2 + i) * 150 + getWidth() / 2);
            float y = (float) (Math.cos(progress * 1.5 + i) * 150 + getHeight() / 2);
            int size = 50 + (int) (Math.sin(progress * 2 + i) * 20);

            Color color = i == 0 ? ColorUtils.NEON_PURPLE :
                         i == 1 ? ColorUtils.NEON_CYAN : ColorUtils.ACCENT_PINK;
            g2d.setColor(ColorUtils.withAlpha(color, 20));
            g2d.fillOval((int) (x - size / 2), (int) (y - size / 2), size, size);
        }
    }

    /**
     * Handle login button click
     */
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        boolean robotChecked = robotCheckBox.isSelected();

        // Validate
        if (username.isEmpty() || password.isEmpty() || !robotChecked) {
            errorLabel.setText("❌ Please fill all fields and check the robot checkbox!");
            return;
        }

        // Attempt authentication
        AuthenticationService authService = AuthenticationService.getInstance();
        if (authService.authenticate(username, password, robotChecked)) {
            errorLabel.setForeground(ColorUtils.SUCCESS_GREEN);
            errorLabel.setText("✓ Login successful! Welcome, " + username);
            
            Timer successTimer = new Timer(1000, e -> {
                animationTimer.stop();
                if (onLoginSuccess != null) {
                    onLoginSuccess.run();
                }
            });
            successTimer.setRepeats(false);
            successTimer.start();
        } else {
            errorLabel.setForeground(ColorUtils.ERROR_RED);
            errorLabel.setText("❌ Invalid credentials! Please try again.");
            // Shake animation on error
            animateError();
        }
    }

    /**
     * Handle exit button click
     */
    private void handleExit() {
        animationTimer.stop();
        System.exit(0);
    }

    /**
     * Animate error shake effect
     */
    private void animateError() {
        // Simple shake effect
        int originalX = usernameField.getX();
        for (int i = 0; i < 10; i++) {
            final int offset = i % 2 == 0 ? -5 : 5;
            SwingUtilities.invokeLater(() -> {
                usernameField.setBounds(originalX + offset, usernameField.getY(), usernameField.getWidth(), usernameField.getHeight());
            });
        }
    }

    /**
     * Cleanup method
     */
    public void cleanup() {
        if (animationTimer != null) {
            animationTimer.stop();
        }
    }
}
