package com.jdelza.model.world;

import com.jdelza.model.entities.Coordinates;
import com.jdelza.model.entities.Entity;
import com.jdelza.model.items.Item;
import com.jdelza.utils.interfaces.Environment;

public class Tile{

    private Coordinates zoneTilePosition;

    private boolean walkable;
    private boolean portal;
    private Environment environment;
    //private ItemType itemType;
    private Item item;

    public Tile(Coordinates zoneTilePosition) {
        this.zoneTilePosition = zoneTilePosition;

        this.walkable = true;
        this.portal = false;

    }

    //Get methods
    public boolean isWalkable() {return walkable;}
    public boolean isPortal() {return portal;}
    public Environment getEnvironment() {return environment;}
    //public ItemType getItemType() {return itemType;}
    public Item getItem() {return item;}
    public Coordinates getZoneTilePosition() {return zoneTilePosition;}

    //Set methods
    public void setWalkable(boolean walkable) {this.walkable = walkable;}
    public void setPortal(boolean portal) {this.portal = portal;}
    public void setEnvironment(Environment environment) {this.environment = environment;setPortal(true);}
    //public void setItemType(ItemType itemType) {this.itemType = itemType;}
    public void setItem(Item item) {this.item = item;}



}
