package com.jdelza.utils.events;

import com.jdelza.model.characters.Enemy;
import com.jdelza.model.entities.Position;
import com.jdelza.model.world.GameMap;
import com.jdelza.model.world.WorldMap;
import com.jdelza.utils.enums.Directions;
import com.jdelza.utils.enums.EnvironmentType;
import com.jdelza.utils.interfaces.Environment;

import java.util.List;

/**
 * This class is used when entering the overworld.
 * It is an event class used primarily to pass data via the observer-observable pattern
 * in order to display graphical effects on screen.
 */
public class EnterOverworld extends EnterEnvironment {

    private EnvironmentType environmentType;
    private Position playerEntryPosition;


    public EnterOverworld(WorldMap overworld, Directions playerDirection, List<Enemy> enemies) {
        super(overworld, playerDirection, enemies );
        this.playerEntryPosition = Position.clonePosition(overworld.getEntryPosition());

        this.environmentType = EnvironmentType.OVERWORLD;
    }


    @Override
    public EnvironmentType getEnvironmentType() {
        return this.environmentType;
    }
    public Position getPlayerEntryPosition() {
        return playerEntryPosition;
    }


}
