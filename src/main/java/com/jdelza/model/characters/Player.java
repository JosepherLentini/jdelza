package com.jdelza.model.characters;

import com.jdelza.model.entities.Entity;
import com.jdelza.model.entities.Position;
import com.jdelza.model.items.Item;
import com.jdelza.model.items.Key;
import com.jdelza.model.items.Rupie;
import com.jdelza.model.items.Sword;
import com.jdelza.model.world.*;

import com.jdelza.utils.enums.*;
import com.jdelza.model.entities.Coordinates;
import com.jdelza.utils.interfaces.*;
import com.jdelza.model.weapons.Weapon;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;


/**
 * This class define the player of the game
 */
public class Player extends Entity implements Damageable {


    //Instance
    static Player playerInstance;           //Player instance because class Player is a Singleton


    //Direction
    private Directions playerDirection;
    private boolean isMoving;

    //Health
    private double totalLives;              //Player maximum number of lives
    private double livesLeft;               //Player number of lives remaining

    //Score
    private int score;

    //Items
    //private int numberOfRupies;

    private Rupie playerRupie;
    private Key playerKey;

    //Injure
    private boolean hasPlayerInjuring;

    //weapon & attack
    private Weapon playerWeapon;


    //Actions
    private boolean attacking;     //Indicates whether the player can shoot his sword
    private boolean weaponThrowing;
    private boolean takingItem;


    /**
     * Constructor
     * @param playerPosition player zone position expressed by Coordinates
     */
    private Player(Position playerPosition) {
        super(playerPosition);

        //Direction initialization
        this.playerDirection = Directions.DOWN;
        this.isMoving = false;

        //Health initialization
        this.totalLives = 3;
        this.livesLeft = 3;

        //Score initialization
        this.score = 0;

        //Items initialization
        //this.numberOfRupies = 0;

        this.playerRupie = new Rupie(Position.clonePosition(getPosition()), 0);
        this.playerKey = new Key(Position.clonePosition(getPosition()));

        //weapon & attack
        this.weaponThrowing = false;


    }

    /**
     * Singleton constructor
     * @return instance of Player
     */
    public static Player getPlayerInstance(){
        if (playerInstance == null){

            playerInstance= new Player(
                        new Position(
                            new Coordinates(7,7),
                            //new Coordinates(7,3));
                            new Coordinates(7,7))
           );

        }
        return playerInstance;
    }

    //Get methods
    //public int getNumberOfRupies() {return numberOfRupies;}
    public Directions getPlayerDirection() {return playerDirection;}
    public boolean isHasPlayerInjuring() {return hasPlayerInjuring;}
    public boolean isAttacking() {return attacking;}
    public Weapon getPlayerWeapon() {return playerWeapon;}
    public boolean isWeaponThrowing() {return weaponThrowing;}
    public boolean isTakingItem() {return takingItem;}
    public double getTotalLives() {return totalLives;}
    public double getLivesLeft() {return livesLeft;}
    public int getScore() {return this.score;}
    public Rupie getPlayerRupie() {return playerRupie;}
    public Key getPlayerKey() {return playerKey;}

    //Set methods
    //public void setNumberOfRupies(int numberOfRupies) {this.numberOfRupies = numberOfRupies;}public void setPlayerDirection(Directions playerDirection) {this.playerDirection = playerDirection;}
    //public void setMoving(boolean moving) { isMoving = moving; }
    public void setHasPlayerInjuring(boolean hasPlayerInjuring) {this.hasPlayerInjuring = hasPlayerInjuring;}

    public void setPlayerDirection(Directions playerDirection) {
        this.playerDirection = playerDirection;
    }

