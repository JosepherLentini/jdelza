package com.jdelza.utils.events;

import com.jdelza.model.characters.Enemy;
import com.jdelza.model.characters.Player;
import com.jdelza.model.entities.Position;
import com.jdelza.model.world.GameMap;

import java.util.ArrayList;
import java.util.List;

public class InitializeGame {

    private final List<Enemy> startMapEnemies;
    private final Player player;


    public InitializeGame(GameMap currentMap, Player player) {
        this.startMapEnemies = currentMap.getZone(player.getPosition().getZoneCoordinates()).getEnemies();
        this.player = player;
    }


    public List<Enemy> getStartMapEnemies() {
        return startMapEnemies;
    }
    public Player getPlayer() {return player;}
}
