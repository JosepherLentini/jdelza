package com.jdelza.utils.events;

import com.jdelza.model.characters.Enemy;
import com.jdelza.model.world.GameMap;
import com.jdelza.utils.enums.Directions;
import com.jdelza.utils.enums.EnvironmentType;

import java.util.List;

/**
 *This class is used when entering a new environment.
 * It is an event class used primarily to pass data via the observer-observable pattern
 * in order to display graphical effects on screen.
 */
public abstract class EnterEnvironment {

    private Directions playerDirection;
    private int environmentColumns;
    private int environmentRows;
    private List<Enemy> enemies;

    public EnterEnvironment(GameMap gameMap, Directions playerDirection, List<Enemy> enemies) {
        this.playerDirection = playerDirection;
        this.environmentColumns = gameMap.getMapColumns();
        this.environmentRows = gameMap.getMapRows();
        this.enemies = enemies;

    }

    public Directions getPlayerDirection() {
        return playerDirection;
    }
    public int getEnvironmentColumns() {
        return environmentColumns;
    }
    public int getEnvironmentRows() {
        return environmentRows;
    }
    public abstract EnvironmentType getEnvironmentType();
    public List<Enemy> getEnemies() {return enemies;}
}
