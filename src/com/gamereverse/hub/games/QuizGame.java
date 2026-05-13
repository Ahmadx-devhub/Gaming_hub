package com.gamereverse.hub.games;

import com.gamereverse.hub.models.GameResult;
import com.gamereverse.hub.ui.AnimatedButton;
import com.gamereverse.hub.ui.GlassPanel;
import com.gamereverse.hub.utils.ColorUtils;
import com.gamereverse.hub.utils.FontUtils;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;

/**
 * QuizGame - Interactive quiz game with multiple choice questions
 * Demonstrates game logic, timer management, and score tracking
 */
public class QuizGame extends Game {
    private List<Question> questions;
    private int currentQuestionIndex;
    private int correctAnswers;
    private int wrongAnswers;
    private int timePerQuestion;
    private int timeRemaining;
    private javax.swing.Timer questionTimer;
    private JLabel questionLabel;
    private JLabel timerLabel;
    private JLabel scoreLabel;
    private ButtonGroup answerGroup;
    private JPanel answerPanel;
    private AnimatedButton submitButton;
    private AnimatedButton skipButton;
    private boolean answered;

    /**
     * Question class - Represents a quiz question
     */
    private static class Question {
        String question;
        String[] options;
        int correctAnswer; // 0-based index

        Question(String question, String[] options, int correctAnswer) {
            this.question = question;
            this.options = options;
            this.correctAnswer = correctAnswer;
        }
    }

    public QuizGame() {
        super("Quiz Game");
        this.timePerQuestion = 15;
        this.correctAnswers = 0;
        this.wrongAnswers = 0;
        this.answered = false;
        initializeQuestions();
        currentQuestionIndex = 0;
        initUI();
        startGame();
    }

    /**
     * Initialize quiz questions
     */
    private void initializeQuestions() {
        questions = new ArrayList<>();
        questions.add(new Question("What is the capital of France?",
                new String[]{"London", "Paris", "Berlin", "Madrid"}, 1));
        questions.add(new Question("Which planet is closest to the Sun?",
                new String[]{"Venus", "Mercury", "Earth", "Mars"}, 1));
        questions.add(new Question("What is the largest ocean on Earth?",
                new String[]{"Atlantic", "Indian", "Arctic", "Pacific"}, 3));
        questions.add(new Question("Who wrote Romeo and Juliet?",
                new String[]{"J.K. Rowling", "William Shakespeare", "Jane Austen", "Mark Twain"}, 1));
        questions.add(new Question("In what year did the Titanic sink?",
                new String[]{"1912", "1905", "1920", "1900"}, 0));
        questions.add(new Question("What is the chemical symbol for Gold?",
                new String[]{"Gd", "Au", "Ag", "Go"}, 1));
        questions.add(new Question("What is the smallest prime number?",
                new String[]{"1", "2", "3", "0"}, 1));
        questions.add(new Question("What is the capital of Japan?",
                new String[]{"Osaka", "Tokyo", "Kyoto", "Nagoya"}, 1));

        // Shuffle questions for variety
        Collections.shuffle(questions);
    }

    /**
     * Initialize UI components
     */
    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Top panel - title and timer
        GlassPanel topPanel = new GlassPanel(0.7f, ColorUtils.DARK_NAVY, 15);
        topPanel.setLayout(new BorderLayout(10, 0));
        topPanel.setPreferredSize(new Dimension(600, 80));

        timerLabel = new JLabel();
        timerLabel.setFont(FontUtils.getTitleFont(24));
        timerLabel.setForeground(ColorUtils.NEON_CYAN);

        scoreLabel = new JLabel();
        scoreLabel.setFont(FontUtils.getHeadingFont(16));
        scoreLabel.setForeground(ColorUtils.WHITE_TEXT);

