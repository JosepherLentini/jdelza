package com.jdelza.model.enemies;
import com.jdelza.model.entities.Coordinates;
import com.jdelza.model.entities.Position;
import com.jdelza.model.weapons.Rock;
import com.jdelza.model.world.Zone;
import com.jdelza.utils.enums.*;


import java.util.Random;

/**
 * It's an armed enemy that uses a rock to attack.
 */
public class Octorock extends ArmedEnemy {

    /**
     * Octorock constructor that require position tro be built
     * @param position starting position
     */
    public Octorock(Position position) {

        super(position, EnemyType.OCTOROK, new Rock(Position.clonePosition(position), Directions.DOWN).setWeaponID());
        super.setWeaponType(WeaponType.ROCK);

    }


    /**
     * This method is used to choose a direction randomly and then set it to the status
     */
    public void chooseAndSetDirection(){
        Random random = new Random();
        int i = random.nextInt(4);
        //this.enemyDirection = Directions.values()[i];
        super.direction = Directions.values()[i];
    }

    @Override
    public void attack(){
        setAttacking(true);

        int newX = getPosition().getCellCoordinates().getX()+/*getEnemyDirection().getX()*/getDirection().getX();
        int newY = getPosition().getCellCoordinates().getY()+/*getEnemyDirection().getY()*/getDirection().getY();


        getWeapon().setPosition(new Position(
                getPosition().getZoneCoordinates(),
                new Coordinates(newX, newY)
        ));

        //Direct the weapon in the same direction as the enemy
        getWeapon().setWeaponDirection(/*getEnemyDirection()*/getDirection());
    }

    @Override
    public void endAttack() {
        //Set status to walk
        this.setEnemyAction(Action.WALK);
        //Choose number of steps
        this.chooseSetAmountOfSteps();
        //Choose direction
        choseAndSetDifferentDirection();
    }

    @Override
    public void resetAttack(){
        setAttacking(false);
        setEnemyAction(Action.WALK);
    }


    @Override
    public void moveEnemy(Zone zone) {

       Coordinates nextCellMovement = nextCellMovement();

        boolean nextCellWalkable = false;

        try{
             nextCellWalkable = zone.getTile(nextCellMovement).isWalkable();
        }catch (Exception e){

        }

        if(nextCellWalkable){
            getPosition().setCellCoordinates(nextCellMovement);
            setSteps(getSteps() - 1);
        }else{
            setSteps(0);
        }
    }

}
