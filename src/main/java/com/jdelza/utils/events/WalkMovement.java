package com.jdelza.utils.events;

import com.jdelza.utils.enums.Directions;

/**
 * This class is used when you want to simulate movement.
 * It is an event class used primarily to pass data via the observer-observable pattern
 * in order to display graphical effects on screen.
 */
public class WalkMovement {
    private Directions direction;

    public WalkMovement(Directions direction) {
        this.direction = direction;
    }

    public Directions getDirection() {
        return direction;
    }
}
