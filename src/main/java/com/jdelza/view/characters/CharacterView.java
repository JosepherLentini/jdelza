package com.jdelza.view.characters;

import com.jdelza.utils.enums.Dimensions;
import javafx.animation.AnimationTimer;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

import javax.lang.model.element.AnnotationMirror;

public abstract class CharacterView extends Pane {

    //Dimensions
    private final int tileWidth = Dimensions.TILE_WIDTH.get();        //Character height
    private final int tileHeight = Dimensions.TILE_HEIGT.get();       //Character width

    //ImageView character image
    protected ImageView tileImageView;

    //Animations
    private AnimationTimer deathAnimation;

    public CharacterView() {

        //Set max, min and pref size to maintain the standard size
        this.setPrefSize(tileWidth , tileHeight);
        this.setMaxSize(tileWidth, tileHeight);
        this.setMinSize(tileWidth,tileHeight);
        /*
        this.setStyle(
                "-fx-border-color: yellow; " +
                        "-fx-border-style: solid; " +
                        "-fx-border-width: 3px; "
        );

         */

        tileImageView = new ImageView();
        tileImageView.setFitWidth(getTileWidth());
        tileImageView.setFitHeight(getTileHeight());

    }


    //Get methods
    public int getTileWidth() {return tileWidth;}
    public int getTileHeight() {return tileHeight;}
    public ImageView getTileImageView() {return tileImageView;}
}
