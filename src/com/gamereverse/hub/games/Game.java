package com.gamereverse.hub.games;

import com.gamereverse.hub.models.GameResult;
import com.gamereverse.hub.services.ScoreboardService;

import javax.swing.*;

public abstract class Game extends JPanel {
    protected String gameName;
    protected boolean isGameActive;
    protected long gameStartTime;
    protected Runnable onGameEndListener;
    protected ScoreboardService scoreboardService;

    public Game(String gameName) {
        this.gameName = gameName;
        this.isGameActive = true;
        this.gameStartTime = System.currentTimeMillis();
        this.scoreboardService = ScoreboardService.getInstance();
        setOpaque(false);
    }

    /**
     * Start the game - implemented by subclasses
     */
    public abstract void startGame();

    /**
     * End the game - implemented by subclasses
     */
    public abstract void endGame();

    /**
     * Reset the game - implemented by subclasses
     */
    public abstract void resetGame();

    /**
     * Get game name
     */
    public String getGameName() {
        return gameName;
    }

    /**
     * Set game end listener
     */
    public void setOnGameEndListener(Runnable listener) {
        this.onGameEndListener = listener;
    }

    /**
     * Get game duration in milliseconds
     */
    protected long getGameDuration() {
        return System.currentTimeMillis() - gameStartTime;
    }

    /**
     * Record game result (called when game ends)
     */
    protected void recordGameResult(GameResult.ResultType resultType, int score) {
        long duration = getGameDuration();
        GameResult result = new GameResult(gameName, resultType, score, duration);
        scoreboardService.recordResult(result);
    }

    /**
     * Notify game end
     */
    protected void notifyGameEnd() {
        isGameActive = false;
        if (onGameEndListener != null) {
            onGameEndListener.run();
        }
    }

    /**
     * Check if game is active
     */
    public boolean isGameActive() {
        return isGameActive;
    }
}
