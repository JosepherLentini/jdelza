package com.jdelza.controller;

import com.jdelza.model.GameModel;
import com.jdelza.utils.enums.Directions;
import com.jdelza.utils.enums.Events;
import com.jdelza.utils.enums.GameStatus;
import com.jdelza.utils.events.*;
import com.jdelza.view.AudioManager;
import com.jdelza.view.GameView;
import javafx.animation.AnimationTimer;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import java.io.IOException;
import java.util.Observable;
import java.util.Observer;


/**
 * This class is responsible for executing the commands entered to control the actions in a game.
 * The class also contains the game loop.
 */
public class GameController implements Observer {

    private final GameModel gameModel;

    private GameStatus gameStatus;

    private AnimationTimer gameLoop;

    private boolean upPressed, downPressed, leftPressed, rightPressed, spacePressed;

    private long lastMove = 0;
    private final long MOVE_DELAY = 160_000_000; // 200 ms

    private long enemyAnimation = 0;
    private final long ENEMY_MOVE_DELAY = 300_000_000;

    private long weaponAnimation = 0;
    private final long WEAPOM_DELAY = 100_000_000;


    private long playerAttackAnimation = 0;
    private final long PLAYER_ATTACK_DELAY = 100_000_000;

    private long swordThrowingAnimation = 0;
    private final long SWORD_THROWING_DELAY = 50_000_000;


    /**s
     * GameController contractor
     * @param gameModel gameModel instance
     * @param gameView  gameView instance
     */
    public GameController(GameModel gameModel, GameView gameView) {

        this.gameModel = gameModel;
        this.gameStatus = GameStatus.PLAY;

        //Add a gameview as an observer of the model
        gameModel.addObserver(gameView);

        //Game view: on key pressed event
        gameView.getGamescreen().setOnKeyPressed(this::handleKeyPressed);
        gameView.getGamescreen().setOnKeyReleased(this::handleKeyReleased);


        //Game loop created by javafx animation timer
        gameLoop = new AnimationTimer() {
            @Override
            public void handle(long l) {
                gameLoopActions(l);

            }
        };

    }


    /**
     * This method is called when a game starts.
     * It starts the game loop and initializes the game.
     */
    public void startGame(){
        this.gameLoop.start();
        gameModel.startGame();
        gameStatus = GameStatus.PLAY;
    }

    /**
     * Method that is called whe a key is pressed
     * @param ke, type KeyEvent
     */
    public void handleKeyPressed(KeyEvent ke){
        KeyCode code = ke.getCode();

        switch (code) {
            case UP    -> upPressed = true;
            case DOWN  -> downPressed = true;
            case LEFT  -> leftPressed = true;
            case RIGHT -> rightPressed = true;
            case SPACE -> spacePressed = true;
            case P -> playPause();
        }

    }


    /**
     * Method that is called when a key is released
     * @param ke
     */
    public void handleKeyReleased(KeyEvent ke){

        switch (ke.getCode()) {
            case UP -> upPressed = false;
            case DOWN -> downPressed = false;
            case LEFT -> leftPressed = false;
            case RIGHT -> rightPressed = false;
            case SPACE -> spacePressed = false;
        }

    }

    /**
     * This method is used to execute the command that pauses the game or resumes play after it has been paused.
     */
    public void playPause(){

        if(gameStatus == GameStatus.PAUSE){
            gameLoop.start();
            gameStatus = GameStatus.PLAY;
            gameModel.playPauseTheGame(GameStatus.PLAY);
        }else{
            gameLoop.stop();
            gameStatus = GameStatus.PAUSE;
            gameModel.playPauseTheGame(GameStatus.PAUSE);
        }

    }

    /**
     * This method allows the player’s movement to be executed in the view and the model to be updated
     * @param now
     */
    public void movePlayer(long now){

        if (upPressed && now - lastMove >= MOVE_DELAY) {
            gameModel.movePlayer(Directions.UP);
            lastMove = now;
        } else if (downPressed && now - lastMove >= MOVE_DELAY) {
            gameModel.movePlayer(Directions.DOWN);
            lastMove = now;

        } else if (leftPressed && now - lastMove >= MOVE_DELAY) {
            gameModel.movePlayer(Directions.LEFT);
            lastMove = now;
        } else if (rightPressed && now - lastMove >= MOVE_DELAY) {
            gameModel.movePlayer(Directions.RIGHT);
            lastMove = now;
        }

    }

    /**
     * This method is responsible for executing the command that prompts the player to attack
     */
    public void playerAttack(){
        if (spacePressed){
            gameModel.playerAttack();
        }
    }

    /**
     * This method contains the actions that are executed by the game loop.
     * @param now current instant
     */
    public void gameLoopActions(long now){

        //Player movement
        if ( !gameModel.getCurrentMap().isZoneChanging() && !gameModel.getPlayer().isAttacking()){movePlayer(now); }

        //player attack
        playerAttack();

        //Enemy actions
        if (now - enemyAnimation >= ENEMY_MOVE_DELAY) {
            gameModel.enemyMovementActions();
            enemyAnimation = now;
        }

        //Weapon actions
        if (now - weaponAnimation >= WEAPOM_DELAY){
            gameModel.enemyAttack();
            weaponAnimation = now;
        }

        //Player attack
        if (gameModel.getPlayer().isAttacking()){
            if (now - playerAttackAnimation >= PLAYER_ATTACK_DELAY){
                gameModel.playerAttack();
                playerAttackAnimation = now;
            }
        }

        //Player weapon throwing
        if(gameModel.getPlayer().isWeaponThrowing()){

            if (now - swordThrowingAnimation >= SWORD_THROWING_DELAY){

                gameModel.throwPlayerWeapon();
                swordThrowingAnimation = now;
            }
        }

    }


    @Override
    public void update(Observable o, Object arg) {


        if (arg instanceof Events events){
            switch (events) {
                case START_GAME -> startGame();
                case GO_TO_GAME_OVER_MENU -> gameModel.goToGameOverMenu();
                case CONTINUE_THE_GAME -> {
                    gameModel.continueGame();
                    gameLoop.start();
                }
                case SAVE_THE_GAME -> gameModel.saveGame();
                case RETRY -> {

                    try {
                        gameModel.retry();
                        gameLoop.start();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }

            }

        }

        if (arg instanceof PlayerTakeDamage pc){
            if (!pc.isPlayerInjuring()){
                gameModel.getPlayer().setHasPlayerInjuring(false);
            }
        }

        if (arg instanceof PlayerAttack){gameModel.getPlayer().endAttack();}

        if (arg instanceof SwordThrowing st){

            if(st.getStatus() == GameStatus.END){

                gameModel.getPlayer().resetAttack();
            }else{
                AudioManager.getInstance().play("src/main/java/com/jdelza/view/assets/audio_sample/sword_throwing.wav");
                gameModel.getPlayer().setWeaponThrowing(true);
            }
        }

        if (arg instanceof PlayerTakeItem pti){if(pti.getStatus() == GameStatus.END )  gameModel.getPlayer().setTakingItem(false);}

        if(arg instanceof ChangeZone changeZone){
            gameModel.getCurrentMap().setZoneChanging(!(changeZone.getStatus() == GameStatus.END));
            gameModel.endOfSwitchZone();
        }

        if(arg instanceof GameStatus gameStatus && gameStatus == GameStatus.GAME_OVER){gameLoop.stop();}

    }
}
