package com.jdelza.model.world;

import com.jdelza.model.entities.Coordinates;
import com.jdelza.model.entities.Entity;
import com.jdelza.model.items.Item;
import com.jdelza.utils.interfaces.Environment;

import java.util.ArrayList;
import java.util.List;

/**
 * This class represents a map cell
 */
public class Tile{

    private Coordinates zoneTilePosition;

    private boolean walkable;
    private Environment environment;
    private Item item;

    private boolean closedDoor;

    private List<Item> cellItems;
    public Tile(Coordinates zoneTilePosition) {
        this.zoneTilePosition = zoneTilePosition;
        this.walkable = true;
        this.cellItems = new ArrayList<>();
        this. closedDoor = false;
    }

    //Get methods
    public boolean isWalkable() {return walkable;}
    public Environment getEnvironment() {return environment;}
    public Item getItem() {return item;}
    public List<Item> getCellItems() {return cellItems;}
    public boolean isClosedDoor() {return closedDoor;}

    //Set methods
    public void setWalkable(boolean walkable) {this.walkable = walkable;}
    public void setEnvironment(Environment environment) {this.environment = environment;}
    public void setItem(Item item) {this.item = item;}
    public void setClosedDoor(boolean closedDoor) {this.closedDoor = closedDoor;}
}
