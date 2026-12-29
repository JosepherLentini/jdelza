package com.jdelza.view.weapons;

/**
 * This class provides a graphical representation of a weapon
 */

import javafx.scene.layout.Pane;

public abstract class WeaponView extends Pane {

    private String weaponID;

    public WeaponView(String weaponID) {
        this.weaponID = weaponID;

    }

    //Get methods
    public String getWeaponID() {return weaponID;}


}
