package com.jdelza.view.user;

import com.jdelza.utils.enums.GameKey;
import com.jdelza.view.screen.UserScreen;
import javafx.geometry.Pos;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;

/**
 * This class displays the score on the user registration screen
 */
public class ScoreBox extends StackPane {

    private HBox scoreLine;

    public ScoreBox() {


        this.scoreLine = new HBox();
        scoreLine.setPrefSize(100,24);
        scoreLine.setMaxSize(100,24);
        scoreLine.setMinSize(100,24);
        scoreLine.setSpacing(3);


        //set current class dimension
        this.setPrefSize(200, 200);
        this.setMaxSize(200, 200);
        this.setMinSize(200, 200);

        StackPane.setAlignment(scoreLine, Pos.CENTER);

        this.getChildren().add(scoreLine);

    }

    /**
     * This function takes a score—an integer—as input and writes it to the score section.
     * @param score new score
     */
    public void writeScore(int score){

        scoreLine.getChildren().clear();

        String scoreString = Integer.toString(score);

        for (char c : scoreString.toCharArray()){

            addNumber(GameKey.fromValue(Character.toString(c)));

        }
    }

    /**
     * This feature allows you to add a number and then display it in the score bar
     * @param key GameKey for the character you want to add
     */
    public void addNumber(GameKey key){

        Pane newNumber = new Pane();
        newNumber.setPrefSize(24, 24);
        newNumber.setMaxSize(24, 24);
        newNumber.setMinSize(24, 24);

        ImageView numberImageView = new ImageView(UserScreen.getKeysImages().get(key));
        numberImageView.setFitHeight(24);
        numberImageView.setFitWidth(24);


        newNumber.getChildren().add(numberImageView);

        this.scoreLine.getChildren().add(newNumber);
    }


}
