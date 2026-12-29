package com.jdelza.view.screen;

import com.jdelza.utils.enums.Dimensions;
import com.jdelza.utils.enums.EnvironmentType;
import com.jdelza.utils.enums.Level;
import com.jdelza.utils.interfaces.EnvironmentSwitcher;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;


/**
 * This class represents the graphics for the dungeon specified in the constructor.
 */
public class DungeonScreen extends Pane implements EnvironmentSwitcher {

    private ImageView closedDoor;

    /**
     * DungeonScreen constructor
     * @param dungeonLevel level
     * @param YLength dungeon height
     * @param XLength dungeon width
     */
    public DungeonScreen(Level dungeonLevel, int YLength, int XLength) {

        this.closedDoor = new ImageView();

        //Set class sizes
        this.setPrefSize(Dimensions.MAP_WIDTH.get(), Dimensions.MAP_HEIGHT.get());
        this.setMinSize(Dimensions.MAP_WIDTH.get(), Dimensions.MAP_HEIGHT.get());
        this.setMaxSize(Dimensions.MAP_WIDTH.get(), Dimensions.MAP_HEIGHT.get());

        drawDungeon(dungeonLevel, YLength, XLength);

    }

    /**
     * This method uses a swerve to draw the appropriate dungeon based on the level
     * @param level level
     * @param YLength dungeon height
     * @param XLength dungeon width
     */
    public void drawDungeon(Level level, int YLength, int XLength){


        for (int y = 0; y < YLength; y++){

            for (int x = 0; x<XLength; x++){


                String path = "com/jdelza/view/assets/dungeons/level_" + level.getLevel()+ "/";

                Pane dungeonZone = new Pane();
                dungeonZone.setMinSize(Dimensions.MAP_WIDTH.get(), Dimensions.MAP_HEIGHT.get());
                dungeonZone.setMaxSize(Dimensions.MAP_WIDTH.get(), Dimensions.MAP_HEIGHT.get());


                ImageView dungeonImw = new ImageView(new Image(path+level.name()+"_"+ y +"_"+x+".png"));
                dungeonImw.setFitHeight(Dimensions.MAP_HEIGHT.get());
                dungeonImw.setFitWidth(Dimensions.MAP_WIDTH.get());
                dungeonImw.setSmooth(false);



                dungeonImw.setLayoutY(y*Dimensions.MAP_HEIGHT.get());
                dungeonImw.setLayoutX(x*Dimensions.MAP_WIDTH.get());


                this.getChildren().add(dungeonImw);



            }
        }

    }

    /**
     * This method draws the closed door of the dungeon on the screen
     * @param dungeonLevel level
     * @param x Position on the x-axis expressed in pixels
     * @param y Position on the y-axis expressed in pixels
     */
    public void drawClosedDoor(Level dungeonLevel, int x, int y){
        closedDoor = new ImageView(new Image("com/jdelza/view/assets/dungeons/closed_door/" + dungeonLevel.name() + "_LEVEL_CLOSED_DOOR.png"));
        closedDoor.setFitHeight(Dimensions.TILE_HEIGT.get());
        closedDoor.setFitWidth(Dimensions.TILE_WIDTH.get()*3);

        closedDoor.setTranslateY(Dimensions.TILE_HEIGT.get()*(Dimensions.ZONE_ROWS.get()*y)  +  Dimensions.TILE_HEIGT.get());
        closedDoor.setTranslateX(Dimensions.TILE_WIDTH.get()*Dimensions.ZONE_COLUMNS.get()*x + Dimensions.TILE_WIDTH.get()*(6.5));

        this.getChildren().add(closedDoor);
    }

    /**
     * This method is used to hide the door from view
     */
    public void removeClosedDoor(){
        this.getChildren().remove(this.closedDoor);
    }


    @Override
    public EnvironmentType getEnvironmentType() {
        return EnvironmentType.DUNGEON;
    }
}
