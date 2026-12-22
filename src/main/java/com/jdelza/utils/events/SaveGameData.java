package com.jdelza.utils.events;

import com.jdelza.model.characters.Player;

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
