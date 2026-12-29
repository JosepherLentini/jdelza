package com.jdelza.view.screen;

import com.jdelza.utils.enums.Dimensions;
import javafx.animation.TranslateTransition;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

import java.util.Objects;

/**
 * This class represents the graphics for the screen on which the game’s story is presented
 */
public class StoryScreen extends Pane {


    private ImageView storyImageView;


    public StoryScreen() {


        this.setPrefSize(Dimensions.RENDER_SCREEN_WIDTH.get(), Dimensions.RENDER_SCREEN_HEIGHT.get());
        this.setMaxSize(Dimensions.RENDER_SCREEN_WIDTH.get(), Dimensions.RENDER_SCREEN_HEIGHT.get());
        this.setMinSize(Dimensions.RENDER_SCREEN_WIDTH.get(), Dimensions.RENDER_SCREEN_HEIGHT.get());


        this.storyImageView = new ImageView();
        storyImageView.setFitHeight(Dimensions.RENDER_SCREEN_HEIGHT.get());
        storyImageView.setFitWidth(Dimensions.RENDER_SCREEN_WIDTH.get());
        storyImageView.setImage(new Image(Objects.requireNonNull(getClass().getResourceAsStream("/com/jdelza/view/assets/start_data/STORY_SCREEN.png"))));

        this.setTranslateY(Dimensions.RENDER_SCREEN_HEIGHT.get());

        this.getChildren().add(storyImageView);

    }


    /**
     * This method creates and runs the animation for the story screen’s fade-in effect
     */
    public void storyScreenAnimation(){
        TranslateTransition transition = new TranslateTransition();

        transition.setDuration(Duration.seconds(5));


        transition.setNode(this);

        transition.setToY(0);


        transition.play();
    }
}
