package com.gamereverse.hub.models;

/**
 * GameScore Model Class - Stores statistics for a specific game
 * Demonstrates encapsulation and data validation
 */
public class GameScore {
    private String gameName;
    private int wins;
    private int losses;
    private int draws;
    private int bestScore;
    private int totalGamesPlayed;
    private long lastPlayedTime;

    /**
     * Constructor to initialize game score for a specific game
     */
    public GameScore(String gameName) {
        this.gameName = gameName;
        this.wins = 0;
        this.losses = 0;
        this.draws = 0;
        this.bestScore = 0;
        this.totalGamesPlayed = 0;
        this.lastPlayedTime = System.currentTimeMillis();
    }

    // Getters and Setters
    public String getGameName() {
        return gameName;
    }

    public int getWins() {
        return wins;
    }

    public void addWin() {
        this.wins++;
        this.totalGamesPlayed++;
        this.lastPlayedTime = System.currentTimeMillis();
    }

    public int getLosses() {
        return losses;
    }

    public void addLoss() {
        this.losses++;
        this.totalGamesPlayed++;
        this.lastPlayedTime = System.currentTimeMillis();
    }

    public int getDraws() {
        return draws;
    }

    public void addDraw() {
        this.draws++;
        this.totalGamesPlayed++;
        this.lastPlayedTime = System.currentTimeMillis();
    }

    public int getBestScore() {
        return bestScore;
    }

    public void setBestScore(int bestScore) {
        if (bestScore > this.bestScore) {
            this.bestScore = bestScore;
        }
    }

    public int getTotalGamesPlayed() {
        return totalGamesPlayed;
    }

    public long getLastPlayedTime() {
        return lastPlayedTime;
    }

    /**
     * Calculate win percentage
     */
    public double getWinPercentage() {
        if (totalGamesPlayed == 0) return 0.0;
        return (double) wins / totalGamesPlayed * 100;
    }

    /**
     * Reset all scores for the game
     */
    public void resetScores() {
        this.wins = 0;
        this.losses = 0;
        this.draws = 0;
        this.bestScore = 0;
        this.totalGamesPlayed = 0;
    }

    @Override
    public String toString() {
        return "GameScore{" +
                "gameName='" + gameName + '\'' +
                ", wins=" + wins +
                ", losses=" + losses +
                ", draws=" + draws +
                ", bestScore=" + bestScore +
                ", totalGamesPlayed=" + totalGamesPlayed +
                '}';
    }
}
