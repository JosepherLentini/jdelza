package com.jdelza.controller;


import com.jdelza.model.StartModel;
import com.jdelza.utils.enums.Events;
import com.jdelza.view.StartView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import java.util.Observable;
import java.util.Observer;

/**
 * This class handles input commands for the start section
 */
public class StartController implements Observer {
    private StartView startView;
    private GameController gameController;

    private StartModel startModel;

    /**
     * StartController constructor
     * @param startView startView instance
     * @param gameController gameController instance
     * @param startModel startModel instance
     */
    public StartController(StartView startView, GameController gameController, StartModel startModel) {
        this.startView = startView;
        this.gameController = gameController;
        this.startModel = startModel;

        //Controller and view connection
        this.startView.getStartScreen().setOnKeyPressed(this::enterPressed);

    }

    /**
     * This method handles the event triggered by pressing the Enter key.
     *  It instructs the model to close the start screen and launch the next one.
     */
    public void enterPressed(KeyEvent e){
        if (e.getCode() == KeyCode.ENTER) {
            startModel.changeScreenAndScene();
        }
    }


    @Override
    public void update(Observable o, Object arg) {

        if (arg instanceof Events events){
            switch (events){
                case GO_TO_STORY_SCREEN -> startModel.setStoryScreen(true);
            }
        }
    }
}
