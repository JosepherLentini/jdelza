package com.jdelza.model.game_data;

import com.jdelza.model.characters.Player;
import com.jdelza.model.entities.Coordinates;
import com.jdelza.model.entities.Position;
import com.jdelza.model.world.WorldMap;
import com.jdelza.utils.enums.PlayerID;

import java.io.IOException;

/**
 * This class manages and contains the data for all users
 */
public class GameDataStorage {

    private PlayerID selectedPlayer = PlayerID.PLAYER_1;
    private int playerSelectedIndex = 1;

    private PlayerData player1;
    private PlayerData player2;
    private PlayerData player3;



    public GameDataStorage() throws IOException {

        player1 = new PlayerData();
        player2 = new PlayerData();
        player3 = new PlayerData();

    }


    //Get methods
    public PlayerData getSelectedPlayerData(){return getPlayerData(selectedPlayer);}
    public PlayerID getSelectedPlayer() {return selectedPlayer;}

    /**
     * This method returns the data for the user specified in the input via an index
     * @param playerIndex player index
     * @return data of indicated player
     */
    public PlayerData getPlayerData(int playerIndex){
        return switch (playerIndex) {
            case 1 -> player1;
            case 2 -> player2;
            case 3 -> player3;
            default -> null;
        };

    }

    /**
     * This method returns the data for the user specified in the input via an id
     * @param id player id
     * @return data of indicated player
     */
    public PlayerData getPlayerData(PlayerID id){
        return switch (id) {
            case PLAYER_1 -> this.player1;
            case PLAYER_2 -> this.player2;
            case PLAYER_3 -> this.player3;

        };

    }


    /**
     * This method sets the selected user based on an id
     * @param id player id
     */
    public void setSelectedPlayer(int id) {
        switch (id) {
            case 1 -> this.selectedPlayer = PlayerID.PLAYER_1;
            case 2 -> this.selectedPlayer = PlayerID.PLAYER_2;
            case 3 -> this.selectedPlayer = PlayerID.PLAYER_3;

        };

        this.playerSelectedIndex = id;
    }

    /**
     * This method updates and saves the current player’s data
     * @param player player
     * @param map worldMap
     */
    public void saveGame(Player player, WorldMap map){
        getSelectedPlayerData().setPlayerPosition(new Position(new Coordinates(7,7), new Coordinates(7,7)));
        getSelectedPlayerData().setWorldMap(map);
        getSelectedPlayerData().setPlayerScore(player.getScore());
        getSelectedPlayerData().setNumberOfRupies(player.getPlayerRupie().getQuantity());
        getSelectedPlayerData().setPlayerWeapon(player.getPlayerWeapon());
    }

    /**
     * This method resets the data for the selected user
     */
    public void retry() throws IOException {
        switch (selectedPlayer) {
            case PLAYER_1 -> this.player1 = new PlayerData();
            case PLAYER_2 -> this.player2 = new PlayerData();
            case PLAYER_3 -> this.player3 = new PlayerData();

        };
    }

}
