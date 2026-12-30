package com.jdelza.utils.events;

import com.jdelza.model.weapons.Weapon;

import java.util.List;

/**
 * This class is used when you want to remove a weapon from the map.
 * It is an event class used primarily to pass data via the observer-observable pattern
 * in order to display graphical effects on screen.
 */
public class RemoveWeapons {

    private List<Weapon> deleteWeapons;
    private Weapon deleteWeapon;

    /**
     * Build this class using a list of weapons to delete
     * @param deleteWeapons weapons to delete
     */
    public RemoveWeapons(List<Weapon> deleteWeapons) {
        this.deleteWeapons = deleteWeapons;
    }

    /**
     * Build this class using the weapon to delete
     * @param deleteWeapon weapon to delete
     */
    public RemoveWeapons(Weapon deleteWeapon) {
        this.deleteWeapon = deleteWeapon;
    }

    //Get methods
    public Weapon getDeleteWeapon() {return deleteWeapon;}


}
