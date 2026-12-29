package com.jdelza.view.characters;

import com.jdelza.model.entities.Position;
import com.jdelza.model.weapons.Weapon;
import com.jdelza.utils.enums.Directions;
import com.jdelza.utils.enums.Dimensions;
import com.jdelza.view.items_objects.ItemView;
import com.jdelza.view.weapons.SwordView;
import javafx.animation.AnimationTimer;
import javafx.animation.TranslateTransition;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * This class represents the player’s graphics
 */
public class PlayerView extends CharacterView {


    //private final ImageView tileImageView;             //Player imageView
    boolean frame = false;                      //This is used to switch player movement image
    boolean colorFrame = false;

    //Sword
    SwordView playerSword = new SwordView("PLAYER_WEAPON");
    SwordView throwingWeapon = new SwordView("PLAYER_THROW_WEAPON");

    //Images
    private Map<Directions, Image[]> walkingImage = new HashMap<>();    //Key: direction, Value: Image of direction
    private Map<Directions, Image[][]> injureImages = new HashMap<>();
    private Map<Directions, Image[]> playerAttackImages = new HashMap<>();
    private Map<Directions, Image[]> swordAttackImages = new HashMap<>();

    //Direction
    private Directions playerDirection;

    //Animations
    private final AnimationTimer gameOverAnimation;


    public PlayerView() {

        this.gameOverAnimation = playerGameOverAnimation();

        addImagesOfOrientedCharacters("com/jdelza/view/assets/player/player_walk/", 1, walkingImage);


        for (Directions dir : Directions.values()) {

            String path = "com/jdelza/view/assets/player/PLAYER_INJURE/";
            Image[][] images = new Image[2][2];


            for (int i = 1; i < 3; i++) {
                for (int j = 1; j < 3; j++) {
                    images[i - 1][j - 1] = new Image(path + dir.name() + "_" + i + "_" + j + ".png");
                }
            }

            injureImages.put(dir, images);

        }

        addAttackImages();

        playerDirection = Directions.DOWN;


        tileImageView.setImage(walkingImage.get(playerDirection)[0]);
        tileImageView.toFront();
        this.getChildren().add(tileImageView);


        this.toFront();
    }


    //Get methods
    public Map<Directions, Image[]> getWalkingImage() {return walkingImage;}
    public Directions getPlayerDirection() {return playerDirection;}
    public SwordView getPlayerSword() {return playerSword;}
    public SwordView getThrowingWeapon() {return throwingWeapon;}
    public Map<Directions, Image[]> getPlayerAttackImages() {return playerAttackImages;}
    public Map<Directions, Image[]> getSwordAttackImages() {return swordAttackImages;}


    //Set methods
    public void setTileImageView(Image image) {tileImageView.setImage(image);}
    public void setPlayerDirection(Directions playerDirection) {this.playerDirection = playerDirection;}


    /**
     * This method allows you to set the player’s ImageView, i.e. the image that represents the player
     * @param direction player direction
     */
    public void changePlayerImageView(Directions direction){
        tileImageView.getImage().cancel();

        tileImageView.setImage(walkingImage.get(direction)[0]);

        if(!this.getChildren().contains(tileImageView)){
            this.getChildren().add(tileImageView);
        }
    }


    /**
     * This method occurs when player hit with weapons or enemies.
     * It consists giving player color that represent injuring status
     */
    public void changeSpriteWhileInjuring(Directions direction){
        if (frame)
            tileImageView.setImage(injureImages.get(direction)[colorFrame ? 0 : 1][0]);
        else
            tileImageView.setImage(injureImages.get(direction)[colorFrame ? 0 : 1][1]);

        frame = !frame;
    }

    public void changeInjureColor() {
        tileImageView.setImage(injureImages.get(playerDirection)[colorFrame ? 0 : 1][this.frame ? 0 : 1]);
        this.colorFrame = !this.colorFrame;
    }


    /**
     * This method allows you to add images of the player’s sword
     */
    private void addAttackImages() {


        for (Directions dir : Directions.values()) {

            String swordPath = "com/jdelza/view/assets/weapons/sword/attack_sword/SWORD_";
            String playerPath = "com/jdelza/view/assets/player/player_attack/ATTACK_";

            Image[] si = new Image[3];
            Image[] pi = new Image[3];

            for (int i = 0; i < 3; i++) {
                int imgIndex = i + 1;
                si[i] = new Image(swordPath + dir.name() + "_" + imgIndex + ".png");
                pi[i] = new Image(playerPath + dir.name() + "_" + imgIndex + ".png");
            }
            this.swordAttackImages.put(dir, si);
            this.playerAttackImages.put(dir, pi);

        }
    }

    /**
     * This method demonstrates the movement of the sword when the player attacks.
     */
    public void attack(Directions direction) {
        showSword(direction);
    }


