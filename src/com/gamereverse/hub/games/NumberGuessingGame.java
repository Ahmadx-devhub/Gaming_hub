package com.gamereverse.hub.games;

import com.gamereverse.hub.models.GameResult;
import com.gamereverse.hub.ui.AnimatedButton;
import com.gamereverse.hub.ui.AnimatedTextField;
import com.gamereverse.hub.ui.GlassPanel;
import com.gamereverse.hub.utils.ColorUtils;
import com.gamereverse.hub.utils.FontUtils;

import javax.swing.*;
import java.awt.*;

/**
 * NumberGuessingGame - Guess the number game
 * Demonstrates game logic with hints, attempt tracking, and win/loss detection
 */
public class NumberGuessingGame extends Game {
    private int secretNumber;
    private int attempts;
    private int maxAttempts = 10;
    private int totalWins = 0;
    private int totalLosses = 0;
    private ImageIcon debugIcon;

    // UI Components
    private JLabel titleLabel;
    private JLabel hintLabel;
    private JLabel attemptsLabel;
    private JLabel statsLabel;
    private AnimatedTextField guessField;
    private AnimatedButton submitButton;
    private AnimatedButton resetButton;
    private JLabel feedbackLabel;

    public NumberGuessingGame() {
        super("Number Guessing");
        this.attempts = 0;
        initUI();
        startGame();
    }

    /**
     * Initialize UI components
     */
    private void initUI() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // Title Panel
        GlassPanel titlePanel = new GlassPanel(0.7f, ColorUtils.DARK_NAVY, 15);
        titlePanel.setLayout(new BorderLayout());
        titlePanel.setPreferredSize(new Dimension(500, 100));

        titleLabel = new JLabel("Guess the Number (1-100)");
        titleLabel.setFont(FontUtils.getTitleFont(28));
        titleLabel.setForeground(ColorUtils.NEON_CYAN);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        titlePanel.add(titleLabel, BorderLayout.CENTER);
        add(titlePanel, BorderLayout.NORTH);

        // Input Panel
        GlassPanel inputPanel = new GlassPanel(0.7f, ColorUtils.NAVY, 15);
        inputPanel.setLayout(new GridLayout(4, 1, 10, 15));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        hintLabel = new JLabel("Hint: Start guessing!");
        hintLabel.setFont(FontUtils.getHeadingFont(16));
        hintLabel.setForeground(ColorUtils.NEON_PURPLE);

        guessField = new AnimatedTextField("Enter your guess...");
        guessField.setFont(FontUtils.getBodyFont(16));
        guessField.setPreferredSize(new Dimension(300, 45));

        feedbackLabel = new JLabel("Good luck!");
        feedbackLabel.setFont(FontUtils.getBodyFont(14));
        feedbackLabel.setForeground(ColorUtils.WHITE_TEXT);

        attemptsLabel = new JLabel(String.format("Attempts: 0/%d", maxAttempts));
        attemptsLabel.setFont(FontUtils.getHeadingFont(14));
        attemptsLabel.setForeground(ColorUtils.SOFT_BLUE);

        inputPanel.add(hintLabel);
        inputPanel.add(guessField);
        inputPanel.add(feedbackLabel);
        inputPanel.add(attemptsLabel);

        add(inputPanel, BorderLayout.CENTER);

