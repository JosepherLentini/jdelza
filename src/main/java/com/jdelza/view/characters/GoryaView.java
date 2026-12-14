package com.jdelza.view.characters;

import com.jdelza.utils.enums.Directions;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.HashMap;
import java.util.Map;

public class GoryaView extends EnemyView{

    private Map<Directions, Image[]> walkingImage = new HashMap<>();


    public GoryaView(String enemyViewID) {
        super(enemyViewID);


        for (Directions dir : Directions.values()) {


            String path = "com/jdelza/view/assets/enemies/gorya/GORYA_";
            //"file:///"C:/Users/Giuseppe Lentini/OneDrive/Immagini/Zelda/oktorok/OKTOROCK_BLUE_DOWN_0.png";
            Image[] images = new Image[2];

            for (int k = 0; k < 2; k++) {
                int i = k+1;
                images[k] = new Image(path + dir.name()+ "_" + i + ".png");
               // images[k] = new Image("com/jdelza/view/assets/enemies/gorya/GORYA_DOWN_1.png");
            }

            walkingImage.put(dir, images);

        }

        tileImageView = new ImageView();
        tileImageView.setFitWidth(super.getTileWidth());
        tileImageView.setFitHeight(super.getTileHeight());
        tileImageView.setImage(new Image("com/jdelza/view/assets/enemies/gorya/GORYA_DOWN_1.png"));


        tileImageView.setSmooth(false);

        this.getChildren().add(tileImageView);



    }

    @Override
    public void changeSprite(Directions direction) {

        if(frame)
            tileImageView.setImage(walkingImage.get(direction)[0]);
        else
            tileImageView.setImage(walkingImage.get(direction)[1]);

        frame = !frame;


    }
}
