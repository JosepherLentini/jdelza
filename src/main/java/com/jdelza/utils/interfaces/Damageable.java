package com.jdelza.utils.interfaces;


import com.jdelza.utils.enums.DamageType;

/**
 * This interface is a component that may be damaged
 */
public interface Damageable {
    void takeDamage(DamageType damageType);

}
