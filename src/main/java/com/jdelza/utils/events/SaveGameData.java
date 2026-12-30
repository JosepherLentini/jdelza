package com.jdelza.utils.events;

import com.jdelza.model.characters.Player;

/**
 * This class is used when you want to save the game.
 * It is an event class used primarily to pass data via the observer-observable pattern
 * in order to display graphical effects on screen.
 */
public class SaveGameData {

    private Player player;
    private int playerIndex;

    public SaveGameData(Player player, int playerIndex) {
        this.player = player;
        this.playerIndex = playerIndex;
    }

    public Player getPlayer() {return player;}
    public int getPlayerIndex() {return playerIndex;}
}
