package com.jdelza.utils.interfaces;

import com.jdelza.utils.enums.EnvironmentType;

/**
 * This interface is an element that changes the environment
 */
public interface EnvironmentSwitcher {
    EnvironmentType getEnvironmentType();
}
