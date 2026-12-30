package com.jdelza.model;

import com.jdelza.controller.GameController;
import com.jdelza.utils.enums.Events;
import com.jdelza.view.MainView;
import java.util.Observable;

/**
 * This class handles events during the start state
 */
public class StartModel extends Observable  {

    private boolean storyScreen = false;


    public StartModel(MainView mainView, GameController gameController) {
        addObserver(mainView);
        addObserver(gameController);

    }

    /**
     * This method allows you to change the screen according to the screen required
     */
    public void changeScreenAndScene(){
        if (!storyScreen){
            goToStoryScene();
        }else{
            goToUsersScene();
        }
    }

    /**
     * This method allows you to switch to user management mode
     */
    private void goToUsersScene(){
        setChanged();
        notifyObservers(Events.GO_TO_USER_SCREEN);

    }

    /**
     * This method allows you to switch to story mode
     */
    private void goToStoryScene(){
        setChanged();
        notifyObservers(Events.GO_TO_STORY_SCREEN);

    }

    //Set method
    public void setStoryScreen(boolean storyScreen) {
        this.storyScreen = storyScreen;
    }
}
