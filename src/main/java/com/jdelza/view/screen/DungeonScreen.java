package com.jdelza.view.screen;

import com.jdelza.utils.enums.Dimensions;
import com.jdelza.utils.enums.EnvironmentType;
import com.jdelza.utils.enums.Level;
import com.jdelza.utils.interfaces.EnvironmentSwitcher;
import com.jdelza.view.characters.PlayerView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class DungeonScreen extends Pane implements EnvironmentSwitcher {

    private Level dungeonLevel;
    private PlayerView playerView;


    ImageView closedDoor;
    public DungeonScreen(Level dungeonLevel, int YLength, int XLength) {
        this.dungeonLevel = dungeonLevel;
        this.playerView = playerView;
        this.closedDoor = new ImageView();

        //Set class sizes
        this.setPrefSize(Dimensions.MAP_WIDTH.get(), Dimensions.MAP_HEIGHT.get());
        this.setMinSize(Dimensions.MAP_WIDTH.get(), Dimensions.MAP_HEIGHT.get());
        this.setMaxSize(Dimensions.MAP_WIDTH.get(), Dimensions.MAP_HEIGHT.get());

        drawDungeon(dungeonLevel, YLength, XLength);

    }


    public void drawDungeon(Level level, int YLength, int XLength){


        for (int y = 0; y < YLength; y++){

            for (int x = 0; x<XLength; x++){

                //"C:/Users/Giuseppe Lentini/OneDrive/Immagini/Zelda/dungeons/FIRST_LEVEL/FIRST_0_0.png"
                //String path = "file:///C:/Users/Giuseppe Lentini/OneDrive/Immagini/Zelda/dungeons/"+ level.name()+"_LEVEL/";
                String path = "com/jdelza/view/assets/dungeons/level_" + level.getLevel()+ "/";

                                //com/jdelza/view/assets/dungeons/level_1/FIRST_0_0.png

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

    public void drawClosedDoor(Level dungeonLevel, int x, int y){
        closedDoor = new ImageView(new Image("com/jdelza/view/assets/dungeons/closed_door/" + dungeonLevel.name() + "_LEVEL_CLOSED_DOOR.png"));
        closedDoor.setFitHeight(Dimensions.TILE_HEIGT.get());
        closedDoor.setFitWidth(Dimensions.TILE_WIDTH.get()*3);

        closedDoor.setTranslateY(Dimensions.TILE_HEIGT.get()*(Dimensions.ZONE_ROWS.get()*y)  +  Dimensions.TILE_HEIGT.get());
        closedDoor.setTranslateX(Dimensions.TILE_WIDTH.get()*Dimensions.ZONE_COLUMNS.get()*x + Dimensions.TILE_WIDTH.get()*(6.5));

        this.getChildren().add(closedDoor);
    }


    public void removeClosedDoor(){
        this.getChildren().remove(this.closedDoor);
    }


    @Override
    public EnvironmentType getEnvironmentType() {
        return EnvironmentType.DUNGEON;
    }
}
