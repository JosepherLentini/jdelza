package com.jdelza.view.screen;
import com.jdelza.utils.enums.Dimensions;
import com.jdelza.view.status.GameOverSelect;
import javafx.geometry.Pos;
import javafx.scene.layout.StackPane;

public class GameOverScreen extends StackPane {

    private final GameOverSelect gameOverSelect;

    public GameOverScreen() {

        gameOverSelect = new GameOverSelect();

        this.setPrefSize(Dimensions.RENDER_SCREEN_WIDTH.get(), Dimensions.RENDER_SCREEN_HEIGHT.get());
        this.setMinSize(Dimensions.RENDER_SCREEN_WIDTH.get(), Dimensions.RENDER_SCREEN_HEIGHT.get());
        this.setMaxSize(Dimensions.RENDER_SCREEN_WIDTH.get(), Dimensions.RENDER_SCREEN_HEIGHT.get());


        this.setStyle(
                "-fx-border-color: red; " +
                        "-fx-border-style: solid; " +
                        "-fx-border-width: 3px; "
        );

        this.setAlignment(Pos.CENTER);


        this.getChildren().add(gameOverSelect);


    }


    public GameOverSelect getGameOverSelect() {
        return gameOverSelect;
    }
}
