package com.jdelza.model;

import com.jdelza.utils.enums.Directions;
import com.jdelza.utils.enums.Events;
import com.jdelza.utils.enums.GameOverOptions;
import com.jdelza.utils.enums.Positions;
import java.util.Observable;

/**
 * This class handles all the events that occur during the ‘game over’ sequence
 */
public class GameOverModel extends Observable {

    private int selectorPositionIndex = 0;
    private Positions selectorPosition;

    public GameOverModel() {

    }

    /**
     * This function set the selector position and selector index
     * @param direction selector position
     */
    public void moveSelector(Directions direction){
        if (direction == Directions.UP && selectorPositionIndex > 0){
            selectorPositionIndex--;
        }

        if (direction == Directions.DOWN && selectorPositionIndex < 2){
            selectorPositionIndex++;
        }

        switch (selectorPositionIndex){
            case 0 -> selectorPosition = Positions.TOP;
            case 1 -> selectorPosition = Positions.CENTER;
            case 2 -> selectorPosition = Positions.BOTTOM;
        }

        setChanged();
        notifyObservers(selectorPosition);

    }

    /**
     * This method allows you to select the options from the ‘Game Over’ menu based on the current index
     */
    public void chooseOption(){
        setChanged();
        switch (GameOverOptions.values()[selectorPositionIndex]){
            case SAVE -> notifyObservers(Events.SAVE_THE_GAME);
            case CONTINUE -> notifyObservers(Events.CONTINUE_THE_GAME);
            case RETRY -> notifyObservers(Events.RETRY);
        }


    }


}
