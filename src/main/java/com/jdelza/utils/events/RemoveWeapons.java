package com.jdelza.utils.events;

import com.jdelza.model.weapons.Weapon;

import java.util.List;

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
    public List<Weapon> getDeleteWeapons() {return deleteWeapons;}
    public Weapon getDeleteWeapon() {return deleteWeapon;}


}
