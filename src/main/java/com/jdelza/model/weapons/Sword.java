package com.jdelza.model.weapons;

import com.jdelza.model.entities.Position;
import com.jdelza.model.world.Zone;
import com.jdelza.utils.enums.Directions;
import com.jdelza.utils.enums.WeaponType;

public class Sword extends Weapon{

    /**
     * Constructor
     *
     * @param position        coordinates of weapon

     */
    public Sword(Position position) {
        super(position, WeaponType.SWORD, Directions.DOWN);
    }

    @Override
    public boolean isWeaponEndsAction(Zone zone) {
        return false;
    }

    @Override
    public void moveWeapon(Zone zone) {

    }
}
