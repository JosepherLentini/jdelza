package com.jdelza.model.items;

import com.jdelza.model.entities.Position;
import com.jdelza.utils.enums.ItemType;
import com.jdelza.utils.interfaces.Storable;

public class Key extends Item implements Storable {

    private int keyQuantity;

    public Key(Position zoneCellposition) {
        super(zoneCellposition, ItemType.KEY);
    }


    @Override
    public int getQuantity() {return keyQuantity;}


    @Override
    public void setQuantity(int keyQuantity) {this.keyQuantity = keyQuantity;}

    /**
     * Method that allow increments rupies
     * @param keysToAdd amount of rupies to add
     */
    public void incrementKeysQuantity(int keysToAdd){

        this.keyQuantity += keysToAdd;

    }
}
