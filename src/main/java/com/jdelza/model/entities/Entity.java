package com.jdelza.model.entities;

/**
 * This class defines everything that can appear on the screen
 */
public abstract class Entity {
    private Position position;


    public Entity(Position position) {
        this.position = position;
    }

    //Get methods
    //public Coordinates getCoordinates() {return coordinates;}

    //Set methods
   // public void setPosition(Coordinates position) {this.coordinates = position;}


    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }
}
