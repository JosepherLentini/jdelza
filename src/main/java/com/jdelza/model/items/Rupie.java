package com.jdelza.model.items;

import com.jdelza.model.entities.Position;
import com.jdelza.utils.enums.ItemType;
import com.jdelza.utils.interfaces.Storable;

/**
 * This class represents a rupee
 */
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


}
