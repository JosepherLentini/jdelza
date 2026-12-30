package com.jdelza.model.characters;

import com.jdelza.model.entities.Entity;
import com.jdelza.model.entities.Position;
import com.jdelza.utils.enums.Directions;
import com.jdelza.utils.interfaces.Damageable;

/**
 * This class represents a character in a game
 */
public abstract class Character extends Entity implements Damageable {

    protected double lives;
    protected Directions direction;

    /**
     * Entity constructor
     * @param position entity position
     */
    public Character(Position position) {
        super(position);
    }

    public double getLives() {return lives;}
    public Directions getDirection() {return direction;}

    public void setLives(double lives) {this.lives = lives;}
    public void setDirection(Directions direction) {this.direction = direction;}
}
