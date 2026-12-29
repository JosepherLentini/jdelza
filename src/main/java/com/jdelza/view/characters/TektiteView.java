package com.jdelza.view.characters;

import com.jdelza.utils.enums.Directions;
import javafx.scene.image.Image;

/**
 * This class represents the Tektite enemy graphics.
 */
public class TektiteView extends EnemyView{

    private final Image[] walkingImage;

    /**
     * Tektite constructor
     * @param enemyViewID
     */
    public TektiteView(String enemyViewID) {
        super(enemyViewID);
        String path = "com/jdelza/view/assets/enemies/tektite/TEKTITE_0.png";

        this.walkingImage = new Image[2];

        for (int i = 0; i <2; i++) {
            Image tek = new Image("com/jdelza/view/assets/enemies/tektite/TEKTITE_" + i + ".png");

            walkingImage[i] = tek;
        };

        tileImageView.setImage(new Image(path));
        this.getChildren().add(tileImageView);
    }


    @Override
    public void changeSprite(Directions direction){
            if(frame){
                tileImageView.setImage(walkingImage[0]);
            } else{
                tileImageView.setImage(walkingImage[1]);
            }
            frame = !frame;
    }


}
