package com.jdelza.view.characters;

import com.jdelza.model.entities.Coordinates;
import com.jdelza.utils.enums.Directions;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class TektiteView extends EnemyView{

    private final Image[] walkingImage;


    public TektiteView(String enemyViewID) {
        super(enemyViewID);
        String path = "com/jdelza/view/assets/enemies/tektite/TEKTITE_0.png";
        //"file:///C:/Users/Giuseppe Lentini/OneDrive/Immagini/Zelda/tektite";


        this.walkingImage = new Image[2];
        for (int i = 0; i <2; i++) {
            Image tek = new Image("com/jdelza/view/assets/enemies/tektite/TEKTITE_" + i + ".png");

            walkingImage[i] = tek;
        };


        tileImageView = new ImageView();
        tileImageView.setImage(new Image(path));

        tileImageView.setFitWidth(super.getTileWidth());
        tileImageView.setFitHeight(super.getTileHeight());
        tileImageView.setSmooth(false);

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
