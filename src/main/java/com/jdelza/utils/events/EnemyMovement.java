package com.jdelza.utils.events;

import com.jdelza.model.characters.Enemy;

import java.util.List;

/**
 * This class is used when an enemy moves.
 * It is an event class used primarily to pass data via the observer-observable pattern
 * in order to display graphical effects on screen.
 */
public class EnemyMovement {


    private Enemy enemy;

    public EnemyMovement(Enemy enemy) {
        this.enemy = enemy;
    }

    public Enemy getEnemy() {
        return enemy;
    }

}