    /**
     * This method is used to add the sword to the map and position it there
     * @param overworld current map
     * @param weapon    player current weapon
     */
    public void addPlayerWeaponToTheScreen(Pane overworld, Weapon weapon) {

        getThrowingWeapon().setLayoutY(0);
        getThrowingWeapon().setLayoutX(0);

        int x = weapon.getPosition().getZoneCoordinates().getX() * Dimensions.MAP_COLUMNS.get();
        int y = weapon.getPosition().getZoneCoordinates().getY() * Dimensions.MAP_ROWS.get();


        getThrowingWeapon().setLayoutY(weapon.getPosition().getCellCoordinates().getY() * Dimensions.TILE_HEIGT.get());
        getThrowingWeapon().setLayoutX(weapon.getPosition().getCellCoordinates().getX() * Dimensions.TILE_WIDTH.get());

        overworld.getChildren().add(getThrowingWeapon());
    }

    public void moveThrownWeaponView(Directions direction) {

        getThrowingWeapon().swordThrowingToggleImage(direction);

        TranslateTransition transition = new TranslateTransition();
        transition.setNode(getThrowingWeapon());

        //Setting transition duration
        transition.setDuration(Duration.millis(50));


        switch (direction) {
            //Move the player in the indicated direction; translate the player by a certain distance
            case UP:
                transition.setByY(-Dimensions.TILE_HEIGT.get());
                break;
            case DOWN:
                transition.setByY(+Dimensions.TILE_HEIGT.get());
                break;
            case LEFT:
                transition.setByX(-Dimensions.TILE_WIDTH.get());
                break;
            case RIGHT:
                transition.setByX(+Dimensions.TILE_WIDTH.get());
                break;
        }

        //Start transition
        transition.play();

    }

    /**
     * This method is called when a player’s attack ends.
     * When this method is called, the sword will return to its starting position.
     */
    public void endAttack() {
        this.getChildren().remove(this.playerSword);
        this.playerSword.setLayoutY(0);
        this.playerSword.setLayoutX(0);
        this.tileImageView.setImage(walkingImage.get(getPlayerDirection())[0]);
    }

    /**
     * This method adds the sword graphic to the list of nodes,
     * selecting the correct image based on the player’s current direction
     * @param direction current player direction
     */
    public void showSword(Directions direction) {

        switch (direction) {
            case UP -> this.playerSword.setLayoutY(-super.getTileHeight());
            case DOWN -> this.playerSword.setLayoutY(super.getTileHeight());
            case LEFT -> this.playerSword.setLayoutX(-super.getTileWidth());
            case RIGHT -> this.playerSword.setLayoutX(super.getTileWidth());
        }


        this.getChildren().add(this.playerSword);
    }

    /**
     * This method moves the player on the map according to the new position provided as input
     * @param position new player position
     */
    public void playerChangePosition(Position position) {
        int x = position.getCellCoordinates().getX();
        int y = position.getCellCoordinates().getY();

        this.setTranslateX(x * Dimensions.TILE_WIDTH.get());
        this.setTranslateY(y * Dimensions.TILE_HEIGT.get());

    }

    /**
     * This method adds an item to the list of nodes so that it is displayed on screen
     * @param item item
     */
    public void takeItem(ItemView item) {
        getChildren().add(item);
        setTileImageView(new Image("com/jdelza/view/assets/player/PLAYER_TAKE_ITEM.png"));

    }

    /**
     * This method changes the player’s on-screen direction
     * @param direction new direction
     */
    public void changePlayerDirection(Directions direction) {
        setTileImageView(walkingImage.get(direction)[frame ? 1 : 0]);
    }

    /**
     * This method creates and returns the player’s ‘game over’ animation when they lose
     * @return game over animation
     */
    private AnimationTimer playerGameOverAnimation() {


        return new AnimationTimer() {

            int times = 3;
            int direction = 0;
            long current = 0;
            final long period = 250_000_000;


            @Override
            public void handle(long l) {

                if (l - current > period) {


                    if (times <= 0) {

                        stop();
                    }
                    else {animation(); current = l;}

                }
            }


            public void animation(){

                if(direction >= 4){
                    direction = 0;
                    times--;
                }

                switch (direction){
                    case 0 -> setTileImageView(walkingImage.get(Directions.DOWN)[0]);
                    case 1 -> setTileImageView(walkingImage.get(Directions.LEFT)[0]);
                    case 2 -> setTileImageView(walkingImage.get(Directions.UP)[0]);
                    case 3 -> setTileImageView(walkingImage.get(Directions.RIGHT)[0]);
                }


                direction++;
            }

        };


    }



    @Override
    public void changeSprite(Directions direction) {
        setPlayerDirection(direction);


        {
            if (frame)
                tileImageView.setImage(walkingImage.get(direction)[0]);
            else
                tileImageView.setImage(walkingImage.get(direction)[1]);

            frame = !frame;

        }


    }




}
