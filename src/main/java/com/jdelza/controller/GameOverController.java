package com.jdelza.controller;

import com.jdelza.model.GameOverModel;
import com.jdelza.utils.enums.Directions;
import com.jdelza.view.GameOverView;
import javafx.scene.input.KeyEvent;

/**
 * This class handles the commands entered on the game over screen
 */
public class GameOverController {

    private final GameOverModel gameOverModel;

    /**
     * GameOverController constructor
     * @param gameOverModel gameOverModel instance
     * @param gameOverView gameOverView instance
     */
    public GameOverController(GameOverModel gameOverModel, GameOverView gameOverView) {

        this.gameOverModel = gameOverModel;
        gameOverView.getGameOverScreen().setOnKeyPressed(this::keyPressed);
    }

    /**
     * This method handles the commands entered during the “game over” state.
     * @param event key event
     */
    private void keyPressed(KeyEvent event){

        switch (event.getCode()) {
            case UP    -> gameOverModel.moveSelector(Directions.UP);
            case DOWN  -> gameOverModel.moveSelector(Directions.DOWN);
            case ENTER -> gameOverModel.chooseOption();
        }
    }


}
