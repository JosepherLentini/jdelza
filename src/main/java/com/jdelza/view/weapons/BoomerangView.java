package com.jdelza.view.weapons;

import com.jdelza.utils.enums.Dimensions;
import com.jdelza.utils.enums.Directions;
import javafx.animation.AnimationTimer;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class BoomerangView extends WeaponView{

    private ImageView boomerangImageView;
    private Image[] frameBoomerangImages;

    private AnimationTimer boomerangAnimation;

    public BoomerangView(String weaponID) {

        super(weaponID);

        frameBoomerangImages = new Image[8];

        boomerangImageView = new ImageView();
        boomerangImageView.setFitHeight(Dimensions.TILE_HEIGT.get());
        boomerangImageView.setFitWidth(Dimensions.TILE_WIDTH.get());

        /*
                NEL MODEL QUESTA ARMA HA UNA CLASSE PROPRIA E POSSIEDE UN BOOLEAN "ANDATA/RITORNO" CHE DEFINISCE SE
                IL BOOMERANG è NELLA FASE DI ANDATA O NELLA FASE DI RITORNO.
                DURANTE LA FASE DI ANDATA I PASSI CHIAMATI CON IL CAMPO "RANGE" DELLA CLASSE MADRE "WEAPON"
                INCREMENTANO DA 1 (0 NO PERCHè ZERO INDICA LA FINE DEL CAMMINO DI OGNI ARMA) FINO A 10 O 11,
                APPENA ARRIVA A 10 O 11 QUINDI VERRA SETTATA LA FASE DI RITORNO CHE DECREMENTERA "RANGE" FINO A
                QUANDO NON ARRIVA A 0 E LI IN AUTOMATICO VERRA ELIMINATO TRAMITE FUNZIONE DEL GAMEMODEL

                ESEMPIO:
                public void moveWeapon(){

                    if(range = 11)setto il boolean alla fase di ritorno
                    else if (andata)range++         nella fase di andata incremento
                    else range--                    nella fase di ritorno decremento
                }
         */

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

    //Get methods
    public AnimationTimer getBoomerangAnimation() {
        return boomerangAnimation;
    }
}
