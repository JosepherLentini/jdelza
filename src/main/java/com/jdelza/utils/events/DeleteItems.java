package com.jdelza.utils.events;

import com.jdelza.model.entities.Position;

/**
 * This class is used when you want to remove an item from the map.
 * It is an event class used primarily to pass data via the observer-observable pattern
 * in order to display graphical effects on screen.
 */
public class DeleteItems {

    private Position itemPosition;

    public DeleteItems(Position itemPosition) {
        this.itemPosition = itemPosition;
    }


    public Position getItemPosition() {
        return itemPosition;
    }
}
