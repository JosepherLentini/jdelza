package com.jdelza.utils.events;

import com.jdelza.model.entities.Position;
import com.jdelza.utils.enums.ItemType;
import com.jdelza.utils.enums.GameStatus;

/**
 * This class is used when an item is collected.
 * It is an event class used primarily to pass data via the observer-observable pattern
 * in order to display graphical effects on screen.
 */
public class PlayerTakeItem {

    private ItemType itemType;
    private GameStatus status = GameStatus.START;
    private boolean isShop;
    private Position position;
    private int itemQuantity;

    public PlayerTakeItem(ItemType itemType, GameStatus status, boolean isShop) {
        this.itemType = itemType;
        this.status = status;
        this.isShop = isShop;
    }

    public PlayerTakeItem(ItemType itemType, boolean isShop, Position position ) {
        this.itemType = itemType;
        this.isShop = isShop;
        this.position = position;
    }

    public PlayerTakeItem(ItemType itemType, int itemQuantity,  boolean isShop, Position position) {
        this.itemType = itemType;
        this.isShop = isShop;
        this.position = position;
        this.itemQuantity = itemQuantity;
    }

    public PlayerTakeItem(ItemType item, GameStatus status) {
        this.itemType = item;
        this.status = status;
    }

    //Get methods
    public ItemType getItem() {
        return itemType;
    }
    public GameStatus getStatus() {
        return status;
    }
    public boolean isShop() {
        return isShop;
    }
    public Position getPosition() {
        return position;
    }


}
