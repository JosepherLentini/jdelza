package com.jdelza.utils.events;

import com.jdelza.model.characters.Enemy;
import com.jdelza.model.characters.Player;
import com.jdelza.model.world.GameMap;

import java.util.ArrayList;
import java.util.List;

public class InitializeGame {


    private List<Enemy> startMapEnemies = new ArrayList<>();


    public InitializeGame(GameMap currentMap, Player player) {
        this.startMapEnemies = currentMap.getZone(player.getPosition().getZoneCoordinates()).getEnemies();
    }


    public List<Enemy> getStartMapEnemies() {
        return startMapEnemies;
    }
}
