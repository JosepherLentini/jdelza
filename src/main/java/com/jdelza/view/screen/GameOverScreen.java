package com.jdelza.view.screen;
import com.jdelza.utils.enums.Dimensions;
import com.jdelza.view.status.GameOverSelect;
import javafx.geometry.Pos;
import javafx.scene.layout.StackPane;


/**
 * This class represents the graphics for the game over screen
 */
public class GameOverScreen extends StackPane {

    private final GameOverSelect gameOverSelect;

    public GameOverScreen() {

        gameOverSelect = new GameOverSelect();

        this.setPrefSize(Dimensions.RENDER_SCREEN_WIDTH.get(), Dimensions.RENDER_SCREEN_HEIGHT.get());
        this.setMinSize(Dimensions.RENDER_SCREEN_WIDTH.get(), Dimensions.RENDER_SCREEN_HEIGHT.get());
        this.setMaxSize(Dimensions.RENDER_SCREEN_WIDTH.get(), Dimensions.RENDER_SCREEN_HEIGHT.get());


        this.setAlignment(Pos.CENTER);


        this.getChildren().add(gameOverSelect);


    }

    //Get method
    public GameOverSelect getGameOverSelect() {
        return gameOverSelect;
    }
}
