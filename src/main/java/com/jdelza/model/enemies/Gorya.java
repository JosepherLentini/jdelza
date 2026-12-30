package com.jdelza.model.enemies;
import com.jdelza.model.entities.Coordinates;
import com.jdelza.model.entities.Position;
import com.jdelza.model.weapons.Boomerang;
import com.jdelza.model.world.Zone;
import com.jdelza.utils.enums.Action;
import com.jdelza.utils.enums.Directions;
import com.jdelza.utils.enums.EnemyType;


import java.util.Random;

/**
 * It's an armed enemy that uses its boomerang to attack. Watch out for the boomerang as it comes flying back!
 */
public class Gorya extends ArmedEnemy {


    /**
     * Gorya constructor that require position tro be built
     * @param position starting position
     */
    public Gorya(Position position) {
        super(position,  EnemyType.GORYA, new Boomerang(Position.clonePosition(position), Directions.DOWN).setWeaponID());
    }

    @Override
    public void resetAttack(){
        setAttacking(false);
        setEnemyAction(Action.WALK);
    }

    @Override
    public void endAttack(){
        if (!isAttacking){
            //Set status to walk
            setEnemyAction(Action.WALK);
            //Choose number of steps
            chooseSetAmountOfSteps();
            //Choose direction
            chooseAndSetDirection();
        }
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

    @Override
    public void chooseAndSetAnAction(){

        Random random = new Random();
        //Random int 0-9
        int i = random.nextInt(10);


        if(!isAttacking()){
            //if random int is odd or even
            this.enemyAction = i%2 == 0 ? Action.ATTACK : Action.WALK;
        }

        //Set the enemy action
        if (this.getEnemyAction() ==  Action.WALK) {
            chooseSetAmountOfSteps(); choseAndSetDifferentDirection();}
    }



    @Override
    public void attack(){

        setAttacking(true);

        setEnemyAction(Action.STATIONARY);

        getWeapon().getPosition().getCellCoordinates().setCoordinates(
                getPosition().getCellCoordinates().getX()+/*getEnemyDirection().getX()*/getDirection().getX(),
                getPosition().getCellCoordinates().getY()+ /*getEnemyDirection().getY()*/getDirection().getY()
        );


        getWeapon().setWeaponDirection(/*getEnemyDirection()*/getDirection());

        Boomerang boomerang = (Boomerang) getWeapon();
        boomerang.setStartingPosition(getPosition());



    }




}
