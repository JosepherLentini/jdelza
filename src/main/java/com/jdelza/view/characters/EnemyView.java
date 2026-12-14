package com.jdelza.view.characters;
import com.jdelza.model.entities.Coordinates;
import com.jdelza.utils.enums.Dimensions;
import com.jdelza.utils.enums.Directions;
import com.jdelza.view.overworld.Overworld;
import com.jdelza.view.screen.GameScreen;
import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

import java.util.*;

public abstract class EnemyView extends CharacterView{


    protected ImageView tileImageView;          //Enemy imageView
    boolean frame = false;                    //This is used to switch player movement image


    //Enemy direction
    protected Directions enemyDirection;

    //Movement animation
    private AnimationTimer movementAnimation;


    public EnemyView(String enemyViewID) {

        this.setId(enemyViewID);        //set id to enemyView node

        /*
        this.setStyle(
                "-fx-border-color: grey; " +
                        "-fx-border-style: solid; " +
                        "-fx-border-width: 3px; "
        );

         */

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


    //Set methods
    public void setEnemyDirection(Directions enemyDirection) {this.enemyDirection = enemyDirection;}


    public void enemyDeath(Pane world){
        movementAnimation.stop();
        Timer timer = new Timer();
        TimerTask collisionTask = new TimerTask() {

            int count = 1;
            String path  ="file:///C:/Users/Giuseppe Lentini/Downloads/DEATH_";


            @Override
            public void run() {

                Platform.runLater(()->{

                    tileImageView.setImage(new Image(path+count+".png"));
                    count++;

                    if (count>= 5) {
                        world.getChildren().remove(EnemyView.this);
                        timer.cancel();
                    }
                });

            }

        };


        timer.scheduleAtFixedRate(collisionTask, 0, 100);
    }



    @Override
    public String toString(){
        return "enemy: " + this.getId();
    }

    public abstract void changeSprite(Directions direction);




}
