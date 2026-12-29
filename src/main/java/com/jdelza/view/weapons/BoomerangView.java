package com.jdelza.view.weapons;

import com.jdelza.utils.enums.Dimensions;
import javafx.animation.AnimationTimer;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/**
 * This class provides a graphical representation of a boomerang
 */
public class BoomerangView extends WeaponView{

    private ImageView boomerangImageView;
    private Image[] frameBoomerangImages;

    private AnimationTimer boomerangAnimation;

    /**
     * BoomerangView constructor
     * @param weaponID id
     */
    public BoomerangView(String weaponID) {

        super(weaponID);

        frameBoomerangImages = new Image[8];

        boomerangImageView = new ImageView();
        boomerangImageView.setFitHeight(Dimensions.TILE_HEIGT.get());
        boomerangImageView.setFitWidth(Dimensions.TILE_WIDTH.get());


        //Add frame images
        for (int i = 0; i< frameBoomerangImages.length ; i++){
            frameBoomerangImages[i] = new  Image("com/jdelza/view/assets/weapons/boomerang/BOOMERANG_"+(i+1)+".png");
        }


        this.boomerangAnimation =  new AnimationTimer() {

            long period = 100_000_000;
            long current = 0;

            int imageIndex = 0;

            @Override
            public void handle(long l) {

                if(l - current > period){
                    changeImage();
                    current = l;
                }
            }


            private void changeImage(){
                if(imageIndex >= frameBoomerangImages.length-1){
                    imageIndex = 0;
                }else{
                    imageIndex++;
                }

                boomerangImageView.setImage(frameBoomerangImages[imageIndex]);
            }

        };


        boomerangAnimation.start();

        this.getChildren().add(boomerangImageView);
    }

}
