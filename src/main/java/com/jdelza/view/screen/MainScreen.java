package com.jdelza.view.screen;
import com.jdelza.utils.enums.Dimensions;
import javafx.geometry.Pos;
import javafx.scene.layout.StackPane;

/**
 * This class acts as the main container for displaying screens
 */
public class MainScreen extends StackPane {


    public MainScreen() {

        int mainScreenHeight = Dimensions.RENDER_SCREEN_HEIGHT.get();
        int mainScreenWidth = Dimensions.RENDER_SCREEN_WIDTH.get();

        this.setPrefSize(mainScreenWidth, mainScreenHeight);
        this.setMinSize(mainScreenWidth, mainScreenHeight);
        this.setMaxSize(mainScreenWidth, mainScreenHeight);


        this.setAlignment(Pos.CENTER);

    }

}
