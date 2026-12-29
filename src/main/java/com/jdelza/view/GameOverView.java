package com.jdelza.view;

import com.jdelza.utils.enums.Positions;
import com.jdelza.view.screen.GameOverScreen;
import java.util.Observable;
import java.util.Observer;

/**
 * This class handles the graphics for the game over screens
 */
public class GameOverView extends Observable implements Observer {

    private final GameOverScreen gameOverScreen;

    public GameOverView() {
        this.gameOverScreen = new GameOverScreen();
    }

    public GameOverScreen getGameOverScreen() {return gameOverScreen;}

    @Override
    public void update(Observable o, Object arg) {
        if (arg instanceof Positions pos){
            gameOverScreen.getGameOverSelect().moveSelector(pos);
        }
    }
}
