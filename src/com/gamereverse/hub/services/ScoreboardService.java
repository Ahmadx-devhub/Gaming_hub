package com.gamereverse.hub.services;

import com.gamereverse.hub.models.GameScore;
import com.gamereverse.hub.models.GameResult;
import java.util.*;

/**
 * ScoreboardService - Manages all game scores and statistics
 * Demonstrates encapsulation and business logic handling
 */
public class ScoreboardService {
    private static ScoreboardService instance;
    private Map<String, GameScore> gameScores; // gameName -> GameScore mapping
    private List<GameResult> resultHistory; // History of all game results

    /**
     * Game name constants
     */
    public static final String GAME_TIC_TAC_TOE = "Tic Tac Toe";
    public static final String GAME_QUIZ = "Quiz Game";
    public static final String GAME_NUMBER_GUESS = "Number Guessing";

    /**
     * Private constructor for Singleton pattern
     */
    private ScoreboardService() {
        this.gameScores = new HashMap<>();
        this.resultHistory = new ArrayList<>();

        // Initialize scores for all games
        gameScores.put(GAME_TIC_TAC_TOE, new GameScore(GAME_TIC_TAC_TOE));
        gameScores.put(GAME_QUIZ, new GameScore(GAME_QUIZ));
        gameScores.put(GAME_NUMBER_GUESS, new GameScore(GAME_NUMBER_GUESS));
    }

    /**
     * Get singleton instance
     */
    public static ScoreboardService getInstance() {
        if (instance == null) {
            instance = new ScoreboardService();
        }
        return instance;
    }

    /**
     * Record a game result
     */
    public void recordResult(GameResult result) {
        if (result == null) {
            return;
        }

        resultHistory.add(result);

        // Update the game score based on result type
        GameScore gameScore = gameScores.get(result.getGameName());
        if (gameScore != null) {
            switch (result.getResultType()) {
                case WIN:
                    gameScore.addWin();
                    break;
                case LOSS:
                    gameScore.addLoss();
                    break;
                case DRAW:
                    gameScore.addDraw();
                    break;
            }
            gameScore.setBestScore(result.getScore());
        }
    }

    /**
     * Get score for a specific game
     */
    public GameScore getGameScore(String gameName) {
        return gameScores.get(gameName);
    }

    /**
     * Get all game scores
     */
    public Collection<GameScore> getAllGameScores() {
        return gameScores.values();
    }

    /**
     * Get total wins across all games
     */
    public int getTotalWins() {
        return gameScores.values().stream()
                .mapToInt(GameScore::getWins)
                .sum();
    }

    /**
     * Get total losses across all games
     */
    public int getTotalLosses() {
        return gameScores.values().stream()
                .mapToInt(GameScore::getLosses)
                .sum();
    }

    /**
     * Get total draws across all games
     */
    public int getTotalDraws() {
        return gameScores.values().stream()
                .mapToInt(GameScore::getDraws)
                .sum();
    }

    /**
     * Get total games played
     */
    public int getTotalGamesPlayed() {
        return gameScores.values().stream()
                .mapToInt(GameScore::getTotalGamesPlayed)
                .sum();
    }

    /**
     * Get overall win percentage
     */
    public double getOverallWinPercentage() {
        int totalGames = getTotalGamesPlayed();
        if (totalGames == 0) return 0.0;
        return (double) getTotalWins() / totalGames * 100;
    }

    /**
     * Get result history
     */
    public List<GameResult> getResultHistory() {
        return new ArrayList<>(resultHistory);
    }

    /**
     * Get result history for a specific game
     */
    public List<GameResult> getResultHistoryForGame(String gameName) {
        List<GameResult> result = new ArrayList<>();
        for (GameResult gameResult : resultHistory) {
            if (gameResult.getGameName().equals(gameName)) {
                result.add(gameResult);
            }
        }
        return result;
    }

    /**
     * Get recent results (last N results)
     */
    public List<GameResult> getRecentResults(int count) {
        int size = resultHistory.size();
        int startIndex = Math.max(0, size - count);
        return new ArrayList<>(resultHistory.subList(startIndex, size));
    }

    /**
     * Reset all scores (careful with this!)
     */
    public void resetAllScores() {
        gameScores.values().forEach(GameScore::resetScores);
        resultHistory.clear();
    }

    /**
     * Get statistics summary as formatted string
     */
    public String getStatisticsSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append("═════════════════════════════════\n");
        sb.append("     OVERALL STATISTICS\n");
        sb.append("═════════════════════════════════\n");
        sb.append(String.format("Total Games Played: %d\n", getTotalGamesPlayed()));
        sb.append(String.format("Total Wins: %d\n", getTotalWins()));
        sb.append(String.format("Total Losses: %d\n", getTotalLosses()));
        sb.append(String.format("Total Draws: %d\n", getTotalDraws()));
        sb.append(String.format("Win Rate: %.1f%%\n", getOverallWinPercentage()));
        sb.append("═════════════════════════════════\n\n");

        for (GameScore score : gameScores.values()) {
            sb.append(String.format("[ %s ]\n", score.getGameName()));
            sb.append(String.format("  Wins: %d | Losses: %d | Draws: %d\n", score.getWins(), score.getLosses(), score.getDraws()));
            sb.append(String.format("  Best Score: %d | Win Rate: %.1f%%\n", score.getBestScore(), score.getWinPercentage()));
            sb.append("\n");
        }

        return sb.toString();
    }
}
