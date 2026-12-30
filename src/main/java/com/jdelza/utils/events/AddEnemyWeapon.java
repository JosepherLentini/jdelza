package com.jdelza.utils.events;

import com.jdelza.model.weapons.Weapon;

/**
 * This is a class which is used when an enemy initialize his attack and
 * collocates his weapon in to the map.
 * It is an event class used primarily to pass data via the observer-observable pattern
 * in order to display graphical effects on screen.
 */
public class AddEnemyWeapon {

    private String enemyID;
    private Weapon enemyWeapon;

    /**
     * AddEnemyWeapon constructor that build this class using enemyWeapon and enemyID
     * @param enemyWeapon weapon
     * @param enemyID     enemy ID
     */
    public AddEnemyWeapon(Weapon enemyWeapon, String enemyID) {
        this.enemyID = enemyID;
        this.enemyWeapon = enemyWeapon;
    }


    //Get methods
    public Weapon getEnemyWeapon() {return enemyWeapon;}
    public String getEnemyID() {return enemyID;}
}
