package com.jdelza.model.items;

import com.jdelza.model.characters.Player;
import com.jdelza.model.entities.Position;
import com.jdelza.utils.enums.ItemType;
import com.jdelza.utils.interfaces.Storable;

public class Rupie extends Item implements Storable {

    protected int quantity;

    /**
     * Contructor
     * @param position
     */
    public Rupie(Position position, int quantity) {
        super(position,ItemType.RUPEE);
        this.quantity = quantity;
    }



    @Override
    public void setQuantity(int quantity) {this.quantity = quantity;}

    @Override
    public int getQuantity() {return quantity;}

    /**
     * Method that allow increments rupies
     * @param rupiesToAdd amount of rupies to add
     */
    public void incrementRupiesQuantity(int rupiesToAdd){

        this.quantity += rupiesToAdd;

    }






}
