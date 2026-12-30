package com.jdelza.model;

import com.jdelza.model.game_data.GameDataStorage;
import com.jdelza.utils.enums.Directions;
import com.jdelza.utils.enums.Events;
import com.jdelza.utils.enums.GameKey;
import com.jdelza.utils.events.SaveNewPlayerName;

import java.util.ArrayList;
import java.util.List;
import java.util.Observable;
import java.util.stream.Collectors;

/**
 * This class manages the events and status of the users section
 */
public class UserModel extends Observable {

    private int selectedUser = 1;
    private GameDataStorage gameDataStaorage;

    private int numberOfTypedKeys = 0;
    private List<String> currentName;

    public UserModel(GameDataStorage gameDataStorage) {

        this.gameDataStaorage = gameDataStorage;
        this.currentName = new ArrayList<>();


    }

    /**
     * This method updates the selected user according to the direction indicated by the keys
     * @param direction typed direction
     */
    public void selectUser(Directions direction){

        if (direction == Directions.UP && this.selectedUser > 1 ){
            this.selectedUser--;

        }
        else if (direction == Directions.DOWN && this.selectedUser < 3){
            this.selectedUser++;
        };

        //CHANGE STORAGE SELECTED USER
        gameDataStaorage.setSelectedPlayer(selectedUser);

        setChanged();
        notifyObservers(selectedUser);


    }


    /**
     * This method launches the game if the name has been saved; otherwise, it displays the name registration screen
     */
    public void registerOrPlay(){
        if (gameDataStaorage.getPlayerData(selectedUser).isPlayerRegistered()){

            setChanged();
            notifyObservers(Events.START_GAME);

        }else{
            //Register selected player
            setChanged();
            notifyObservers(Events.GO_TO_REGISTER_SCREEN);
        }

    }

    /**
     * This method sets the name entered by the user as the current player’s name
     */
    public void nameRegistration(){
        //set registered
        gameDataStaorage.getPlayerData(selectedUser).setPlayerRegistered(true);

        String name = String.join("", currentName);

        //set player name
        gameDataStaorage.getPlayerData(selectedUser).setPlayerName(name);

        //reset typed name
        this.currentName.removeAll(this.currentName);

        //reset number of typed keys
        this.numberOfTypedKeys = 0;


        setChanged();
        notifyObservers(new SaveNewPlayerName(name, selectedUser));


    }

    /**
     * This function is called when the user type his name
     * @param currentKey key typed
     */
    public void writeName(GameKey currentKey){
      if (numberOfTypedKeys <= 20){
            setChanged();
            notifyObservers(currentKey);
            numberOfTypedKeys++;
            currentName.add(currentKey.getValue());
        }


    }

    /**
     * When user types backspace key,last name char will be deleted
     */
    public void cancelKeys(){
        if(numberOfTypedKeys > 0){
            setChanged();
            notifyObservers(Events.DELETE_CHAR);

            numberOfTypedKeys--;
            currentName.removeLast();

        }


    }




}
