package com.jdelza.utils.events;

import com.jdelza.model.entities.Coordinates;
import com.jdelza.utils.enums.Action;
import com.jdelza.utils.enums.Directions;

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
