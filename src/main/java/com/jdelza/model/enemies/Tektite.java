package com.jdelza.model.enemies;

import com.jdelza.model.characters.Enemy;
import com.jdelza.model.characters.Player;
import com.jdelza.model.entities.Coordinates;
import com.jdelza.model.entities.Position;
import com.jdelza.model.world.Zone;
import com.jdelza.utils.enums.Action;
import com.jdelza.utils.enums.Dimensions;
import com.jdelza.utils.enums.EnemyType;

import java.util.Random;

/**
 * Tektite is an enemy that moves quickly to attack without using a weapon
 */
public class Tektite extends Enemy {

    public Tektite(Position position) {
        super(position, EnemyType.TEKTITE);
        setSteps(1);
        setRandomAction();

    }

    /**
     * With Tektite, a collision occurs only when a Tektite hits the player's exact cell.
     * @param player current player
     * @return collision (true or false)
     */
    @Override
    public boolean hasEnemyCollidedWithPlayer(Player player) {
        return getPosition().equals(player.getPosition());
    }


    @Override
    public void moveEnemy(Zone zone) {
        if (getEnemyAction() == Action.STATIONARY){
            setRandomAction();
        }else{
            getPosition().setCellCoordinates(chooseNewCoordinates());
            setEnemyAction(Action.STATIONARY);
        }

    }

    /**
     * Choose and set random action between WALK and STATIONARY
     */
    private void setRandomAction(){
        Random random = new Random();

        int randomInt = random.nextInt(100);

        if(randomInt%2 == 0 || randomInt%5 == 0 || randomInt%7 == 0){
            setEnemyAction(Action.WALK);
        }else{

            setEnemyAction(Action.STATIONARY);

        }
    }

    /**
     * Choose random coordinates
     * @return random coordinates
     */
    private Coordinates chooseNewCoordinates(){
        Random random = new Random();

       int nextX = random.nextInt(Dimensions.MAP_COLUMNS.get()-1);
       int nextY = random.nextInt(Dimensions.MAP_ROWS.get()-1);

       return new Coordinates(nextX, nextY);


    }
}
