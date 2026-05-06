package com.yurii.pavlenko.app;

import com.yurii.pavlenko.game.models.Point;

/**
 * Main application class to demonstrate object movement through record creation.
 */
public class GameLauncherApp {

    public static void main(String[] args) {
        // Initialize the starting point at (3, 7)
        Point start = new Point(3, 7);

        // Move the object: records cannot be changed, so we create a new one.
        // We take the current horizontal coordinate and add 2 units.
        Point moved = new Point(start.horizontal() + 2, start.vertical());

        // Display both points to see the transition
        System.out.println(start);
        System.out.println(moved);
    }
}