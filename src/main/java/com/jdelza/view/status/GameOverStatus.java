package com.jdelza.view.status;

import com.jdelza.utils.enums.Dimensions;
import javafx.animation.FadeTransition;
import javafx.animation.FillTransition;
import javafx.animation.ParallelTransition;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

import java.awt.*;

/**
 * This class represents a rectangle where the ‘game over’ animation is played
 */
public class GameOverStatus extends StackPane{

    private HBox gameOverWord;
    private javafx.scene.shape.Rectangle backGround;

    public GameOverStatus() {

        this.gameOverWord = new HBox();
        writeGameOverWord();


        //Current class dimensions
        this.setPrefSize(Dimensions.MAP_WIDTH.get(), Dimensions.MAP_HEIGHT.get());
        this.setMinSize(Dimensions.MAP_WIDTH.get(), Dimensions.MAP_HEIGHT.get());
        this.setMaxSize(Dimensions.MAP_WIDTH.get(), Dimensions.MAP_HEIGHT.get());

        //GameOverWord
        gameOverWord.setPrefSize(Dimensions.MAP_WIDTH.get(), Dimensions.MAP_HEIGHT.get());
        gameOverWord.setMinSize(Dimensions.MAP_WIDTH.get(), Dimensions.MAP_HEIGHT.get());
        gameOverWord.setMaxSize(Dimensions.MAP_WIDTH.get(), Dimensions.MAP_HEIGHT.get());

        gameOverWord.setAlignment(Pos.CENTER);

        this.backGround = new Rectangle(Dimensions.MAP_WIDTH.get(), Dimensions.MAP_HEIGHT.get());

        this.setAlignment(Pos.CENTER);

        this.setOpacity(0.5);



    }

    /**
     * This function writes the word "score" in to the status bar
     */
    private void writeGameOverWord(){
        String game = "game over";

        for (char c : game.toCharArray()){

            ImageView currCharImage = new ImageView();

            currCharImage.setFitHeight(24);
            currCharImage.setFitWidth(24);

            if(!(c == ' ')){
                String path = "com/jdelza/view/assets/user_section/alphabet_font/CHAR_"
                        + Character.toString(c).toUpperCase()
                        +".png";

                currCharImage.setImage(new Image(path));
            }



            this.gameOverWord.getChildren().add(currCharImage);



        }
    }

    /**
     * Fill and fade background animation from red to black, from opacity 0 to  opacity 1
     */
    public void gameOverAnimation(){
        this.getChildren().add(backGround);

        ParallelTransition pt = new ParallelTransition();

        FillTransition fill = new FillTransition(Duration.seconds(2), backGround, javafx.scene.paint.Color.RED, javafx.scene.paint.Color.BLACK);
        FadeTransition fade = new FadeTransition(Duration.seconds(2), this);

        fade.setFromValue(0.0);
        fade.setToValue(1.0);

        pt.getChildren().addAll(fill,fade);
        pt.setNode(this);

        pt.play();

    }


    /**
     * Add to parent game over word
     */
    public void addGameOverWord(){
        if(!this.getChildren().contains(gameOverWord)){
            this.getChildren().add(gameOverWord);
        }
    }

    //Get methods
    public HBox getGameOverWord() {return gameOverWord;}
    public Rectangle getBackGround() {
        return backGround;
    }
}
