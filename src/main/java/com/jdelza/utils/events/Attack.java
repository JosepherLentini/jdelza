package com.jdelza.utils.events;

import com.jdelza.model.weapons.Weapon;

import java.util.List;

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
