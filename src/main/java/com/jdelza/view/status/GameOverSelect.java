package com.jdelza.view.status;

import com.jdelza.utils.enums.GameOverOptions;
import com.jdelza.utils.enums.Positions;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * This class represents the menu that appears after ‘Game Over’
 */
public class GameOverSelect extends HBox {

    private final VBox selectBar;
    private final VBox gameOverOptions;

    private final ImageView selector;

    public GameOverSelect() {

        selectBar = new VBox();
        gameOverOptions = new VBox();

        //Selector settings
        selector = new ImageView(new Image("com/jdelza/view/assets/items_objects/hearth/FULL_HEARTH.png"));
        selector.setFitWidth(30);
        selector.setFitHeight(30);
        selector.setTranslateY(-100);

        //GameOverSelect dimensions
        this.setPrefSize(300, 300);
        this.setMinSize(300, 300);
        this.setMaxSize(300, 300);

        //SelectBar dimensions
        selectBar.setPrefSize(50, 300);
        selectBar.setMinSize(50, 300);
        selectBar.setMaxSize(50, 300);

        selectBar.setAlignment(Pos.CENTER);
        selectBar.getChildren().add(selector);


        //GameOverOptions dimensions
        gameOverOptions.setPrefSize(250, 300);
        gameOverOptions.setMinSize(250, 300);
        gameOverOptions.setMaxSize(250, 300);

        gameOverOptions.setAlignment(Pos.CENTER_LEFT);

        drawOptions();

        this.getChildren().addAll(selectBar, gameOverOptions);

    }

    /**
     * This method move the selector in three position: up down and bottom.
     * @param pos selector position
     */
    public void moveSelector(Positions pos){

        switch (pos){
            case TOP    -> selector.setTranslateY(-100);
            case CENTER -> selector.setTranslateY(0);
            case BOTTOM -> selector.setTranslateY(100);
        }
    }


    /**
     * This method adds an HBox row for each loss option.
     * The word representing the option is displayed in each row.
     * Each word for each option is displayed by adding an ImageView
     * to each row that represents the character using an image.
     */
    private void drawOptions(){

        for(GameOverOptions goo : GameOverOptions.values()){

            HBox option = new HBox();
            option.setPrefSize(250, 100);
            option.setMinSize(250, 100);
            option.setMaxSize(250, 300);

            for (char c : goo.toString().toCharArray()) {

                ImageView charOption = new ImageView(new Image("com/jdelza/view/assets/user_section/alphabet_font/CHAR_" + c + ".png"));
                charOption.setFitWidth(24);
                charOption.setFitHeight(24);

                option.getChildren().add(
                        charOption
                );
            }

            option.setAlignment(Pos.CENTER_LEFT);

            gameOverOptions.getChildren().add(
                   option
            );
        }

    }

}
