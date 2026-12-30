package com.jdelza.utils.events;

import com.jdelza.model.weapons.Weapon;

import java.util.List;

/**
 * This class is used when an attack occurs in the game.
 * It is an event class primarily designed to pass data via the observer-observable pattern
 * in order to display the graphical effects on screen.
 */
public class Attack {

    private List<Weapon> weapons;
    private Weapon weapon;

    public Attack(List<Weapon> weapons) {
        this.weapons = weapons;
    }

    public Attack(Weapon weapon) {
        this.weapon = weapon;

    }

    //Get methods
    public List<Weapon> getWeapons() {
        return weapons;
    }

    public Weapon getWeapon() {
        return weapon;
    }


}
