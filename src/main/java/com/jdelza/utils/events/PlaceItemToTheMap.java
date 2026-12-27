package com.jdelza.utils.events;

import com.jdelza.model.entities.Position;
import com.jdelza.utils.enums.ItemType;

/**
 * This is a class that is used as an event when an item needs to be placed on the map
 */
public class PlaceItemToTheMap {

    private Position itemPosition;
    private ItemType itemType;

    /**
     * Constructor
     * @param itemPosition item placement position
     * @param itemType item type
     */
    public PlaceItemToTheMap(Position itemPosition, ItemType itemType) {
        this.itemPosition = itemPosition;
        this.itemType = itemType;
    }

    public Position getItemPosition() {return itemPosition;}
    public ItemType getItemType() {return itemType;}
}