    public void setAttacking(boolean attacking) {this.attacking = attacking;}
    public void setPlayerWeapon(Weapon playerWeapon) {this.playerWeapon = playerWeapon;}
    public void setWeaponThrowing(boolean weaponThrowing) {this.weaponThrowing = weaponThrowing;}
    public void setTakingItem(boolean takingItem) {this.takingItem = takingItem;}
    public void setLivesLeft(double livesLeft) {this.livesLeft = livesLeft;}
    public void setScore(int score) {this.score = score;}


    /**
     * This method allows you to change the current zone when the player is at the edge of it
     * and wants to move on to the next one, or when the player is near a door that leads to another zone.
     * @param direction current player direction
     * @param env the environment in which the player currently finds themselves
     */
    public void changeZone(Directions direction, Environment env){

        int dungeonAddPosition = env.getEnvironmentType() == EnvironmentType.DUNGEON ? 1 : 0;

        switch (direction){
            case UP: {
                getPosition().setCellCoordinates(new Coordinates(getPosition().getCellCoordinates().getX(), Dimensions.ZONE_ROWS.get()-1  - dungeonAddPosition ));
                getPosition().getZoneCoordinates().setY(getPosition().getZoneCoordinates().getY()-1);

            }; break;
            case DOWN:{

                getPosition().setCellCoordinates(
                        new Coordinates(getPosition().getCellCoordinates().getX(), dungeonAddPosition)
                );
                getPosition().getZoneCoordinates().setY(getPosition().getZoneCoordinates().getY()+1);

            }; break;
            case LEFT:{

                getPosition().setCellCoordinates(
                        new Coordinates(Dimensions.ZONE_COLUMNS.get()-1-dungeonAddPosition, getPosition().getCellCoordinates().getY())
                );

                getPosition().getZoneCoordinates().setX(getPosition().getZoneCoordinates().getX()-1);

            }; break;
            case RIGHT:{

                getPosition().setCellCoordinates(
                        new Coordinates(dungeonAddPosition, getPosition().getCellCoordinates().getY())
                );
                getPosition().getZoneCoordinates().setX(getPosition().getZoneCoordinates().getX()+1);

            }; break;
        }
    }




    /**
     * This method return true if enemy will collide with enemy on the next step; else it will return false.
     * @param zone      current player zone
     * @param direction player direction
     * @return boolean
     */
    public boolean hasPlayerCollidedWithEnemy(Zone zone, Directions direction){

        Coordinates nextCoordinates = new Coordinates(
                getPosition().getCellCoordinates().getX()+direction.getX(),
                getPosition().getCellCoordinates().getY()+direction.getY()
        );

        AtomicBoolean collision = new AtomicBoolean(false);


        zone.getEnemies().stream().map(Entity::getPosition).forEach(
                enemyPosition -> {
                    if (enemyPosition.getCellCoordinates().equals(nextCoordinates) && zone.getTile(enemyPosition.getCellCoordinates()).isWalkable()){
                        collision.set(true);
                    }
                }
        );

        return collision.get();

    }

    /**
     * This function returns the enemy that was killed after being hit by the player
     * @param map   current ame map
     * @return      killed enemy
     */
    public Enemy killedEnemy(GameMap map){

        AtomicReference<Enemy> killedEnemy = new AtomicReference<>();

        map.getZone(getPosition().getZoneCoordinates()).getEnemies().forEach(

                (e)-> {
                    if (getPlayerWeapon().getPosition().getCellCoordinates().equals(e.getPosition().getCellCoordinates())) {
                        e.takeDamage(getPlayerWeapon().getAttackPoints());
                        if (e.getLifePoints() <= 0){
                            killedEnemy.set(e);
                        }
                    }

                }

        );


        return killedEnemy.get();

    }

    /**
     * This method allow to end the attack and reset status and weapon infos
     */
    public void endAttack(){
        //set attacking to false
        setAttacking(false);
    }

    /**
     * When the weapon completes its throw,
     * the throw status is set to false and the coordinate is set to the same value as the player’s
     */
    public void resetAttack(){
        //set the weapon’s coordinates to be the same as the player’s
        playerWeapon.setPosition(getPosition());

        //Weapon throwing to false
        setWeaponThrowing(false);
    }

