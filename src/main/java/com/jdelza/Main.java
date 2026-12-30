package com.jdelza;


import com.jdelza.controller.GameController;
import com.jdelza.controller.GameOverController;
import com.jdelza.controller.StartController;
import com.jdelza.controller.UserController;
import com.jdelza.model.GameModel;
import com.jdelza.model.GameOverModel;
import com.jdelza.model.StartModel;
import com.jdelza.model.UserModel;
import com.jdelza.model.characters.Player;
import com.jdelza.model.game_data.GameDataStorage;
import com.jdelza.view.AudioManager;
import com.jdelza.view.MainView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Screen;
import javafx.stage.Stage;
import java.awt.*;


public class Main extends Application{


    public static void main(String[] args) {
        // Avvia l'applicazione JavaFX
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {

        //Game data
        GameDataStorage gameDataStorage = new GameDataStorage();
        Player player = Player.getPlayerInstance();


        GameModel gameModel = new GameModel(player, gameDataStorage);
        UserModel userModel = new UserModel(gameDataStorage);
        GameOverModel gameOverModel = new GameOverModel();


        MainView main = new MainView();
        //UserView userView = new UserView();

        GameController  gameController  = new GameController(gameModel, main.getGameView());

        //Initializing userController
        UserController userController = new UserController(userModel, main.getUserView());

        //Initializing gameOverController
        GameOverController gameOverController = new GameOverController(gameOverModel, main.getGameOverView());

        StartModel startModel  = new StartModel(main, gameController);
        StartController startController = new StartController(main.getStartView(), gameController, startModel);
        main.addObserver(startController);

        //OBSERVERS INITIALIZATION

            //MainView observers
            main.addObserver(gameController);

            //UserModel observers
            userModel.addObserver(main.getUserView());
            userModel.addObserver(main);

            //GameView observers
            main.getGameView().addObserver(gameController);

            //GameOverView observers
            //main.getGameOverView().addObserver(gameOverController);

            //GameModel observers
            gameModel.addObserver(main);
            gameModel.addObserver(main.getUserView());

            //GameOverModel observers
            gameOverModel.addObserver(main.getGameOverView());
            gameOverModel.addObserver(main);
            gameOverModel.addObserver(gameController);
            //gameOverModel.addObserver(userController);



        StackPane root = main.getMainScreen();
        root.setStyle( "-fx-background-color: black;");

        // Prende l'altezza visibile dello schermo principale (escludendo la barra delle applicazioni)
        double bounds = Screen.getPrimary().getVisualBounds().getHeight();

        Scene scene = new Scene(root);

        stage.setScene(scene);
        stage.setTitle("Jdelza");
        stage.setMaximized(true);

        stage.centerOnScreen();

        stage.setOnCloseRequest(event -> {
            AudioManager.getInstance().getSoundTrackClip().stop();
            AudioManager.getInstance().getSoundTrackClip().close();

        });

        AudioManager.getInstance().getSoundTrackClip().close();
        AudioManager.getInstance().playSoundtrack("src/main/java/com/jdelza/view/assets/audio_sample/story_screen.wav");

        stage.show();

    }



}

