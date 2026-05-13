package com.gamereverse.hub.ui;

import com.gamereverse.hub.games.*;
import com.gamereverse.hub.models.User;
import com.gamereverse.hub.services.AuthenticationService;
import com.gamereverse.hub.services.ScoreboardService;
import com.gamereverse.hub.utils.ColorUtils;
import com.gamereverse.hub.utils.FontUtils;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * DashboardPanel - Main gaming dashboard with game selection and statistics
 * Demonstrates complex UI composition and game lifecycle management
 */
public class DashboardPanel extends JPanel {
    private User currentUser;
    private ScoreboardService scoreboardService;
    private AuthenticationService authService;
    private Runnable onLogout;
    private Runnable onGameStart;
    private JLabel welcomeLabel;
    private JLabel clockLabel;
    private JPanel gamesPanel;
    private JTextArea statsArea;
    private Timer clockTimer;
    private long startTime;
    private ParticleEffect particleEffect;
    private Timer animationTimer;

    public DashboardPanel(Runnable onLogout) {
        this.onLogout = onLogout;
        this.authService = AuthenticationService.getInstance();
        this.scoreboardService = ScoreboardService.getInstance();
        this.currentUser = authService.getCurrentUser();
        this.particleEffect = new ParticleEffect(ColorUtils.NEON_PURPLE, 150);
        this.startTime = System.currentTimeMillis();

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setOpaque(false);

        initUI();
        startAnimation();
        startClock();
    }

    /**
     * Initialize UI components
     */
    private void initUI() {
        // Top panel - Welcome and profile
        JPanel topPanel = createTopPanel();
        add(topPanel, BorderLayout.NORTH);

        // Center panel - Games
        JPanel centerPanel = createCenterPanel();
        add(centerPanel, BorderLayout.CENTER);

        // Bottom panel - Stats and controls
        JPanel bottomPanel = createBottomPanel();
        add(bottomPanel, BorderLayout.SOUTH);
    }

    /**
     * Create top panel with welcome message and clock
     */
    private JPanel createTopPanel() {
        GlassPanel topPanel = new GlassPanel(0.8f, ColorUtils.DARK_NAVY, 20);
        topPanel.setLayout(new BorderLayout(10, 0));
        topPanel.setPreferredSize(new Dimension(900, 100));

        // Welcome label
        welcomeLabel = new JLabel(String.format("👋 Welcome, %s!", currentUser.getUsername()));
        welcomeLabel.setFont(FontUtils.getTitleFont(28));
        welcomeLabel.setForeground(ColorUtils.NEON_CYAN);

        // Clock label
        clockLabel = new JLabel();
        clockLabel.setFont(FontUtils.getHeadingFont(18));
        clockLabel.setForeground(ColorUtils.NEON_PURPLE);
        clockLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        topPanel.add(welcomeLabel, BorderLayout.WEST);
        topPanel.add(clockLabel, BorderLayout.EAST);

        return topPanel;
    }

    /**
     * Create center panel with game cards
     */
    private JPanel createCenterPanel() {
        JPanel container = new JPanel();
        container.setOpaque(false);
        container.setLayout(new BorderLayout(10, 10));

        // Title
        JLabel gamesTitle = new JLabel("🎮 Available Games");
        gamesTitle.setFont(FontUtils.getTitleFont(24));
        gamesTitle.setForeground(ColorUtils.GLOW_CYAN);

        // Games grid
        gamesPanel = new JPanel();
        gamesPanel.setOpaque(false);
        gamesPanel.setLayout(new GridLayout(1, 3, 20, 0));

        // Create game cards
        AnimatedCard tictactoeCard = createGameCard("TIC TAC TOE", ColorUtils.DARK_NAVY, ColorUtils.NEON_PURPLE,
                () -> startGame(new TicTacToe()));

        AnimatedCard quizCard = createGameCard("QUIZ GAME", ColorUtils.DARK_NAVY, ColorUtils.NEON_CYAN,
                () -> startGame(new QuizGame()));

        AnimatedCard guessCard = createGameCard("NUMBER GUESS", ColorUtils.DARK_NAVY, ColorUtils.ACCENT_PINK,
                () -> startGame(new NumberGuessingGame()));

        gamesPanel.add(tictactoeCard);
        gamesPanel.add(quizCard);
        gamesPanel.add(guessCard);

        container.add(gamesTitle, BorderLayout.NORTH);
        container.add(gamesPanel, BorderLayout.CENTER);

        return container;
    }