        topPanel.add(timerLabel, BorderLayout.WEST);
        topPanel.add(scoreLabel, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // Center panel - question and answers
        GlassPanel centerPanel = new GlassPanel(0.7f, ColorUtils.NAVY, 15);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        questionLabel = new JLabel();
        questionLabel.setFont(FontUtils.getHeadingFont(18));
        questionLabel.setForeground(ColorUtils.WHITE_TEXT);
        questionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        answerPanel = new JPanel();
        answerPanel.setOpaque(false);
        answerPanel.setLayout(new BoxLayout(answerPanel, BoxLayout.Y_AXIS));
        answerPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        answerGroup = new ButtonGroup();

        centerPanel.add(Box.createVerticalStrut(10));
        centerPanel.add(questionLabel);
        centerPanel.add(Box.createVerticalStrut(20));
        centerPanel.add(answerPanel);

        add(centerPanel, BorderLayout.CENTER);

        // Bottom panel - buttons
        GlassPanel bottomPanel = new GlassPanel(0.7f, ColorUtils.DARK_NAVY, 15);
        bottomPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));
        bottomPanel.setPreferredSize(new Dimension(600, 80));

        submitButton = new AnimatedButton("Submit Answer", ColorUtils.SUCCESS_GREEN, ColorUtils.NEON_CYAN);
        submitButton.setPreferredSize(new Dimension(150, 40));
        submitButton.addActionListener(e -> submitAnswer());

        skipButton = new AnimatedButton("Skip", ColorUtils.WARNING_ORANGE, ColorUtils.ACCENT_PINK);
        skipButton.setPreferredSize(new Dimension(120, 40));
        skipButton.addActionListener(e -> skipQuestion());

        bottomPanel.add(submitButton);
        bottomPanel.add(skipButton);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    /**
     * Display current question
     */
    private void displayQuestion() {
        if (currentQuestionIndex >= questions.size()) {
            endQuiz();
            return;
        }

        answered = false;
        Question q = questions.get(currentQuestionIndex);

        // Update question
        questionLabel.setText(String.format("Q%d: %s", currentQuestionIndex + 1, q.question));

        // Clear previous answers
        answerGroup.clearSelection();
        answerPanel.removeAll();

        // Add new answer options
        for (int i = 0; i < q.options.length; i++) {
            JRadioButton option = new JRadioButton(q.options[i]);
            option.setFont(FontUtils.getBodyFont(14));
            option.setForeground(ColorUtils.WHITE_TEXT);
            option.setOpaque(false);
            option.setFocusPainted(false);
            answerGroup.add(option);
            answerPanel.add(option);
        }

        answerPanel.revalidate();
        answerPanel.repaint();

        // Reset and start timer
        timeRemaining = timePerQuestion;
        updateDisplay();
        startQuestionTimer();
    }

    /**
     * Start question timer
     */
    private void startQuestionTimer() {
        if (questionTimer != null && questionTimer.isRunning()) {
            questionTimer.stop();
        }

        questionTimer = new javax.swing.Timer(1000, e -> {
            timeRemaining--;
            updateDisplay();

            if (timeRemaining <= 0) {
                ((javax.swing.Timer) e.getSource()).stop();
                wrongAnswers++;
                currentQuestionIndex++;
                displayQuestion();
            }
        });
        questionTimer.start();
    }

    /**
     * Update timer and score display
     */
    private void updateDisplay() {
        timerLabel.setText(String.format("⏱️ %d sec", Math.max(0, timeRemaining)));
        scoreLabel.setText(String.format("Correct: %d | Wrong: %d", correctAnswers, wrongAnswers));

        // Color timer based on remaining time
        if (timeRemaining <= 5) {
            timerLabel.setForeground(ColorUtils.ERROR_RED);
        } else if (timeRemaining <= 10) {
            timerLabel.setForeground(ColorUtils.WARNING_ORANGE);
        } else {
            timerLabel.setForeground(ColorUtils.SUCCESS_GREEN);
        }

        repaint();
    }

    /**
     * Submit answer
     */
    private void submitAnswer() {
        if (answered) return;

        answered = true;
        if (questionTimer != null) {
            questionTimer.stop();
        }

        // Find selected answer
        Question q = questions.get(currentQuestionIndex);
        int selectedIndex = -1;
        Component[] components = answerPanel.getComponents();
        for (int i = 0; i < components.length; i++) {
            if (components[i] instanceof JRadioButton) {
                JRadioButton rb = (JRadioButton) components[i];
                if (rb.isSelected()) {
                    selectedIndex = i;
                    break;
                }
            }
        }

        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this, "Please select an answer!", "Select Answer", JOptionPane.WARNING_MESSAGE);
            answered = false;
            return;
        }

        // Check answer
        if (selectedIndex == q.correctAnswer) {
            correctAnswers++;
            JOptionPane.showMessageDialog(this, "✓ Correct!", "Result", JOptionPane.INFORMATION_MESSAGE);
        } else {
            wrongAnswers++;
            JOptionPane.showMessageDialog(this, "✗ Wrong! Correct answer: " + q.options[q.correctAnswer], "Result", JOptionPane.INFORMATION_MESSAGE);
        }

        // Move to next question
        currentQuestionIndex++;
        TimeUnit.MILLISECONDS.delay(500); // Small delay before next question
        displayQuestion();
    }

    /**
     * Skip question
     */
    private void skipQuestion() {
        wrongAnswers++;
        currentQuestionIndex++;
        displayQuestion();
    }

    /**
     * End quiz and show final score
     */
    private void endQuiz() {
        if (questionTimer != null) {
            questionTimer.stop();
        }

        int totalQuestions = questions.size();
        int finalScore = correctAnswers;
        double percentage = (correctAnswers * 100.0) / totalQuestions;

        String message = String.format("Quiz Complete!\n\nCorrect: %d\nWrong: %d\nTotal: %d\nScore: %.1f%%",
                correctAnswers, wrongAnswers, totalQuestions, percentage);

        JOptionPane.showMessageDialog(this, message, "Quiz Results", JOptionPane.INFORMATION_MESSAGE);

        // Record result
        GameResult.ResultType resultType = percentage >= 70 ? GameResult.ResultType.WIN : GameResult.ResultType.LOSS;
        recordGameResult(resultType, finalScore);

        notifyGameEnd();
    }

    @Override
    public void startGame() {
        displayQuestion();
    }

    @Override
    public void endGame() {
        if (questionTimer != null) {
            questionTimer.stop();
        }
        isGameActive = false;
        notifyGameEnd();
    }

    @Override
    public void resetGame() {
        currentQuestionIndex = 0;
        correctAnswers = 0;
        wrongAnswers = 0;
        answered = false;
        initializeQuestions();
        displayQuestion();
    }

    /**
     * TimeUnit enum for delays (utility)
     */
    enum TimeUnit {
        MILLISECONDS;

        void delay(long duration) {
            try {
                Thread.sleep(duration);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
