package com.gamereverse.hub.models;

/**
 * GameResult Model Class - Represents the result of a single game session
 * Demonstrates abstraction by encapsulating game outcome data
 */
public class GameResult {
    public enum ResultType {
        WIN, LOSS, DRAW
    }

    private String gameName;
    private ResultType resultType;
    private int score;
    private long playDuration; // in milliseconds
    private long resultTime;

    /**
     * Constructor to initialize a game result
     */
    public GameResult(String gameName, ResultType resultType, int score, long playDuration) {
        this.gameName = gameName;
        this.resultType = resultType;
        this.score = score;
        this.playDuration = playDuration;
        this.resultTime = System.currentTimeMillis();
    }

    // Getters
    public String getGameName() {
        return gameName;
    }

    public ResultType getResultType() {
        return resultType;
    }

    public int getScore() {
        return score;
    }

    public long getPlayDuration() {
        return playDuration;
    }

    public long getResultTime() {
        return resultTime;
    }

    /**
     * Get play duration in seconds
     */
    public long getPlayDurationInSeconds() {
        return playDuration / 1000;
    }

    /**
     * Get result type as a readable string
     */
    public String getResultTypeString() {
        switch (resultType) {
            case WIN:
                return "🎉 WIN";
            case LOSS:
                return "❌ LOSS";
            case DRAW:
                return "🤝 DRAW";
            default:
                return "UNKNOWN";
        }
    }

    @Override
    public String toString() {
        return "GameResult{" +
                "gameName='" + gameName + '\'' +
                ", resultType=" + resultType +
                ", score=" + score +
                ", playDuration=" + playDuration + "ms" +
                '}';
    }
}
