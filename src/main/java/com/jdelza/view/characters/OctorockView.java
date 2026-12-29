package com.jdelza.view.characters;

import com.jdelza.utils.enums.Directions;
import javafx.scene.image.Image;
import java.util.HashMap;
import java.util.Map;

/**
 * This class represents the Octorock enemy graphics.
 */
public class OctorockView extends EnemyView{

    private final Map<Directions, Image[]> walkingImage = new HashMap<>();

    /**
     * OctorockView constructor
     * @param enemyViewID enemy id
     */
    public OctorockView(String enemyViewID) {
        super(enemyViewID);

        addImagesOfOrientedCharacters("com/jdelza/view/assets/enemies/oktorock/OKTOROCK_BLUE_", 0, walkingImage);


        String path = "com/jdelza/view/assets/enemies/oktorock/OKTOROCK_BLUE_" + enemyDirection.name() +"_0.png";

        tileImageView.setImage(new Image(path));
        this.getChildren().add(tileImageView);

    }

    @Override
    public void changeSprite(Directions direction){

        if(frame) tileImageView.setImage(walkingImage.get(direction)[0]);
        else tileImageView.setImage(walkingImage.get(direction)[1]);

        frame = !frame;

    }


}
