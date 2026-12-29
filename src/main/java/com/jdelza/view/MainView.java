package com.jdelza.view;

import com.jdelza.model.GameModel;
import com.jdelza.utils.enums.Events;
import com.jdelza.view.screen.GameOverScreen;
import com.jdelza.view.screen.MainScreen;
import javafx.animation.TranslateTransition;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.util.Duration;

import java.util.Observable;
import java.util.Observer;

/**
 * This class handles all the game’s graphics and all events relating to transitions between screens
 */
public class MainView extends Observable implements Observer{

    //Wrapper of all section components
    private final MainScreen mainScreen;

    //Views
    private final GameView gameView;
    private final StartView startView;
    private final UserView userView;
    private final GameOverView gameOverView;


    public MainView() {

        this.mainScreen = new MainScreen();
        mainScreen.setAlignment(Pos.CENTER);

        this.gameView = new GameView();
        this.startView = new StartView();
        this.userView = new UserView();
        this.gameOverView = new GameOverView();

        mainScreen.getChildren().add(startView.getStartScreen());


    }

    //get screen methods
    public MainScreen getMainScreen() {
        return mainScreen;
    }

    //Get views methods
    public GameView getGameView() {return gameView;}
    public StartView getStartView() {return startView;}
    public UserView getUserView() {return userView;}
    public GameOverView getGameOverView() {return gameOverView;}

    /**
     * This method allows you to view the story screen
     */
    public void switchToStoryScene(){

        TranslateTransition transition = new TranslateTransition();
        transition.setDuration(Duration.seconds(1));
        transition.setNode(startView.getStartScreen());

        startView.getStartScreen().stopTitleBackgroundAnimation();
        startView.getStartScreen().setStartImageViewImage(new Image("com/jdelza/view/assets/start_data/START_PRESSED.png"));

        transition.setOnFinished(actionEvent -> {

            startView.getStartScreen().goToStorySection();

            AudioManager.getInstance().playSoundtrack("src/main/java/com/jdelza/view/assets/audio_sample/story_screen.wav");

            setChanged();
            notifyObservers(Events.GO_TO_STORY_SCREEN);

        }

        );
        transition.play();

    }


    @Override
    public void update(Observable o, Object arg) {


        if (arg instanceof Events events){
            switch (events){
                case START_GAME -> {
                    AudioManager.getInstance().getSoundTrackClip().close();
                    AudioManager.getInstance().playSoundtrack("src/main/java/com/jdelza/view/assets/audio_sample/overworld.wav");
                    mainScreen.getChildren().setAll(gameView.getGamescreen());
                    setChanged();
                    notifyObservers(Events.START_GAME);

                }
                case GO_TO_STORY_SCREEN -> {
                    AudioManager.getInstance().play("src/main/java/com/jdelza/view/assets/audio_sample/start_press_enter.wav");
                    switchToStoryScene();

                }
                case GO_TO_USER_SCREEN -> {
                    mainScreen.getChildren().setAll(userView.getUserScreen());
                    AudioManager.getInstance().getSoundTrackClip().close();
                }
                case GO_TO_GAME_OVER_MENU -> {
                    AudioManager.getInstance().getSoundTrackClip().close();
                    AudioManager.getInstance().playSoundtrack("src/main/java/com/jdelza/view/assets/audio_sample/game_over_section.wav");
                    mainScreen.getChildren().setAll(gameOverView.getGameOverScreen());
                    gameOverView.getGameOverScreen().requestFocus();

                }
                case CONTINUE_THE_GAME -> {
                    mainScreen.getChildren().setAll(gameView.getGamescreen());
                    gameView.getGamescreen().requestFocus();

                }
                case RETRY -> {
                    mainScreen.getChildren().setAll(gameView.getGamescreen());
                    gameView.getGamescreen().requestFocus();

                }
            }

            if(o instanceof GameModel && events == Events.SAVE_THE_GAME){
                mainScreen.getChildren().setAll(userView.getUserScreen());
                userView.getUserScreen().getUserSelect().requestFocus();
            }

        }





    }
}
