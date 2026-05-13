package com.gamereverse.hub.models;

/**
 * User Model Class - Represents a logged-in user
 * Demonstrates encapsulation by storing user data with private fields
 * and providing controlled access through getters and setters.
 */
public class User {
    private String username;
    private String password;
    private long loginTime;
    private int sessionDuration; // in seconds

    /**
     * Constructor to initialize a user with username and password
     */
    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.loginTime = System.currentTimeMillis();
        this.sessionDuration = 0;
    }

    // Getters and Setters - Encapsulation
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public long getLoginTime() {
        return loginTime;
    }

    public void setLoginTime(long loginTime) {
        this.loginTime = loginTime;
    }

    public int getSessionDuration() {
        return sessionDuration;
    }

    public void setSessionDuration(int sessionDuration) {
        this.sessionDuration = sessionDuration;
    }

    /**
     * Calculate elapsed session time in seconds
     */
    public int getElapsedSessionTime() {
        return (int) ((System.currentTimeMillis() - loginTime) / 1000);
    }

    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", loginTime=" + loginTime +
                '}';
    }
}
