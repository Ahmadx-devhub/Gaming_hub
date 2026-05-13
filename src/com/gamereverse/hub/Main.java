package com.gamereverse.hub;

import com.gamereverse.hub.ui.MainWindow;
import com.gamereverse.hub.ui.SplashScreen;

import javax.swing.*;

/**
 * Main.java - Entry point for GameVerse Hub application
 * 
 * ===================================
 * GAMEVERSEVERSE HUB - MAIN APPLICATION
 * ===================================
 * 
 * A production-level Java Swing gaming hub desktop application featuring:
 * - Modern animated login system
 * - Dynamic gaming dashboard
 * - Three interactive mini-games (Tic Tac Toe, Quiz, Number Guessing)
 * - Real-time scoring system
 * - Glassmorphism UI components
 * - Particle effects and animations
 * - Professional gaming aesthetic
 * 
 * PROJECT STRUCTURE:
 * ├── models/          - Data models (User, GameScore, GameResult)
 * ├── services/        - Business logic (Auth, Scoreboard, Session)
 * ├── games/           - Game implementations (TicTacToe, Quiz, NumberGuessing)
 * ├── ui/              - UI components (Buttons, Panels, Effects)
 * └── utils/           - Utilities (Colors, Fonts, Animations)
 * 
 * USAGE:
 * 1. Run this main class
 * 2. Login with demo credentials:
 *    - Username: admin, player, or gamer
 *    - Password: [username]123
 * 3. Check "I am not a robot" checkbox
 * 4. Enjoy the games!
 * 
 * TECHNOLOGIES:
 * - Java 8+
 * - Swing (GUI Framework)
 * - Graphics2D (Custom Rendering)
 * - Java Timers (Animations)
 * - OOP Principles
 * 
 * @author GameVerse Hub Development Team
 * @version 1.0.0
 */
public class Main {

    public static void main(String[] args) {
        // Show splash screen in a separate thread
        SwingUtilities.invokeLater(() -> {
            SplashScreen splash = new SplashScreen();
            splash.setVisible(true);

            // Wait for splash animation to complete
            splash.waitForCompletion();
            splash.closeSplash();

            // Show main window
            SwingUtilities.invokeLater(() -> {
                MainWindow mainWindow = new MainWindow();
            });
        });
    }
}
