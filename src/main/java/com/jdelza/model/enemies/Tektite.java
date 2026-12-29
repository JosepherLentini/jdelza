package com.jdelza.model.enemies;

import com.jdelza.model.characters.Enemy;
import com.jdelza.model.characters.Player;
import com.jdelza.model.entities.Coordinates;
import com.jdelza.model.entities.Position;
import com.jdelza.model.world.Zone;
import com.jdelza.utils.enums.Action;
import com.jdelza.utils.enums.EnemyType;

import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

/**
 * Tektite is an enemy that moves quickly to attack without using a weapon
 */
public class Tektite extends Enemy {


    private Random random = new Random();

    private int wait;

    public Tektite(Position position) {
        super(position, EnemyType.TEKTITE);
        setSteps(1);
        setRandomAction();

        this.wait = random.nextInt(15);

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
            wait = random.nextInt(15);
        }

    }

    /**
     * Choose and set random action between WALK and STATIONARY
     */
    private void setRandomAction(){

        if(wait > 0){
            wait--;
        }else{
            setEnemyAction(Action.WALK);
        }

    }

    /**
     * Choose random coordinates
     * @return random coordinates
     */
    private Coordinates chooseNewCoordinates(){
        Random random = new Random();


        int bottomBoundX = Math.max(getPosition().getCellCoordinates().getX() - 5, 0);
        int bottomBoundY = Math.max(getPosition().getCellCoordinates().getY() - 5, 0);

        int upperBoundX = Math.min(getPosition().getCellCoordinates().getX() + 5, 15);
        int upperBoundY = Math.min(getPosition().getCellCoordinates().getY() + 5, 10);

        int nextX = random.nextInt(upperBoundX-bottomBoundX) +bottomBoundX;
        int nextY = random.nextInt(upperBoundY-bottomBoundY) + bottomBoundY ;

       return new Coordinates(nextX, nextY);


    }
}