        // Button Panel
        GlassPanel buttonPanel = new GlassPanel(0.7f, ColorUtils.DARK_NAVY, 15);
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 15));
        buttonPanel.setPreferredSize(new Dimension(500, 100));

        submitButton = new AnimatedButton("Submit Guess", ColorUtils.SUCCESS_GREEN, ColorUtils.NEON_CYAN);
        submitButton.setPreferredSize(new Dimension(150, 45));
        submitButton.addActionListener(e -> submitGuess());

        resetButton = new AnimatedButton("New Game", ColorUtils.NEON_PURPLE, ColorUtils.ACCENT_PINK);
        resetButton.setPreferredSize(new Dimension(150, 45));
        resetButton.addActionListener(e -> resetGame());

        statsLabel = new JLabel(String.format("Wins: %d | Losses: %d", totalWins, totalLosses));
        statsLabel.setFont(FontUtils.getBodyFont(12));
        statsLabel.setForeground(ColorUtils.WHITE_TEXT);

        buttonPanel.add(submitButton);
        buttonPanel.add(resetButton);
        buttonPanel.add(statsLabel);

        add(buttonPanel, BorderLayout.SOUTH);

        // Allow Enter key to submit
        guessField.addActionListener(e -> submitGuess());
    }

    /**
     * Submit a guess
     */
    private void submitGuess() {
        String input = guessField.getText().trim();

        if (input.isEmpty()) {
            feedbackLabel.setText("❌ Please enter a number!");
            feedbackLabel.setForeground(ColorUtils.ERROR_RED);
            return;
        }

        try {
            int guess = Integer.parseInt(input);

            if (guess < 1 || guess > 100) {
                feedbackLabel.setText("❌ Number must be between 1 and 100!");
                feedbackLabel.setForeground(ColorUtils.ERROR_RED);
                return;
            }

            attempts++;
            attemptsLabel.setText(String.format("Attempts: %d/%d", attempts, maxAttempts));

            if (guess == secretNumber) {
                handleWin();
            } else if (guess < secretNumber) {
                feedbackLabel.setText("📈 Too low! Try a higher number.");
                feedbackLabel.setForeground(ColorUtils.NEON_PURPLE);
                updateHintLabel(true);
            } else {
                feedbackLabel.setText("📉 Too high! Try a lower number.");
                feedbackLabel.setForeground(ColorUtils.NEON_PURPLE);
                updateHintLabel(false);
            }

            if (attempts >= maxAttempts && guess != secretNumber) {
                handleLoss();
            }

        } catch (NumberFormatException e) {
            feedbackLabel.setText("❌ Invalid input! Enter a number.");
            feedbackLabel.setForeground(ColorUtils.ERROR_RED);
        }

        guessField.setText("");
        guessField.requestFocus();
    }

    /**
     * Update hint based on guesses
     */
    private void updateHintLabel(boolean tooLow) {
        if (tooLow) {
            hintLabel.setText(String.format("The number is > than your last guess | Attempts: %d/%d", attempts, maxAttempts));
        } else {
            hintLabel.setText(String.format("The number is < than your last guess | Attempts: %d/%d", attempts, maxAttempts));
        }
    }

    /**
     * Handle win
     */
    private void handleWin() {
        totalWins++;
        feedbackLabel.setText(String.format("🎉 Correct! The number was %d! Won in %d attempts!", secretNumber, attempts));
        feedbackLabel.setForeground(ColorUtils.SUCCESS_GREEN);
        statsLabel.setText(String.format("Wins: %d | Losses: %d", totalWins, totalLosses));

        recordGameResult(GameResult.ResultType.WIN, maxAttempts - attempts);
        disableInput();
    }

    /**
     * Handle loss
     */
    private void handleLoss() {
        totalLosses++;
        feedbackLabel.setText(String.format("💀 Game Over! The number was %d. Better luck next time!", secretNumber));
        feedbackLabel.setForeground(ColorUtils.ERROR_RED);
        statsLabel.setText(String.format("Wins: %d | Losses: %d", totalWins, totalLosses));

        recordGameResult(GameResult.ResultType.LOSS, 0);
        disableInput();
    }

    /**
     * Disable input after game end
     */
    private void disableInput() {
        guessField.setEnabled(false);
        submitButton.setEnabled(false);
    }

    /**
     * Generate new secret number
     */
    private void generateSecretNumber() {
        secretNumber = (int) (Math.random() * 100) + 1;
    }

    @Override
    public void startGame() {
        generateSecretNumber();
        attempts = 0;
        guessField.setText("");
        guessField.setEnabled(true);
        submitButton.setEnabled(true);
        feedbackLabel.setText("Good luck! Start guessing...");
        feedbackLabel.setForeground(ColorUtils.WHITE_TEXT);
        hintLabel.setText("Guess a number between 1-100");
        attemptsLabel.setText(String.format("Attempts: 0/%d", maxAttempts));
    }

    @Override
    public void endGame() {
        disableInput();
        isGameActive = false;
        notifyGameEnd();
    }

    @Override
    public void resetGame() {
        startGame();
    }
}
