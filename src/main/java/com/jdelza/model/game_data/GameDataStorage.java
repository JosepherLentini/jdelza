package com.jdelza.model.game_data;

import com.jdelza.model.characters.Player;
import com.jdelza.model.entities.Coordinates;
import com.jdelza.model.entities.Position;
import com.jdelza.model.world.WorldMap;
import com.jdelza.utils.enums.PlayerID;

import java.io.IOException;

public class GameDataStorage {

    private PlayerID selectedPlayer = PlayerID.PLAYER_1;
    private int playerSelectedIndex = 1;

    private PlayerInitializationData PLAYER_1;
    private PlayerInitializationData PLAYER_2;
    private PlayerInitializationData PLAYER_3;



    public GameDataStorage() throws IOException {

        PLAYER_1 = new PlayerInitializationData();
        PLAYER_2 = new PlayerInitializationData();
        PLAYER_3 = new PlayerInitializationData();

    }


    public PlayerInitializationData getPlayerData(int playerIndex){
        return switch (playerIndex) {
            case 1 -> PLAYER_1;
            case 2 -> PLAYER_2;
            case 3 -> PLAYER_3;
            default -> null;
        };

    }

    public PlayerInitializationData getPlayerData(PlayerID id){
        return switch (id) {
            case PLAYER_1 -> this.PLAYER_1;
            case PLAYER_2 -> this.PLAYER_2;
            case PLAYER_3 -> this.PLAYER_3;

        };

    }

    //Get methods
    public PlayerInitializationData getSelectedPlayerData(){
        return getPlayerData(selectedPlayer);
    }
    public PlayerID getSelectedPlayer() {return selectedPlayer;}

    //Set methods
    public void setSelectedPlayer(PlayerID selectedPlayer) {
        this.selectedPlayer = selectedPlayer;
    }





    public void setSelectedPlayer(int id) {
        switch (id) {
            case 1 -> this.selectedPlayer = PlayerID.PLAYER_1;
            case 2 -> this.selectedPlayer = PlayerID.PLAYER_2;
            case 3 -> this.selectedPlayer = PlayerID.PLAYER_3;

        };

        this.playerSelectedIndex = id;
    }


    public void saveGame(Player player, WorldMap map){
        getSelectedPlayerData().setPlayerPosition(new Position(new Coordinates(7,7), new Coordinates(7,7)));
        getSelectedPlayerData().setWorldMap(map);
        getSelectedPlayerData().setPlayerScore(player.getScore());
        getSelectedPlayerData().setNumberOfRupies(player.getPlayerRupie().getQuantity());
        getSelectedPlayerData().setPlayerWeapon(player.getPlayerWeapon());
    }


    public void retry() throws IOException {
        switch (selectedPlayer) {
            case PLAYER_1 -> this.PLAYER_1 = new PlayerInitializationData();
            case PLAYER_2 -> this.PLAYER_2 = new PlayerInitializationData();
            case PLAYER_3 -> this.PLAYER_3 = new PlayerInitializationData();

        };
    }

}
