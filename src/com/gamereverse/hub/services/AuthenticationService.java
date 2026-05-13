package com.gamereverse.hub.services;

import com.gamereverse.hub.models.User;
import java.util.*;

/**
 * AuthenticationService - Handles user login and validation
 * Demonstrates encapsulation and single responsibility principle
 */
public class AuthenticationService {
    private static AuthenticationService instance;
    private User currentUser;
    private Map<String, String> registeredUsers; // username -> password mapping

    /**
     * Private constructor for Singleton pattern
     */
    private AuthenticationService() {
        this.registeredUsers = new HashMap<>();
        this.currentUser = null;
        // Pre-load some test users
        registeredUsers.put("admin", "admin123");
        registeredUsers.put("player", "player123");
        registeredUsers.put("gamer", "gamer123");
    }

    /**
     * Get singleton instance - Demonstrates Singleton design pattern
     */
    public static AuthenticationService getInstance() {
        if (instance == null) {
            instance = new AuthenticationService();
        }
        return instance;
    }

    /**
     * Authenticate user with username and password
     */
    public boolean authenticate(String username, String password, boolean robotCheckPassed) {
        // Validate all required fields
        if (username == null || username.trim().isEmpty()) {
            return false;
        }
        if (password == null || password.trim().isEmpty()) {
            return false;
        }
        if (!robotCheckPassed) {
            return false;
        }

        // Check if user exists and password matches
        if (registeredUsers.containsKey(username) && registeredUsers.get(username).equals(password)) {
            currentUser = new User(username, password);
            return true;
        }

        return false;
    }

    /**
     * Register a new user (for future extensibility)
     */
    public boolean registerUser(String username, String password) {
        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            return false;
        }

        if (registeredUsers.containsKey(username)) {
            return false; // User already exists
        }

        registeredUsers.put(username, password);
        return true;
    }

    /**
     * Get the currently logged-in user
     */
    public User getCurrentUser() {
        return currentUser;
    }

    /**
     * Check if a user is currently logged in
     */
    public boolean isLoggedIn() {
        return currentUser != null;
    }

    /**
     * Logout the current user
     */
    public void logout() {
        currentUser = null;
    }

    /**
     * Get all registered usernames (for display purposes)
     */
    public List<String> getAllRegisteredUsers() {
        return new ArrayList<>(registeredUsers.keySet());
    }

    /**
     * Validate username format
     */
    public boolean isValidUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            return false;
        }
        // Username should be 3-20 characters and alphanumeric
        return username.matches("^[a-zA-Z0-9_]{3,20}$");
    }

    /**
     * Validate password format
     */
    public boolean isValidPassword(String password) {
        if (password == null || password.length() < 3) {
            return false;
        }
        return true;
    }
}
