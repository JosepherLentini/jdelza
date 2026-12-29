package com.jdelza.view.characters;

import com.jdelza.utils.enums.Directions;
import javafx.scene.image.Image;
import java.util.HashMap;
import java.util.Map;

/**
 * This class represents the Gorya enemy graphics.
 */
public class GoryaView extends EnemyView{

    private Map<Directions, Image[]> walkingImage = new HashMap<>();

    /**
     * GoryaVIew constructor
     * @param enemyViewID enemy id
     */
    public GoryaView(String enemyViewID) {

        super(enemyViewID);

        addImagesOfOrientedCharacters("com/jdelza/view/assets/enemies/gorya/GORYA_", 1, walkingImage);

        tileImageView.setImage(new Image("com/jdelza/view/assets/enemies/gorya/GORYA_DOWN_1.png"));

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
