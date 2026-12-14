package com.jdelza.model.weapons;

import com.jdelza.model.entities.Coordinates;
import com.jdelza.model.entities.Position;
import com.jdelza.model.world.Zone;
import com.jdelza.utils.enums.Dimensions;
import com.jdelza.utils.enums.Directions;
import com.jdelza.utils.enums.WeaponType;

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

        /*
        int newX = getPosition().getCellCoordinates().getX() + super.getWeaponDirection().getX();
        int newY = getPosition().getCellCoordinates().getY() + super.getWeaponDirection().getY();

        boolean inBound = newX >= 0 && newX < Dimensions.ZONE_COLUMNS.get()
                && newY  >= 0 && newY < Dimensions.ZONE_ROWS.get();


        if (inBound) {
            getPosition().getCellCoordinates().setCoordinates(newX,newY);
            //getPosition().setCellCoordinates(new Coordinates(newX,newY));
            setWeaponRange(getWeaponRange() - 1);
        } else {
            setWeaponRange(0);
        }

         */

        int newX = getPosition().getCellCoordinates().getX() + super.getWeaponDirection().getX();
        int newY = getPosition().getCellCoordinates().getY() + super.getWeaponDirection().getY();
        getPosition().getCellCoordinates().setCoordinates(newX,newY);
        //getPosition().setCellCoordinates(new Coordinates(newX,newY));

    }



}
