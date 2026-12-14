package com.jdelza.model.weapons;

import com.jdelza.model.entities.Coordinates;
import com.jdelza.model.entities.Position;
import com.jdelza.model.world.Zone;
import com.jdelza.utils.enums.Dimensions;
import com.jdelza.utils.enums.Directions;
import com.jdelza.utils.enums.WeaponType;

public class Boomerang extends Weapon{

    private boolean comingBack;
    private Position startingPosition;

    /**
     * Constructor
     * @param position        coordinates of weapon
     * @param weaponDirection
     */
    public Boomerang(Position position, Directions weaponDirection) {
        super(position, WeaponType.BOOMERANG, weaponDirection);
    }

    //Get methods
    public boolean isComingBack() {return comingBack;}
    public Position getStartingPosition() {return startingPosition;}



    //Set methods
    public void setComingBack(boolean comingBack) {this.comingBack = comingBack;}
    public void setStartingPosition(Position startingPosition) {this.startingPosition = startingPosition;}



    @Override
    public boolean isWeaponEndsAction(Zone zone) {
        return  getPosition().equals(getStartingPosition()) || !zone.isInsideBorders(getPosition().getCellCoordinates());
    }

    @Override
    public void moveWeapon(Zone zone) {

        if(this.isWeaponAtBorder(zone)){

            setWeaponDirection(Directions.getOpposite(getWeaponDirection()));
        }

        int newX = getPosition().getCellCoordinates().getX() + super.getWeaponDirection().getX();
        int newY = getPosition().getCellCoordinates().getY() + super.getWeaponDirection().getY();

        getPosition().getCellCoordinates().setCoordinates(newX,newY);

    }

    /*

    @Override
    public void moveWeapon(Zone zone) {

        int newX = getPosition().getCellCoordinates().getX() + super.getWeaponDirection().getX();
        int newY = getPosition().getCellCoordinates().getY() + super.getWeaponDirection().getY();

        boolean inBound = newX >= 0 && newX < Dimensions.ZONE_COLUMNS.get()
                && newY  >= 0 && newY < Dimensions.ZONE_ROWS.get();

        /*
        if(comingBack){

            if (inBound) {
                getPosition().setCellCoordinates(new Coordinates(newX,newY));
                setWeaponRange(getWeaponRange() - 1);
            } else {
                setWeaponRange(0);
            }

        }else{
            if (inBound) {
                getPosition().setCellCoordinates(new Coordinates(newX,newY));
            } else {
                setBoomerangToReturnStatus();
            }
        }

         */

        //System.out.println(getPosition().getCellCoordinates() + " | " + new Coordinates(newX, newY));

    /*
        boolean atBorder = (getPosition().getCellCoordinates().getX() == 0 && getWeaponDirection() == Directions.LEFT)
                || (getPosition().getCellCoordinates().getX() == zone.getZone()[0].length && getWeaponDirection() == Directions.RIGHT)
                || (getPosition().getCellCoordinates().getY() == 0 && getWeaponDirection() == Directions.UP)
                || (getPosition().getCellCoordinates().getY() == zone.getZone().length && getWeaponDirection() == Directions.DOWN);

        if(atBorder){
            setComingBack(true);
            //Change direction to opposite direction
            setWeaponDirection(Directions.getOpposite(getWeaponDirection()));
            newX = getPosition().getCellCoordinates().getX() + super.getWeaponDirection().getX();
            newY = getPosition().getCellCoordinates().getY() + super.getWeaponDirection().getY();

            //Set position to the next cell coordinates
            getPosition().getCellCoordinates().setCoordinates(newX,newY);
        }else{
            //Set position to the next cell coordinates
            getPosition().getCellCoordinates().setCoordinates(newX,newY);
        }



    }

      */






}
