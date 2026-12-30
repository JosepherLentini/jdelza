package com.jdelza.utils.events;

import com.jdelza.model.characters.Enemy;
import com.jdelza.model.entities.Coordinates;
import com.jdelza.model.world.Zone;
import com.jdelza.utils.enums.Directions;
import com.jdelza.utils.enums.GameStatus;

import java.util.List;

/**
 * This class is used when moving on to the next area indicated by the player’s direction.
 * It is an event class used primarily to pass data via the observer-observable pattern
 * in order to display graphical effects on screen.
 */
public class ChangeZone {
    private Directions direction;
    private GameStatus status;
    private Coordinates zonePosition;
    private List<Enemy> startMapEnemies;

    public ChangeZone(Coordinates zonePosition, Directions direction, Zone currentZone) {

        this.direction = direction;
        this.zonePosition = zonePosition;
        this.startMapEnemies = currentZone.getEnemies();
    }

    public ChangeZone(Coordinates zonePosition, Directions direction, GameStatus status) {

        this.direction = direction;
        this.status = status;
        this.zonePosition = zonePosition;

    }

    //Get methods
    public Directions getDirection() {return direction;}
    public GameStatus getStatus() {return status;}
    public Coordinates getZonePosition() {return zonePosition;}
    public List<Enemy> getStartMapEnemies() {return startMapEnemies;}
}
