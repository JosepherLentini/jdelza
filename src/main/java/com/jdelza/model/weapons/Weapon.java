package com.jdelza.model.weapons;

import com.jdelza.model.characters.Player;
import com.jdelza.model.entities.Coordinates;
import com.jdelza.model.entities.Entity;
import com.jdelza.model.entities.Position;
import com.jdelza.model.world.Zone;
import com.jdelza.utils.enums.DamageType;
import com.jdelza.utils.enums.Directions;
import com.jdelza.utils.enums.WeaponType;
import com.jdelza.utils.interfaces.Damageable;
import com.jdelza.utils.interfaces.Damager;

/**
 * Weapon represent the type of weapon used by enemies or player
 */
public abstract class Weapon extends Entity implements Damager {

    protected DamageType attackPoints;
    protected WeaponType weapon;

    //Map position
    private Coordinates weaponMapPosition;

    //Type
    protected final WeaponType weaponType;

    //Weapon direction\
    private Directions weaponDirection;

    //ID
    private String weaponID;

    //Range
    protected int weaponRange;     //This is the maximum number of cells within which it operates in the area

    /**
     * Constructor
     * @param position      coordinates of weapon
     */
    public Weapon(Position position, WeaponType weaponType, Directions weaponDirection) {
        super(position);

        this.weaponDirection =  weaponDirection;
        this.weaponType = weaponType;

        this.attackPoints = weaponType.getDamageType();
        this.weaponRange = 10;
    }


    //ABSTRACT METHODS
    public abstract boolean isWeaponEndsAction(Zone zone);

    //Get methods
    public DamageType getAttackPoints() {return attackPoints;}
    //public Coordinates getWeaponMapPosition() {return weaponMapPosition;}
    public Directions getWeaponDirection() {return weaponDirection;}
    public int getWeaponRange() {return this.weaponRange;}
    public String getWeaponID() {return weaponID;}
    public WeaponType getWeaponType() {return weaponType;}

    //Set methods
    //public void setWeaponMapPosition(Coordinates weaponMapPosition) {this.weaponMapPosition = weaponMapPosition;}
    public void setWeaponDirection(Directions weaponDirection) {this.weaponDirection = weaponDirection;}

    public Weapon setWeaponID() {
        if (weaponID == null){
            this.weaponID = getPosition().getZoneCoordinates().getX()+""+getPosition().getZoneCoordinates().getY()+""+getPosition().getCellCoordinates().getX()+""+getPosition().getCellCoordinates().getY();
        }
        return this;
    }

    public static Weapon createFromType(WeaponType type, Position pos, Directions dir) {
        return switch (type) {
            case ROCK -> new Rock(pos, dir);
            case BOOMERANG -> new Boomerang(pos, dir);
            default -> throw new IllegalArgumentException("Tipo arma non supportato: " + type);
        };
    }

    /**
     * Returns a boolean value depending on whether the weapon is located at the edges of the map
     * @param zone current weapon zone
     * @return true if weapon is at the border of the zone
     */
    public boolean isWeaponAtBorder(Zone zone){
        return zone.isAtBorders(getPosition().getCellCoordinates());
    }

    /**
     * This method returns true if the weapon is at the same coordinates as the player
     * @param player current player
     * @return true if player and the weapon are at the same coordinates, else false.
     */
    public boolean isWeaponCollidedWithPlayer(Player player){
        return player.getPosition().equals(this.getPosition());
    }

    /**
     * Thies method allow to set or modify the weaponRange
     * @param weaponRange
     */
    public void setWeaponRange(int weaponRange) {
        this.weaponRange = weaponRange;
    }


    public abstract void moveWeapon(Zone zone);

    @Override
    public void toDamage(Damageable damageable) {
        //When a collision occurs between sword and game characters, points are deducted
        damageable.takeDamage(attackPoints);
    }


}
