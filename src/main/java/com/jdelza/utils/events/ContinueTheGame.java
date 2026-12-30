package com.jdelza.utils.events;

import com.jdelza.model.characters.Enemy;
import com.jdelza.model.characters.Player;

import java.util.List;

/**
 * This class is used when you want to continue playing.
 * It is an event class used primarily to pass data via the observer-observable pattern
 * in order to display graphical effects on screen.
 */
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
