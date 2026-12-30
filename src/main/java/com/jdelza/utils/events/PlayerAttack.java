package com.jdelza.utils.events;

import com.jdelza.model.weapons.Weapon;
import com.jdelza.utils.enums.Directions;
import com.jdelza.utils.enums.GameStatus;

/**
 * This class is used when the player attacks.
 * It is an event class used primarily to pass data via the observer-observable pattern
 * in order to display graphical effects on screen.
 */
public class PlayerAttack {

    private Directions attackDirection;
    private boolean throwWeapon;
    private GameStatus status;

    private Weapon playerWeapon;

    public PlayerAttack(Weapon playerWeapon , boolean throwWeapon, GameStatus status /* Coordinates swordCoordinates*/) {
        this.attackDirection = playerWeapon.getWeaponDirection();
        this.throwWeapon = throwWeapon;
        this.status = status;
        this.playerWeapon = playerWeapon;
    }

    public Directions getAttackDirection() {
        return attackDirection;
    }

    public boolean isThrowWeapon() {
        return throwWeapon;
    }

    public Weapon getPlayerWeapon() {
        return playerWeapon;
    }
}
