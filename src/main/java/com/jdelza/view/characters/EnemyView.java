package com.jdelza.view.characters;
import com.jdelza.utils.enums.Directions;
import javafx.animation.AnimationTimer;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import java.util.*;

/**
 * This class represents the graphics for a character or an enemy, along with all its animations.
 */
public abstract class EnemyView extends CharacterView{

   // protected ImageView tileImageView;          //Enemy imageView
    boolean frame = false;                    //This is used to switch player movement image

    //Enemy direction
    protected Directions enemyDirection;

    //Movement animation
    private final AnimationTimer movementAnimation;

    /**
     * EnemyView constructor
     * @param enemyViewID enemy id
     */
    public EnemyView(String enemyViewID) {

        this.setId(enemyViewID);        //set id to enemyView node


        //Initialize enemy RANDOM direction
        Random random = new Random();
        int directionIndex = random.nextInt(4);
        this.enemyDirection = Directions.values()[directionIndex];

        this.movementAnimation = new AnimationTimer() {

            long current = 0;
            final long period = 200_000_000;


            @Override
            public void handle(long l) {
                if (l - current > period){

                    changeSprite(enemyDirection);
                    current = l;

                }
            }

        };

        movementAnimation.start();
        this.toFront();
    }


    //Get methods
    public AnimationTimer getMovementAnimation() {return movementAnimation;}

    //Set methods
    public void setEnemyDirection(Directions enemyDirection) {this.enemyDirection = enemyDirection;}



    /**
     * This function is called when enemy dead and show death animation
     * @param world overworld screen
     */
    public void deathAnimation(Pane world){

        movementAnimation.stop();
        javafx.animation.AnimationTimer deadAnimation = new AnimationTimer() {

            int count = 1;
            long current = 0;
            final long period = 100_000_000;
            final String path = "com/jdelza/view/assets/death/DEATH_";

            @Override
            public void handle(long l) {

                if (l - current > period) {

                    if (count < 5){
                        tileImageView.setImage(new Image(path+count+".png"));

                        System.out.println(path+count+".png");
                        current = l;
                        count++;

                    }else{
                        world.getChildren().remove(EnemyView.this);
                        stop();
                    }
                }

            }
        };

        deadAnimation.start();
    }



    @Override
    public String toString(){
        return "enemy: " + this.getId();
    }




}