    /**
     * Create bottom panel with statistics and controls
     */
    private JPanel createBottomPanel() {
        JPanel container = new JPanel();
        container.setOpaque(false);
        container.setLayout(new BorderLayout(10, 10));

        // Stats panel
        GlassPanel statsPanel = new GlassPanel(0.8f, ColorUtils.NAVY, 15);
        statsPanel.setLayout(new BorderLayout());
        statsPanel.setPreferredSize(new Dimension(900, 150));

        statsArea = new JTextArea();
        statsArea.setFont(FontUtils.getMonospaceFont(11));
        statsArea.setForeground(ColorUtils.SUCCESS_GREEN);
        statsArea.setBackground(ColorUtils.DARK_BG);
        statsArea.setEditable(false);
        statsArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        statsArea.setText(scoreboardService.getStatisticsSummary());

        statsPanel.add(new JScrollPane(statsArea), BorderLayout.CENTER);

        // Buttons panel
        GlassPanel buttonPanel = new GlassPanel(0.8f, ColorUtils.DARK_NAVY, 15);
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setPreferredSize(new Dimension(900, 80));

        AnimatedButton refreshButton = new AnimatedButton("Refresh Stats", ColorUtils.SOFT_BLUE, ColorUtils.NEON_CYAN);
        refreshButton.setPreferredSize(new Dimension(130, 40));
        refreshButton.addActionListener(e -> statsArea.setText(scoreboardService.getStatisticsSummary()));

        AnimatedButton logoutButton = new AnimatedButton("Logout", ColorUtils.WARNING_ORANGE, ColorUtils.ERROR_RED);
        logoutButton.setPreferredSize(new Dimension(130, 40));
        logoutButton.addActionListener(e -> handleLogout());

        AnimatedButton exitButton = new AnimatedButton("Exit App", ColorUtils.ERROR_RED, ColorUtils.ACCENT_PINK);
        exitButton.setPreferredSize(new Dimension(130, 40));
        exitButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(refreshButton);
        buttonPanel.add(logoutButton);
        buttonPanel.add(exitButton);

        container.add(statsPanel, BorderLayout.NORTH);
        container.add(buttonPanel, BorderLayout.SOUTH);

        return container;
    }

    /**
     * Create a game card
     */
    private AnimatedCard createGameCard(String gameName, Color baseColor, Color accentColor, Runnable onClick) {
        AnimatedCard card = new AnimatedCard(gameName, baseColor, accentColor);
        card.setOnClickListener(onClick);
        return card;
    }

    /**
     * Start a game
     */
    private void startGame(Game game) {
        JDialog gameWindow = new JDialog((Frame) null, game.getGameName(), true);
        gameWindow.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        gameWindow.setSize(800, 600);
        gameWindow.setLocationRelativeTo(null);
        gameWindow.setResizable(false);

        // Set game end listener
        game.setOnGameEndListener(() -> gameWindow.dispose());

        gameWindow.add(game);
        gameWindow.setVisible(true);

        // Update stats after game
        statsArea.setText(scoreboardService.getStatisticsSummary());
    }

    /**
     * Handle logout
     */
    private void handleLogout() {
        int response = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?",
                "Confirm Logout", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (response == JOptionPane.YES_OPTION) {
            cleanup();
            authService.logout();
            if (onLogout != null) {
                onLogout.run();
            }
        }
    }

    /**
     * Start animation loop
     */
    private void startAnimation() {
        animationTimer = new Timer(16, e -> {
            if (Math.random() < 0.2) {
                int x = (int) (Math.random() * getWidth());
                int y = (int) (Math.random() * getHeight());
                particleEffect.emit(x, y);
            }
            particleEffect.update();
            repaint();
        });
        animationTimer.start();
    }

    /**
     * Start clock update
     */
    private void startClock() {
        clockTimer = new Timer(1000, e -> updateClock());
        clockTimer.start();
        updateClock();
    }

    /**
     * Update clock display
     */
    private void updateClock() {
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        SimpleDateFormat dateFormat = new SimpleDateFormat("EEE, MMM dd");
        Date now = new Date();
        clockLabel.setText(String.format("🕐 %s | %s", sdf.format(now), dateFormat.format(now)));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw animated background
        drawAnimatedBackground(g2d);

        // Draw particles
        particleEffect.draw(g2d);
    }

    /**
     * Draw animated background
     */
    private void drawAnimatedBackground(Graphics2D g2d) {
        int width = getWidth();
        int height = getHeight();
        long time = System.currentTimeMillis() - startTime;
        float progress = (time % 6000) / 6000.0f;

        // Gradient animation
        GradientPaint gradient = new GradientPaint(0, 0, ColorUtils.DARK_BG,
                width, height, ColorUtils.NAVY);
        g2d.setPaint(gradient);
        g2d.fillRect(0, 0, width, height);

        // Draw floating elements
        drawFloatingElements(g2d, progress);
    }

    /**
     * Draw floating elements in background
     */
    private void drawFloatingElements(Graphics2D g2d, float progress) {
        for (int i = 0; i < 2; i++) {
            float x = (float) (Math.sin(progress * 2 + i) * 200 + getWidth() / 2);
            float y = (float) (Math.cos(progress * 1.5 + i) * 200 + getHeight() / 2);

            Color color = i == 0 ? ColorUtils.NEON_CYAN : ColorUtils.NEON_PURPLE;
            g2d.setColor(ColorUtils.withAlpha(color, 15));
            g2d.fillOval((int) (x - 40), (int) (y - 40), 80, 80);
        }
    }

    /**
     * Cleanup resources
     */
    public void cleanup() {
        if (animationTimer != null) {
            animationTimer.stop();
        }
        if (clockTimer != null) {
            clockTimer.stop();
        }
    }
}
