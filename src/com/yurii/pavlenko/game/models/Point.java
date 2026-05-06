package com.yurii.pavlenko.game.models;

/**
 * A record representing a 2D coordinate point on a game map.
 * Records are immutable, making them ideal for state snapshots.
 */
public record Point(int horizontal, int vertical) {
}