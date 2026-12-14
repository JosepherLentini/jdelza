package com.jdelza.model.enemies;

import com.jdelza.model.characters.Enemy;
import com.jdelza.model.entities.Position;
import com.jdelza.model.weapons.Weapon;
import com.jdelza.utils.enums.Action;
import com.jdelza.utils.enums.EnemyType;

import java.util.Random;


/**
 * This class represent a game enemy with weapon
 */
public abstract class ArmedEnemy extends Enemy {

    protected Weapon enemyWeapon;

    protected boolean isAttacking;

    /**
     * Armed enemy constructor
     * @param enemyPosition enemy position
     * @param enemyType     enemy type
     * @param enemyWeapon   enemy weapon
     */
    public ArmedEnemy(Position enemyPosition, EnemyType enemyType, Weapon enemyWeapon) {
        super(enemyPosition, enemyType);
        this.enemyWeapon = enemyWeapon;

        isAttacking = false;
    }


    /**
     * This method is used for manage enemy attack
     */
    public abstract void attack();

    /**
     * This method is used for manage the end of an attack
     */
    public abstract void endAttack();

    /**
     * This method is used for reset enemy settings after an attack
     */
    public abstract void resetAttack();


    //Get methods
    public boolean isAttacking(){return this.isAttacking;};
    public Weapon getWeapon(){return this.enemyWeapon;};


    //Set methods
    public void setAttacking(boolean attacking){this.isAttacking = attacking;}



    /**
     * Choose random action
     */
    public void chooseAndSetAnAction(){

        Random random = new Random();
        //Random int 0-99
        int i = random.nextInt(100);


        if(!isAttacking()){
            //if random int is odd or even
            this.enemyAction = i%2 == 0 ? Action.ATTACK : Action.WALK;
        }else{
            enemyAction = Action.WALK;
        }


        //Set the enemy action
        if (this.getEnemyAction() ==  Action.WALK) {
            chooseSetAmountOfSteps(); choseAndSetDifferentDirection();}
    }


}