    /**
     * It provides the subsequent coordinates for the weapon being thrown.
     */
    public void swordThrowing(Coordinates newWeaponCoordinates){this.playerWeapon.setPosition(
            new Position(
                    playerWeapon.getPosition().getZoneCoordinates(),
                    newWeaponCoordinates
            )
    );}



    /**
     * Initialize the weapon’s coordinates and specify whether it will be thrown
     * @param direction                 player direction
     */
    public void attack(Directions direction){

        setAttacking(true);
        //the weapon’s direction is set to match that of the player
        getPlayerWeapon().setWeaponDirection(direction);

        //calculation of the weapon’s position based on the direction provided as input
        Coordinates nextWeaponCoordinates =   new Coordinates(
                getPosition().getCellCoordinates().getX()+direction.getX(),
                getPosition().getCellCoordinates().getY()+direction.getY()
        );

        //Set the weapon’s ZONE coordinates according to the newly calculated coordinates
        getPlayerWeapon().setPosition(new Position(
                getPosition().getZoneCoordinates(),
                nextWeaponCoordinates
        ));

    }


    /**
     * This method allows the player to collect items
     * @param item item to collect
     */
    public void takeItem(Item item) {
        if (item != null) {

            /*
            if (item instanceof Sword) {
                setTakingItem(true);
                playerWeapon = new com.jdelza.model.weapons.Sword(getPosition());
            } else if (item instanceof Rupie rupie) {

                //this.setNumberOfRupies(getNumberOfRupies() + rupie.getQuantity());



                this.playerRupie.incrementRupiesQuantity(rupie.getQuantity());
            }
            */

            switch(item.getItemType()){
                case SWORD -> {
                    setTakingItem(true);
                    playerWeapon = new com.jdelza.model.weapons.Sword(getPosition());
                }
                case RUPEE -> {
                    assert item instanceof Rupie;
                    Rupie rupie = (Rupie)item;
                    this.playerRupie.setQuantity(getPlayerRupie().getQuantity()+rupie.getQuantity());
                }
                case KEY -> {
                    this.getPlayerKey().setQuantity(getPlayerKey().getQuantity()+1);
                }
            }


        }
    }

    /**
     * This method adds the number of remaining lives to the number of lives provided as input.
     * @param numberOfLives lives to add
     */
    public void incrementsLeftLives(double numberOfLives){

        double livesSum = numberOfLives + getLivesLeft();

        if (livesSum > totalLives){
            setLivesLeft(getTotalLives());
        }else{
            setLivesLeft(livesSum);
        }
    }

    /**
     * This method moves the player to the next position indicated by the input direction
     * @param direction current player direction
     */
    public void movePlayer(Directions direction) {
        //set player direction
        setPlayerDirection(direction);

        //Calculate next player position
        Coordinates newPlayerPosition = new Coordinates(
                getPosition().getCellCoordinates().getX() + direction.getX(),
                getPosition().getCellCoordinates().getY() + direction.getY()
        );

        //Set next player position
        this.setPosition(
                new Position(
                        getPosition().getZoneCoordinates(),
                        newPlayerPosition
                )
        );

    }

    @Override
    public void takeDamage(DamageType damageType) {
        if (!isHasPlayerInjuring()){
            double newLives = this.getLivesLeft() - damageType.getDamage();
            setHasPlayerInjuring(true);

            if (newLives < 0) {
                this.setLivesLeft(0.0);
            } else {
                this.setLivesLeft(newLives);
            }
        }


    }

    public Storable getStored(ItemType itemType){
        switch (itemType){
            case KEY -> {
                return this.getPlayerKey();
            }
            case RUPEE -> {
                return this.getPlayerRupie();
            }
        }
        return null;
    }

    @Override
    public String toString(){
        return "P ";
    }



}
