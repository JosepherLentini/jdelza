package com.jdelza.view.overworld;


import com.jdelza.model.entities.Position;
import com.jdelza.utils.enums.Dimensions;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

/**
 * This class represents the graphics for the entire overworld map
 */
public class Overworld extends Pane {

    private final double larghezzaMappa = Dimensions.MAP_WIDTH.get();
    private final double altezzaMappa = Dimensions.MAP_HEIGHT.get();

    public Overworld(){


        OverworldMap m = new OverworldMap();
        ImageView[][] t = m.getOverworldMap();

        for (int i = 0; i< t.length; i++){
            for (int j = 0; j< t[0].length; j++){

                t[i][j].setLayoutY(i*4);
                t[i][j].setLayoutY(i*Dimensions.MAP_HEIGHT.get());
                t[i][j].setLayoutX(j*Dimensions.MAP_WIDTH.get());
                this.getChildren().add(t[i][j]);
            }
        }


        this.setPrefSize(larghezzaMappa, altezzaMappa);


        this.setMinSize(this.larghezzaMappa, this.altezzaMappa);
        this.setMaxSize(this.larghezzaMappa, this.altezzaMappa);


    }

    /**
     * This method is used to move the overworld map in order to change the view of a particular area
     * @param position Position indicating the area to be displayed
     */
    public void changeOverWorldPosition(Position position){
        int x = position.getZoneCoordinates().getX();
        int y = position.getZoneCoordinates().getY();

        this.setTranslateX(-x * Dimensions.MAP_WIDTH.get());
        this.setTranslateY(-y * Dimensions.MAP_HEIGHT.get());
    }




}
