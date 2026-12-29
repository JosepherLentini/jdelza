package com.jdelza.view.overworld;

import com.jdelza.utils.enums.Dimensions;
import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;


/**
 * This class represents an array of arrays containing all the overworld images
 */
public class OverworldMap {

    private ImageView[][] overworldMap;

    private final double larghezzaMappa = Dimensions.MAP_WIDTH.get();
    private final double altezzaMappa = Dimensions.MAP_HEIGHT.get();

    public OverworldMap(){
        this.overworldMap = new ImageView[8][16];

        for (int i = 0; i < 8; i++){
            for (int j = 0; j < 16; j++){
                String path = "com/jdelza/view/assets/overworld/row-"+ (i+1) + "-column-" + (j+1) + ".png";

                Image zona = new Image(path);

                ImageView vistaZona = new ImageView(zona);

                vistaZona.setViewport(new Rectangle2D(1, 1, 256, 176));

                vistaZona.setFitWidth(larghezzaMappa);
                vistaZona.setFitHeight(altezzaMappa);
                vistaZona.setSmooth(false);

                this.overworldMap[i][j] = vistaZona;

            }
        }


    }

    //Get method
    public ImageView[][] getOverworldMap() {return overworldMap;}
}
