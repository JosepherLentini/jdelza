package com.jdelza.model.entities;

/**
 * This class defines everything that can appear on the screen
 */
public abstract class Entity {
    private Position position;

    /**
     * Entity constructor
     * @param position entity position
     */
    public Entity(Position position) {
        this.position = position;
    }

    //Get methods
    public Position getPosition() {
        return position;
    }


    //Set methods
    public void setPosition(Position position) {
        this.position = position;
    }
}
