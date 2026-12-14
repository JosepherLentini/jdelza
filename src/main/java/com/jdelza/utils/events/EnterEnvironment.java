package com.jdelza.utils.events;

import com.jdelza.model.characters.Enemy;
import com.jdelza.model.world.GameMap;
import com.jdelza.utils.enums.Directions;
import com.jdelza.utils.enums.EnvironmentType;

import java.util.List;

/**
 *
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
