package com.jdelza.view.characters;

import com.jdelza.utils.enums.Dimensions;
import com.jdelza.utils.enums.Directions;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

import java.util.Map;

/**
 * This class represents the graphics for a character in the game.
 * A character performs movements and can attack.
 */
public abstract class CharacterView extends Pane {

    //Dimensions
    private final int tileWidth = Dimensions.TILE_WIDTH.get();        //Character height
    private final int tileHeight = Dimensions.TILE_HEIGT.get();       //Character width

    //ImageView character image
    protected ImageView tileImageView;


    public CharacterView() {

        //Set max, min and pref size to maintain the standard size
        this.setPrefSize(tileWidth , tileHeight);
        this.setMaxSize(tileWidth, tileHeight);
        this.setMinSize(tileWidth,tileHeight);


        tileImageView = new ImageView();
        tileImageView.setFitWidth(getTileWidth());
        tileImageView.setFitHeight(getTileHeight());

    }


    //Get methods
    public int getTileWidth() {return tileWidth;}
    public int getTileHeight() {return tileHeight;}
    public ImageView getTileImageView() {return tileImageView;}


    /**
     * This method is used to create a character movement animation
     * @param direction character movement direction
     */
    public abstract void changeSprite(Directions direction);


    /**
     * Any characters depicted in any of the four directions
     * (up, down, right, left) can add their images to the image map using this method.
     * @param path image path
     * @param start starting index image
     * @param walkingImage Map<Directions, Image[]> that represents all movement images
     */
    protected void addImagesOfOrientedCharacters(String path, int start, Map<Directions, Image[]> walkingImage) {
        for (Directions dir : Directions.values()) {
            Image[] images = new Image[2];
            for (int i = 0; i < 2; i++) {
                images[i] = new Image(path + dir.name() + "_" + (start + i) + ".png");
            }
            walkingImage.put(dir, images);
        }
    }
}
