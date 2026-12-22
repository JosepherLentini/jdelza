package com.jdelza.utils.events;

import com.jdelza.model.characters.Enemy;
import com.jdelza.model.characters.Player;

import java.util.List;

public class ContinueTheGame {

    private Player player;
    private List<Enemy> enemies;

    public ContinueTheGame(Player player, List<Enemy> enemies) {
        this.player = player;
        this.enemies = enemies;
    }

    public List<Enemy> getEnemies() {return enemies;}
    public Player getPlayer() {return player;}
}
