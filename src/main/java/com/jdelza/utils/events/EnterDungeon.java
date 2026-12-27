package com.jdelza.utils.events;

import com.jdelza.model.characters.Enemy;
import com.jdelza.model.entities.Coordinates;
import com.jdelza.model.entities.Position;
import com.jdelza.model.world.DungeonMap;
import com.jdelza.utils.enums.Directions;
import com.jdelza.utils.enums.EnvironmentType;
import com.jdelza.utils.enums.Level;

import java.util.List;


public class EnterDungeon extends EnterEnvironment {

    private Level dungeonLevel;
    private Position entryPosition;
    private int YLength;
    private int XLength;
    private Coordinates closedDoorZone;

    public EnterDungeon(DungeonMap dungeon, Directions playerDirection, List<Enemy> enemies) {
        super(dungeon, playerDirection, enemies);
        this.dungeonLevel = dungeon.getDungeonLevel();
        this.entryPosition = Position.clonePosition(dungeon.getEntryPosition());
        this.YLength = dungeon.getMap().length;
        this.XLength = dungeon.getMap()[0].length;

    }

    public EnterDungeon(DungeonMap dungeon, Directions playerDirection, List<Enemy> enemies, Coordinates closedDoorZone ) {
        super(dungeon, playerDirection, enemies);
        this.dungeonLevel = dungeon.getDungeonLevel();
        this.entryPosition = Position.clonePosition(dungeon.getEntryPosition());
        this.YLength = dungeon.getMap().length;
        this.XLength = dungeon.getMap()[0].length;
        this.closedDoorZone = closedDoorZone;
    }

    public Level getDungeonLevel() {
        return dungeonLevel;
    }
    public Position getEntryPosition() {
        return entryPosition;
    }

    public int getYLength() {return YLength;}
    public int getXLength() {return XLength;}

    public Coordinates getClosedDoorZone() {return closedDoorZone;}

    @Override
    public EnvironmentType getEnvironmentType() {
        return EnvironmentType.DUNGEON;
    }


}
