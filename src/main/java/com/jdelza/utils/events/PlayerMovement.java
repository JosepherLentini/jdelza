package com.jdelza.utils.events;


import com.jdelza.utils.enums.Directions;

/**
 * This class is used when the player moves.
 * It is an event class used primarily to pass data via the observer-observable pattern
 * in order to display graphical effects on screen.
 */
public class PlayerMovement {

    private Directions direction;
    private boolean injuring;

    public PlayerMovement(Directions direction, boolean injuring) {

        this.direction = direction;
        this.injuring = injuring;
    }


    //Get methods
    public Directions getDirection() {
        return direction;
    }
    public boolean isInjuring() {return injuring;}
}
