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

public class MainView extends Observable implements Observer{

    //Wrapper of all section components
    private final MainScreen mainScreen;

    //Model
   // private GameModel gameModel;

    //Views
    private final GameView gameView;
    private final StartView startView;
    private final UserView userView;
    private final GameOverView gameOverView;


    public MainView() {

        //AudioManager.getInstance().play();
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

    public void switchToStoryScene(){

        TranslateTransition transition = new TranslateTransition();
        transition.setDuration(Duration.seconds(1));
        transition.setNode(startView.getStartScreen());

        startView.getStartScreen().stopTitleBackgroundAnimation();
        startView.getStartScreen().setStartImageViewImage(new Image("com/jdelza/view/assets/start_data/START_PRESSED.png"));

        transition.setOnFinished(actionEvent -> {

            //System.out.println("finito");
            startView.getStartScreen().goToStorySection();

            setChanged();
            //notifyObservers("STORY");
                    notifyObservers(Events.GO_TO_STORY_SCREEN);

        }

        );
        transition.play();

    }


    /**
     * This function writes the word "score" in to the status bar
     */
    private void writeWordInToHBox(HBox box, String word){


        for (char c : word.toCharArray()){

            ImageView currCharImage = new ImageView();

            currCharImage.setFitHeight(24);
            currCharImage.setFitWidth(24);

            if(!(c == ' ')){
                String path = "com/jdelza/view/assets/user_section/alphabet_font/CHAR_"
                        + Character.toString(c).toUpperCase()
                        +".png";

                currCharImage.setImage(new Image(path));
            }


            box.getChildren().add(currCharImage);

        }
    }



    @Override
    public void update(Observable o, Object arg) {

        /*
        if (arg instanceof String stringEvent){
            switch (stringEvent){
                case "START_GAME" -> {
                    mainScreen.getChildren().setAll(gameView.getGamescreen());
                    //gameView.getGamescreen().requestFocus();

                    setChanged();
                    notifyObservers("START_GAME");
                }
                case "STORY" -> switchToStoryScene();
                case "USER" -> {
                    mainScreen.getChildren().setAll(userView.getUserScreen());

                }
            }
        }

         */

        if (arg instanceof Events events){
            switch (events){
                case START_GAME -> {
                    mainScreen.getChildren().setAll(gameView.getGamescreen());
                    //gameView.getGamescreen().requestFocus();
                    setChanged();
                    notifyObservers(Events.START_GAME);
                }
                case GO_TO_STORY_SCREEN -> switchToStoryScene();
                case GO_TO_USER_SCREEN -> mainScreen.getChildren().setAll(userView.getUserScreen());
                case GO_TO_GAME_OVER_MENU -> {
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
                /*
                case SAVE_THE_GAME -> {
                    mainScreen.getChildren().setAll(userView.getUserScreen());
                    userView.getUserScreen().getUserSelect().requestFocus();

                }

                 */
                }
            }

            if(o instanceof GameModel && events == Events.SAVE_THE_GAME){


                System.out.println("Dovrebbe arrivare da GameModel per cambiare sezione " + o.getClass());

                mainScreen.getChildren().setAll(userView.getUserScreen());
                userView.getUserScreen().getUserSelect().requestFocus();
            }

        }





    }
}
