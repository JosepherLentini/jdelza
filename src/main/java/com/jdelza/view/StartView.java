package com.jdelza.view;

import com.jdelza.view.screen.StartScreen;
import java.util.Observable;

/**
 * This class manages and contains the events for the start screen
 */
public class StartView extends Observable {

    private final StartScreen startScreen;

    public StartView() {
        this.startScreen = new StartScreen();
    }


    //Get methods
    public StartScreen getStartScreen() {return startScreen;}


}
