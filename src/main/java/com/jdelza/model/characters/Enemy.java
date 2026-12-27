package com.jdelza.model.characters;
import com.jdelza.model.entities.Coordinates;
import com.jdelza.model.entities.Entity;
import com.jdelza.model.entities.Position;
import com.jdelza.model.world.Zone;
import com.jdelza.utils.enums.*;
import com.jdelza.utils.interfaces.Damageable;

import java.util.Arrays;
import java.util.Random;

/**
 * This class represent a game enemy
 */
public abstract class Enemy extends Entity implements Damageable {

    protected String enemyID;

    protected double lifePoints;
    protected DamageType damageType;

    //Weapon settings
    protected WeaponType weaponType;         //Identify the weapon used by enemy

    //Enemy type
    protected EnemyType enemyType;

    //Direction
    protected Directions enemyDirection;

    //Steps
    protected int steps;

    //Action settings
    protected Action enemyAction;

    //Rupies
    protected int amountOfRupies;

    //Key
    protected boolean hasKey;

    /**
     * Constructor
     * @param enemyPosition     enemy type Coordinates position
     * @param enemyType     the typo ef the enemy which contains specifics enemy properties
     */
    public Enemy(Position enemyPosition, EnemyType enemyType) {
        super(enemyPosition);
        this.lifePoints = enemyType.getLifePoints();
        this.damageType = enemyType.getCollisionDamage();
        this.enemyType = enemyType;
        this.hasKey = false;


        this.amountOfRupies = generateRupies(this.enemyType);

        //Initialize new random direction
        chooseAndSetDirection();

        //Initialize steps
        chooseSetAmountOfSteps();

        //Initialize Action
        setEnemyAction(Action.WALK);

    }

    //Get methods
    public double getLifePoints() {return lifePoints;}
    public DamageType getDamageType() {return damageType;}
    public EnemyType getEnemyType() {return enemyType;}
    public String getEnemyID() {return enemyID;}
    public Directions getEnemyDirection() {return enemyDirection;}
    public int getSteps() {return steps;}
    public Action getEnemyAction() {return enemyAction;}
    public int getAmountOfRupies() {return amountOfRupies;}
    public boolean hasKey (){return this.hasKey;}

    //Set methods
    public void setLifePoints(double lifePoints) {this.lifePoints = lifePoints;}
    public Enemy setEnemyID(String enemyID) {this.enemyID = enemyID;return this;}
    public Enemy setEnemyID() {this.enemyID = generateID();return this;}
    public void setSteps(int steps) {this.steps = steps;}
    public void setEnemyAction(Action enemyAction) {this.enemyAction = enemyAction;}
    public void setWeaponType(WeaponType weaponType) {this.weaponType = weaponType;}
    public void setHasKey(boolean hasKey) {this.hasKey = hasKey;}


//Abstract methods
    /**
     * This function is used to give the enemy a movement pattern
     * @param zone current enemy zone
     */
    public abstract void moveEnemy(Zone zone);


    /**
     * This method returns a Boolean value indicating whether the enemy and the player have collided
     * @param player current player
     * @return collision happened? true or false
     */
    public boolean hasEnemyCollidedWithPlayer(Player player) {

        Coordinates newCellCoordinates = new Coordinates(0,0);

        switch (enemyDirection){
            case UP    -> newCellCoordinates =  new Coordinates(this.getPosition().getCellCoordinates().getX(), this.getPosition().getCellCoordinates().getY()-1);
            case DOWN  -> newCellCoordinates =  new Coordinates(this.getPosition().getCellCoordinates().getX(), this.getPosition().getCellCoordinates().getY()+1);
            case LEFT  -> newCellCoordinates =  new Coordinates(this.getPosition().getCellCoordinates().getX()-1, this.getPosition().getCellCoordinates().getY());
            case RIGHT -> newCellCoordinates =  new Coordinates(this.getPosition().getCellCoordinates().getX()+1, this.getPosition().getCellCoordinates().getY());
        }

        return newCellCoordinates.equals(player.getPosition().getCellCoordinates());

    }



    /**
     * This method randomly selects the number of steps
     */
    protected void chooseSetAmountOfSteps(){
        Random random = new Random();
        //Random steps
        int i = random.nextInt(10)+2;

        //Set steps
        this.steps = i;
    }


    /**
     * Calculate the next cell coordinates using current enemy direction
     * @return next enemy coordinates
     */
    protected Coordinates nextCellMovement(){
        Coordinates newCellCoordinates = new Coordinates(0,0);

        switch (enemyDirection){
            case UP    -> newCellCoordinates =  new Coordinates(this.getPosition().getCellCoordinates().getX(), this.getPosition().getCellCoordinates().getY()-1);
            case DOWN  -> newCellCoordinates =  new Coordinates(this.getPosition().getCellCoordinates().getX(), this.getPosition().getCellCoordinates().getY()+1);
            case LEFT  -> newCellCoordinates =  new Coordinates(this.getPosition().getCellCoordinates().getX()-1, this.getPosition().getCellCoordinates().getY());
            case RIGHT -> newCellCoordinates =  new Coordinates(this.getPosition().getCellCoordinates().getX()+1, this.getPosition().getCellCoordinates().getY());
        }

        return newCellCoordinates;
    }



    /**
     * Choose random direction
     */
    protected void chooseAndSetDirection(){
        Random random = new Random();
        //a random number within a range from 0 up to the number of elements in the direction enumeration
        int i = random.nextInt(Directions.values().length);
        //set enemy direction
        this.enemyDirection = Directions.values()[i];
    }


    /**
     * This function is used by enemy to choose new DIFFERENT direction randomly
     */
    public void choseAndSetDifferentDirection(){

        Random random = new Random();
        //a random number within a range from 0 up to the number of elements in the direction enumeration

        Directions[] availableDirections = Arrays.stream(Directions.values())
                .filter(directions -> directions != getEnemyDirection())
                .toArray(Directions[]::new);

        int i = random.nextInt(availableDirections.length);
        //set enemy direction
        this.enemyDirection = availableDirections[i];

    }




    /**
     * This function returns true if the enemy and the player are in the same position
     * @param player player
     * @return has enemy collided?
     */
    public boolean collisionWithPlayerWeapon(Player player){
        //is enemy position equals to player position?
        return player.getPlayerWeapon() == null || getPosition().equals(player.getPlayerWeapon().getPosition());
    }

    /**
     * This function give the amount of rupies using the enemy type
     * @param enemyType
     * @return
     */

    private int generateRupies(EnemyType enemyType){
        switch (enemyType){
            case OCTOROK -> {return 1;}
            case TEKTITE -> {return 2;}
            case GORYA -> {return 3;}
            default -> {return 0;}
        }
    }



    @Override
    public void takeDamage(DamageType damage){
        setLifePoints(getLifePoints() - damage.getDamage());
    }

    @Override
    public String toString(){
        return "@" + this.enemyType.getName();
    }

    /**
     * This function creates the enemyID
     * @return enemy ID
     */
    public String generateID(){
        return getPosition().getZoneCoordinates().toString() + " | " + getPosition().getCellCoordinates();
    }


}
