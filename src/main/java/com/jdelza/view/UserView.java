package com.jdelza.view;

import com.jdelza.utils.enums.Events;
import com.jdelza.utils.enums.GameKey;
import com.jdelza.utils.events.SaveGameData;
import com.jdelza.utils.events.SaveNewPlayerName;
import com.jdelza.view.screen.UserScreen;

import java.util.Observable;
import java.util.Observer;

/**
 * This class handles all changes to the user screen
 */
public class UserView implements Observer {

    private final UserScreen userScreen;


    public UserView() {
        this.userScreen = new UserScreen();
    }

    //Get methods
    public UserScreen getUserScreen() {
        return userScreen;
    }



    @Override
    public void update(Observable o, Object arg) {

        if (arg instanceof Integer selected){
            AudioManager.getInstance().play("src/main/java/com/jdelza/view/assets/audio_sample/select.wav");
            this.getUserScreen().getUserSelect().getSelectionBar().selectUser(selected);
            this.getUserScreen().getUserSelect().setFocusTraversable(true);
            this.getUserScreen().getUserSelect().requestFocus();

        }

        if (arg instanceof GameKey key){
            AudioManager.getInstance().play("src/main/java/com/jdelza/view/assets/audio_sample/write.wav");
            this.userScreen.getUserRegistrationScreen().writeName(key);

        }

        if(arg instanceof Events events){
            switch (events){
                case GO_TO_REGISTER_SCREEN -> this.userScreen.goToUserRegistrationScreen();
                case DELETE_CHAR -> {
                    AudioManager.getInstance().play("src/main/java/com/jdelza/view/assets/audio_sample/write.wav");
                    this.userScreen.getUserRegistrationScreen().cancelLastChar();

                }
            }
        }

        if(arg instanceof SaveNewPlayerName save){userScreen.saveNewPlayerName(save.getPlayerName(), save.getSelectedUser());}

        if(arg instanceof SaveGameData data){userScreen.getUserSelect().getUsersLine().get(data.getPlayerIndex()).getScoreBox().writeScore(data.getPlayer().getScore());}

    }
}
