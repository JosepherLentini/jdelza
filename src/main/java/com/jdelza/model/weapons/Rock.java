package com.jdelza.model.weapons;


import com.jdelza.model.entities.Position;
import com.jdelza.model.world.Zone;
import com.jdelza.utils.enums.Directions;
import com.jdelza.utils.enums.WeaponType;

/**
 * This class represents the rock weapon
 */
public class Rock extends Weapon{


    /**
     * Constructor
     * @param position        coordinates of weapon
     * @param weaponDirection
     */
    public Rock(Position position, Directions weaponDirection) {
        super(position, WeaponType.ROCK, weaponDirection);

    }


    @Override
    public boolean isWeaponEndsAction(Zone zone) {
        return this.isWeaponAtBorder(zone);
    }

    @Override
    public void moveWeapon(Zone zone){

        int newX = getPosition().getCellCoordinates().getX() + super.getWeaponDirection().getX();
        int newY = getPosition().getCellCoordinates().getY() + super.getWeaponDirection().getY();
        getPosition().getCellCoordinates().setCoordinates(newX,newY);

    }



}
