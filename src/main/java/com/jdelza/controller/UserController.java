package com.jdelza.controller;

import com.jdelza.model.UserModel;
import com.jdelza.utils.enums.Directions;
import com.jdelza.utils.enums.GameKey;
import com.jdelza.view.UserView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;


/**
 * This class handles user input commands for the Users section and the user registration section.
 */
public class UserController {


    private UserModel userModel ;
    private UserView userView ;

    /**
     * UserController constructor
     * @param userModel userModel instance
     * @param userView userView instance
     */
    public UserController(UserModel userModel, UserView userView) {

            this.userModel = userModel;
            this.userView = userView;

            //key event on UserSelect focus
            this.userView.getUserScreen().getUserSelect().setOnKeyPressed(this::userSelectKeyEvents);

            //Key event on UserRegistrationScreen
            this.userView.getUserScreen().getUserRegistrationScreen().setOnKeyPressed(keyEvent -> {
                userRegistrationKeyEvents(keyEvent);
                saveTheName(keyEvent);
            });
    }

    /**
     * This method handles userSelect section key events
     * @param event input event when key is pressed on userSelect section
     */
    public void userSelectKeyEvents(KeyEvent event){
        switch (event.getCode()){
            case DOWN -> changeSelectedUser(Directions.DOWN);
            case UP -> changeSelectedUser(Directions.UP);
            case ENTER -> userModel.registerOrPlay();

        }
    }

    /**
     * This method handles user section key events
     * @param event input event when key is pressed on user section
     */
    public void userRegistrationKeyEvents(KeyEvent event){
        String permittedKeys = "abcdefghijklmnopqrstuvwxyz-.0123456789";

        if (event.getCode() == KeyCode.BACK_SPACE){
            System.out.println(event.getText());
            userModel.cancelKeys();
        }else if(permittedKeys.contains(event.getCode().getChar().toLowerCase())){

            userModel.writeName(GameKey.fromValue(event.getCode().getChar().toLowerCase()));
        }

    }

    /**
     * This method is called when the command to save the player's name is executed.
     * @param event key event
     */
    private void saveTheName(KeyEvent event){
        if (event.getCode() == KeyCode.ENTER){
            userModel.nameRegistration();
        }
    }


    /**
     * This method is called when you want to execute the command to select a player in the users section
     * @param direction
     */
    public void changeSelectedUser(Directions direction){
        userModel.selectUser(direction);
    }



}
