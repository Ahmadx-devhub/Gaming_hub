package com.gamereverse.hub.services;

/**
 * GameSessionService - Manages the current game session state
 * Demonstrates single responsibility principle
 */
public class GameSessionService {
    private static GameSessionService instance;
    private long sessionStartTime;
    private long currentGameStartTime;
    private String currentGameName;
    private boolean isGameActive;

    /**
     * Private constructor for Singleton pattern
     */
    private GameSessionService() {
        this.sessionStartTime = System.currentTimeMillis();
        this.currentGameStartTime = 0;
        this.currentGameName = null;
        this.isGameActive = false;
    }

    /**
     * Get singleton instance
     */
    public static GameSessionService getInstance() {
        if (instance == null) {
            instance = new GameSessionService();
        }
        return instance;
    }

    /**
     * Start a new game session
     */
    public void startGame(String gameName) {
        this.currentGameName = gameName;
        this.currentGameStartTime = System.currentTimeMillis();
        this.isGameActive = true;
    }

    /**
     * End the current game session
     */
    public void endGame() {
        this.isGameActive = false;
    }

    /**
     * Get the duration of the current game in milliseconds
     */
    public long getCurrentGameDuration() {
        if (!isGameActive) {
            return 0;
        }
        return System.currentTimeMillis() - currentGameStartTime;
    }

    /**
     * Get the total session duration in milliseconds
     */
    public long getSessionDuration() {
        return System.currentTimeMillis() - sessionStartTime;
    }

    /**
     * Get current game name
     */
    public String getCurrentGameName() {
        return currentGameName;
    }

    /**
     * Check if a game is currently active
     */
    public boolean isGameActive() {
        return isGameActive;
    }

    /**
     * Reset session (when user logs out)
     */
    public void resetSession() {
        this.sessionStartTime = System.currentTimeMillis();
        this.currentGameStartTime = 0;
        this.currentGameName = null;
        this.isGameActive = false;
    }

    /**
     * Get current game duration in seconds
     */
    public long getCurrentGameDurationInSeconds() {
        return getCurrentGameDuration() / 1000;
    }

    /**
     * Get total session duration in seconds
     */
    public long getSessionDurationInSeconds() {
        return getSessionDuration() / 1000;
    }
}
