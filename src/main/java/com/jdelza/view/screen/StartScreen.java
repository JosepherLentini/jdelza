package com.jdelza.view.screen;

import com.jdelza.utils.enums.Dimensions;
import javafx.animation.AnimationTimer;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

import java.awt.*;

/**
 * This class represents the graphics for the start screen
 */
public class StartScreen extends Pane {

    private ImageView startImageView;

    private StoryScreen storyScreen = new StoryScreen();

    private AnimationTimer startAnimation;


    public StartScreen() {


        startImageView = new ImageView(new Image("com/jdelza/view/assets/start_data/START_1.png"));

        startImageView.setFitWidth(Dimensions.RENDER_SCREEN_WIDTH.get());
        startImageView.setFitHeight(Dimensions.RENDER_SCREEN_HEIGHT.get());

        this.setPrefSize(Dimensions.RENDER_SCREEN_WIDTH.get(), Dimensions.RENDER_SCREEN_HEIGHT.get());
        this.setMaxSize(Dimensions.RENDER_SCREEN_WIDTH.get(), Dimensions.RENDER_SCREEN_HEIGHT.get());
        this.setMinSize(Dimensions.RENDER_SCREEN_WIDTH.get(), Dimensions.RENDER_SCREEN_HEIGHT.get());


        this.setFocusTraversable(true);
        this.requestFocus();


        this.setStyle(
                "-fx-background-color: black;"
        );


        this.startAnimation = new AnimationTimer() {

            long current = 0;
            final long period = 50_000_000;
            int imageIndex = 1;

            @Override
            public void handle(long l) {
                if (l - current > period){

                    if(imageIndex == 7){
                        imageIndex =1;
                    }

                    startImageView.setImage(
                            new Image(
                                    "com/jdelza/view/assets/start_data/START_"+imageIndex+".png"));
                    imageIndex++;
                    current = l;

                }
            }

        };

        this.getChildren().add(startImageView);


        startAnimation.start();



    }
    //Get method
    public StoryScreen getStoryScreen() {
        return storyScreen;
    }


    /**
     * This method changes the image on the start screen
     * @param image new image
     */
    public void setStartImageViewImage(Image image) {
        this.startImageView.setImage(image);
    }

    /**
     * This method stop the start screen animation
     */
    public void stopTitleBackgroundAnimation(){
        this.startAnimation.stop();
    }

    /**
     * This method changes the screen in the history section
     */
    public void goToStorySection(){

        this.getChildren().setAll(getStoryScreen());
        startAnimation.stop();

        storyScreen.storyScreenAnimation();
    }



}
