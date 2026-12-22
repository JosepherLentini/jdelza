package com.jdelza.model.weapons;


import com.jdelza.model.entities.Position;
import com.jdelza.model.world.Zone;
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

}
