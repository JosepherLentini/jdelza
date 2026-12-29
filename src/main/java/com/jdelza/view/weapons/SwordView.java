package com.jdelza.view.weapons;

import com.jdelza.utils.enums.Dimensions;
import com.jdelza.utils.enums.Directions;
import javafx.animation.ParallelTransition;
import javafx.animation.TranslateTransition;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * This class represents the graphic of a sword
 */
public class SwordView extends WeaponView{

    private ImageView swordImageView;

    private boolean throwingFrame = true;


    //Images
    private Map<Directions, Image[]> throwingImages = new HashMap<>();

    public SwordView(String weaponID) {

        super(weaponID);

        this.swordImageView  = new ImageView();
        swordImageView.setImage(new Image("com/jdelza/view/assets/weapons/ROCK.png"));

        for (Directions dir : Directions.values()) {

            String path = "com/jdelza/view/assets/weapons/sword/attack_sword/SWORD_THROWING_";

            Image[] images = new Image[2];

            for (int i = 0; i < 2; i++) {

                images[i] = new Image(path + dir.name()+ "_" + i + ".png");

            }

            throwingImages.put(dir, images);

        }

        swordImageView.setFitWidth(Dimensions.TILE_WIDTH.get());
        swordImageView.setFitHeight(Dimensions.TILE_HEIGT.get());
        swordImageView.setSmooth(false);

        this.getChildren().add(swordImageView);
    }


    //Get methods
    public ImageView getSwordImageView() {
        return swordImageView;
    }

    /**
     * This method is used to change the image representing the sword
     * @param image new sword image
     */
    public void changeSwordImage(Image image){swordImageView.setImage(image);}


    /**
     * This method changes the sword’s appearance when it is thrown to simulate the flashing animation
     * @param direction sword direction
     */
    public void swordThrowingToggleImage(Directions direction){

        if (throwingFrame){
            swordImageView.setImage(
                    throwingImages.get(direction)[0]
            );
        }
        else{
            swordImageView.setImage(
                    throwingImages.get(direction)[1]
            );
        }

        this.throwingFrame = !throwingFrame;

    }


    /**
     * This method creates and plays the sword animation when it collides with the edges
     * @param ow current map
     */
    public void swordCollision(Pane ow){
        String leftUpCollisionPath = "com/jdelza/view/assets/weapons/sword/SWORD_COLLISION_LEFT_UP_1.png";
        String leftDownCollisionPath = "com/jdelza/view/assets/weapons/sword/SWORD_COLLISION_LEFT_DOWN_1.png";
        String rightUpCollisionPath = "com/jdelza/view/assets/weapons/sword/SWORD_COLLISION_RIGHT_UP_1.png";
        String rightDownCollisionPath = "com/jdelza/view/assets/weapons/sword/SWORD_COLLISION_RIGHT_DOWN_1.png";

        StackPane lU = new StackPane();
        StackPane lD = new StackPane();
        StackPane rU = new StackPane();
        StackPane rD = new StackPane();



        ImageView leftUp = new ImageView(new Image(leftUpCollisionPath));
        ImageView leftDown = new ImageView(new Image(leftDownCollisionPath));
        ImageView rightUp = new ImageView(new Image(rightUpCollisionPath));
        ImageView rightDown = new ImageView(new Image(rightDownCollisionPath));



        lU.getChildren().add(leftUp);
        lD.getChildren().add(leftDown);
        rU.getChildren().add(rightUp);
        rD.getChildren().add(rightDown);


        this.getChildren().addAll(leftUp, leftDown, rightUp, rightDown);
        this.getChildren().remove(this.getSwordImageView());


        TranslateTransition leftUpTransition = new TranslateTransition(Duration.millis(200));
        TranslateTransition leftDownTransition = new TranslateTransition(Duration.millis(200));
        TranslateTransition rightUpTransition = new TranslateTransition(Duration.millis(200));
        TranslateTransition rightDownTransition = new TranslateTransition(Duration.millis(200));

        leftUpTransition.setNode(leftUp);
        leftDownTransition.setNode(leftDown);
        rightUpTransition.setNode(rightUp);
        rightDownTransition.setNode(rightDown);

        leftUpTransition.setByX(-50);
        leftUpTransition.setByY(-50);

        leftDownTransition.setByX(-50);
        leftDownTransition.setByY(50);

        rightUpTransition.setByX(50);
        rightUpTransition.setByY(-50);

        rightDownTransition.setToX(50);
        rightDownTransition.setToY(50);


        ParallelTransition pt = new ParallelTransition(leftUpTransition, leftDownTransition, rightUpTransition, rightDownTransition);
        pt.play();

        pt.setOnFinished((e)->{


            this.setLayoutY(0);
            this.setLayoutX(0);
            this.setTranslateX(0);
            this.setTranslateY(0);

            this.getChildren().removeAll(leftUp, leftDown, rightUp, rightDown);
            this.getChildren().add(getSwordImageView());
            ow.getChildren().remove(this);
        });




    }



}
