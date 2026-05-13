package com.gamereverse.hub.games;

import com.gamereverse.hub.models.GameResult;
import com.gamereverse.hub.ui.AnimatedButton;
import com.gamereverse.hub.ui.GlassPanel;
import com.gamereverse.hub.utils.ColorUtils;
import com.gamereverse.hub.utils.FontUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Line2D;

/**
 * TicTacToe - Two-player Tic Tac Toe game
 * Demonstrates game logic, UI interaction, and win detection
 */
public class TicTacToe extends Game {
    // Game board: 0 = empty, 1 = X (Player 1), 2 = O (Player 2)
    private int[][] board;
    private int currentPlayer; // 1 for X, 2 for O
    private GameState gameState;
    private int cellSize;
    private int boardPadding;
    private int[] winningLine; // Stores winning line coordinates if game is won

    // Game result tracking
    private int player1Score = 0;
    private int player2Score = 0;
    private int drawScore = 0;

    // UI Components
    private AnimatedButton resetButton;
    private JLabel statusLabel;
    private JLabel scoreLabel;

    public enum GameState {
        PLAYING, PLAYER1_WIN, PLAYER2_WIN, DRAW
    }

    public TicTacToe() {
        super("Tic Tac Toe");
        board = new int[3][3];
        currentPlayer = 1;
        gameState = GameState.PLAYING;
        cellSize = 100;
        boardPadding = 20;
        winningLine = null;

        setLayout(new BorderLayout());
        initUI();
        startGame();

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                handleBoardClick(e.getX(), e.getY());
            }
        });
    }

    /**
     * Initialize UI components
     */
    private void initUI() {
        // Top panel - status
        GlassPanel topPanel = new GlassPanel(0.7f, ColorUtils.DARK_NAVY, 15);
        topPanel.setLayout(new BorderLayout());
        topPanel.setPreferredSize(new Dimension(400, 80));

        statusLabel = new JLabel("Player 1 (X) - Your Turn");
        statusLabel.setFont(FontUtils.getHeadingFont(18));
        statusLabel.setForeground(ColorUtils.WHITE_TEXT);
        topPanel.add(statusLabel, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);

        // Middle panel - board
        JPanel centerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawBoard((Graphics2D) g);
            }
        };
        centerPanel.setOpaque(false);
        add(centerPanel, BorderLayout.CENTER);

        // Bottom panel - buttons and score
        GlassPanel bottomPanel = new GlassPanel(0.7f, ColorUtils.DARK_NAVY, 15);
        bottomPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        bottomPanel.setPreferredSize(new Dimension(400, 100));

        scoreLabel = new JLabel(String.format("X: %d | Draws: %d | O: %d", player1Score, drawScore, player2Score));
        scoreLabel.setFont(FontUtils.getBodyFont(14));
        scoreLabel.setForeground(ColorUtils.WHITE_TEXT);

        resetButton = new AnimatedButton("Restart Game", ColorUtils.NEON_PURPLE, ColorUtils.NEON_CYAN);
        resetButton.setPreferredSize(new Dimension(150, 40));
        resetButton.addActionListener(e -> resetGame());

        bottomPanel.add(scoreLabel);
        bottomPanel.add(resetButton);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    /**
     * Draw the game board
     */
    private void drawBoard(Graphics2D g2d) {
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2 - 20;
        int boardSize = cellSize * 3 + boardPadding * 2;

        int startX = centerX - boardSize / 2;
        int startY = centerY - boardSize / 2;

        // Draw grid
        g2d.setStroke(new BasicStroke(2.0f));
        g2d.setColor(ColorUtils.NEON_CYAN);

        // Vertical lines
        for (int i = 1; i < 3; i++) {
            int x = startX + boardPadding + i * cellSize;
            g2d.drawLine(x, startY + boardPadding, x, startY + boardPadding + cellSize * 3);
        }

        // Horizontal lines
        for (int i = 1; i < 3; i++) {
            int y = startY + boardPadding + i * cellSize;
            g2d.drawLine(startX + boardPadding, y, startX + boardPadding + cellSize * 3, y);
        }

        // Draw grid border
        g2d.setColor(ColorUtils.GLOW_CYAN);
        g2d.setStroke(new BasicStroke(3.0f));
        g2d.drawRect(startX + boardPadding, startY + boardPadding, cellSize * 3, cellSize * 3);

        // Draw X and O marks
        g2d.setFont(FontUtils.getTitleFont(60));
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                int x = startX + boardPadding + col * cellSize + cellSize / 2;
                int y = startY + boardPadding + row * cellSize + cellSize / 2;

                if (board[row][col] == 1) {
                    g2d.setColor(ColorUtils.NEON_PURPLE);
                    drawCenteredString(g2d, "X", x, y + 20);
                } else if (board[row][col] == 2) {
                    g2d.setColor(ColorUtils.NEON_CYAN);
                    drawCenteredString(g2d, "O", x, y + 20);
                }
            }
        }

        // Draw winning line if game is won
        if (winningLine != null) {
            g2d.setStroke(new BasicStroke(4.0f));
            g2d.setColor(ColorUtils.SUCCESS_GREEN);
            int x1 = startX + boardPadding + winningLine[1] * cellSize + cellSize / 2;
            int y1 = startY + boardPadding + winningLine[0] * cellSize + cellSize / 2;
            int x2 = startX + boardPadding + winningLine[3] * cellSize + cellSize / 2;
            int y2 = startY + boardPadding + winningLine[2] * cellSize + cellSize / 2;
            g2d.drawLine(x1, y1, x2, y2);
        }
    }

    /**
     * Utility to draw centered string
     */
    private void drawCenteredString(Graphics2D g2d, String text, int x, int y) {
        FontMetrics fm = g2d.getFontMetrics();
        int textX = x - fm.stringWidth(text) / 2;
        int textY = y + fm.getAscent() / 2;
        g2d.drawString(text, textX, textY);
    }

    /**
     * Handle board click
     */
    private void handleBoardClick(int mouseX, int mouseY) {
        if (gameState != GameState.PLAYING) {
            return;
        }

        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2 - 20;
        int boardSize = cellSize * 3 + boardPadding * 2;

        int startX = centerX - boardSize / 2 + boardPadding;
        int startY = centerY - boardSize / 2 + boardPadding;

        int col = (mouseX - startX) / cellSize;
        int row = (mouseY - startY) / cellSize;

        // Verify valid move
        if (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == 0) {
            board[row][col] = currentPlayer;
            checkGameState();
            repaint();

            if (gameState == GameState.PLAYING) {
                currentPlayer = currentPlayer == 1 ? 2 : 1;
                updateStatusLabel();
            } else {
                handleGameEnd();
            }
        }
    }

    /**
     * Check if game has ended
     */
    private void checkGameState() {
        // Check rows and columns
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != 0 && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                gameState = board[i][0] == 1 ? GameState.PLAYER1_WIN : GameState.PLAYER2_WIN;
                winningLine = new int[]{i, 0, i, 2};
                return;
            }
            if (board[0][i] != 0 && board[0][i] == board[1][i] && board[1][i] == board[2][i]) {
                gameState = board[0][i] == 1 ? GameState.PLAYER1_WIN : GameState.PLAYER2_WIN;
                winningLine = new int[]{0, i, 2, i};
                return;
            }
        }

        // Check diagonals
        if (board[0][0] != 0 && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            gameState = board[0][0] == 1 ? GameState.PLAYER1_WIN : GameState.PLAYER2_WIN;
            winningLine = new int[]{0, 0, 2, 2};
            return;
        }
        if (board[0][2] != 0 && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            gameState = board[0][2] == 1 ? GameState.PLAYER1_WIN : GameState.PLAYER2_WIN;
            winningLine = new int[]{0, 2, 2, 0};
            return;
        }

        // Check for draw
        boolean isBoardFull = true;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == 0) {
                    isBoardFull = false;
                    break;
                }
            }
        }

        if (isBoardFull) {
            gameState = GameState.DRAW;
        }
    }

    /**
     * Handle game end
     */
    private void handleGameEnd() {
        if (gameState == GameState.PLAYER1_WIN) {
            player1Score++;
            statusLabel.setText("🎉 Player 1 (X) Wins!");
            recordGameResult(GameResult.ResultType.WIN, player1Score);
        } else if (gameState == GameState.PLAYER2_WIN) {
            player2Score++;
            statusLabel.setText("🎉 Player 2 (O) Wins!");
            recordGameResult(GameResult.ResultType.LOSS, player2Score);
        } else if (gameState == GameState.DRAW) {
            drawScore++;
            statusLabel.setText("🤝 It's a Draw!");
            recordGameResult(GameResult.ResultType.DRAW, 0);
        }
        updateScoreLabel();
    }

    /**
     * Update status label
     */
    private void updateStatusLabel() {
        String playerName = currentPlayer == 1 ? "Player 1 (X)" : "Player 2 (O)";
        statusLabel.setText(playerName + " - Your Turn");
    }

    /**
     * Update score label
     */
    private void updateScoreLabel() {
        scoreLabel.setText(String.format("X: %d | Draws: %d | O: %d", player1Score, drawScore, player2Score));
    }

    @Override
    public void startGame() {
        statusLabel.setText("Player 1 (X) - Your Turn");
    }

    @Override
    public void endGame() {
        isGameActive = false;
        notifyGameEnd();
    }

    @Override
    public void resetGame() {
        board = new int[3][3];
        currentPlayer = 1;
        gameState = GameState.PLAYING;
        winningLine = null;
        updateStatusLabel();
        repaint();
    }
}
