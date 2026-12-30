package com.jdelza.utils.enums;

/**
 * Gameplay directions
 */
public enum Directions {
    UP(0,-1), RIGHT(1,0), DOWN(0,1), LEFT(-1,0);

    final int x;
    final int y;
    Directions(int x, int y) {
        this.x = x;
        this.y = y;
    }

    //Get methods
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    /**
     * This method returns the opposite direction based on the current direction
     * @param direction current direction
     * @return opposite direction
     */
    public static Directions getOpposite(Directions direction){
        switch (direction){
            case UP -> {return DOWN;}
            case DOWN -> {return UP;}
            case LEFT -> {return RIGHT;}
            case RIGHT -> {return LEFT;}
            default -> throw new IllegalStateException("Unexpected value: " + direction);
        }
    }

}
