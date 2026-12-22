package com.jdelza.model;

import com.jdelza.controller.GameController;
import com.jdelza.utils.enums.Events;
import com.jdelza.view.MainView;

import java.util.Observable;
import java.util.Observer;

public class StartModel extends Observable  {

    private boolean storyScreen = false;


    public StartModel(MainView mainView, GameController gameController) {
        addObserver(mainView);
        addObserver(gameController);

    }


    public void changeScreenAndScene(){
        if (!storyScreen){
            goToStoryScene();
        }else{
            goToUsersScene();
        }
    }

    private void goToUsersScene(){
        setChanged();

        //notifyObservers("USER");
        notifyObservers(Events.GO_TO_USER_SCREEN);

    }

    private void goToStoryScene(){
        setChanged();
        //notifyObservers("STORY");
        notifyObservers(Events.GO_TO_STORY_SCREEN);

    }


    public void setStoryScreen(boolean storyScreen) {
        this.storyScreen = storyScreen;
    }
}
