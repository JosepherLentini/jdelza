package com.jdelza.utils.events;
import com.jdelza.utils.enums.Directions;
import com.jdelza.utils.enums.GameStatus;

/**
 * This class is used when the player throws their weapon.
 * It is an event class used primarily to pass data via the observer-observable pattern
 * in order to display graphical effects on screen.
 */
public class SwordThrowing {

    private Directions direction;
    private GameStatus status;


    public SwordThrowing(Directions direction, GameStatus status) {

        this.direction = direction;
        this.status = status;



    }

    public Directions getDirection() {
        return direction;
    }
    public GameStatus getStatus() {return status;}

}
