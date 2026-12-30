package com.jdelza.model.world;

import com.jdelza.model.characters.Player;
import com.jdelza.model.entities.Coordinates;
import com.jdelza.model.entities.Position;
import com.jdelza.model.items.Item;
import com.jdelza.model.items.Rupie;
import com.jdelza.utils.enums.*;
import com.jdelza.utils.interfaces.Environment;

/**
 * This class represents a typical map in the game
 */
public abstract class GameMap {

    protected Zone[][] map;
    private boolean zoneChanging = false;


    public GameMap() {

    }

    //Get methods
    public Zone[][] getMap() {
        return map;
    }

    /**
     * Return map zone by coordinates
     * @param coordinates input coordinates
     * @return zone
     */
    public Zone getZone(Coordinates coordinates){return map[coordinates.getY()][coordinates.getX()];}

    /**
     * Get map zone using integers which define that zone coordinates
     * @param x coordinate x (width)
     * @param y coordinate y (height)
     * @return zone
     */
    public Zone getZone(int x, int y){

        if(x < map[0].length && y < map.length){
            return map[y][x];
        }

        return null;
    }

    /**
     * @return true if zoneCHanging variable is set to true, else it will return false.
     */
    public boolean isZoneChanging() {
        return zoneChanging;
    }

    /**
     * Get map height
     * @return map columns
     */
    public int getMapRows(){
        return map.length;
    }

    /**
     * Get map width
     * @return map rows
     */
    public int getMapColumns(){
        return map[0].length;
    }

    //Set methods
    /**
     * Set zoneChanging variable in to a specific boolean
     * @param zoneChanging boolean
     */
    public void setZoneChanging(boolean zoneChanging) {
        this.zoneChanging = zoneChanging;
    }

    //Abstract methods
    public abstract void setLogicMap();



    /**
     * This function is used to check whether the player is at the border of the zone.
     * @param direction player current direction
     * @return should player change zone? (true, false)
     */
    public boolean shouldPlayerChangeZone(Directions direction, Player player){
        //top border
        return player.getPosition().getCellCoordinates().getY() == 0 && direction == Directions.UP ||
                //left border
                player.getPosition().getCellCoordinates().getX() == 0 && direction == Directions.LEFT ||
                //bottom border
                player.getPosition().getCellCoordinates().getY() == Dimensions.ZONE_ROWS.get()-1 && direction == Directions.DOWN ||
                //right border
                player.getPosition().getCellCoordinates().getX() == Dimensions.ZONE_COLUMNS.get()-1 && direction == Directions.RIGHT;

    }


    /**
     * This method determines whether you need to change areas within a dungeon
     * @param direction typed direction
     * @param player current player
     * @return true if player should change dungeon zone
     */
    public boolean shouldPlayerChangeDungeonZone(Directions direction, Player player){

        //top border
        boolean border =  (player.getPosition().getCellCoordinates().getY() == 1 && direction == Directions.UP ||
                //left border
                player.getPosition().getCellCoordinates().getX() == 1 && direction == Directions.LEFT ||
                //bottom border
                player.getPosition().getCellCoordinates().getY() == Dimensions.ZONE_ROWS.get()-2 && direction == Directions.DOWN ||
                //right border
                player.getPosition().getCellCoordinates().getX() == Dimensions.ZONE_COLUMNS.get()-2 && direction == Directions.RIGHT);

        int nextCurrentMapX = player.getPosition().getZoneCoordinates().getX() + direction.getX();
        int nextCurrentMapY = player.getPosition().getZoneCoordinates().getY() + direction.getY();

        boolean inBound = nextCurrentMapX >= 0 && nextCurrentMapX < getMap()[0].length && nextCurrentMapY >=0 && nextCurrentMapY < getMap().length;

        if (this instanceof Environment env){
            return inBound && border && env.getEnvironmentType() == EnvironmentType.DUNGEON;
        }

        return false;
    }

    /**
     * This method determines whether the player should return to the overworld
     * if the current coordinates correspond to an exit from the current environment
     * @param player current player
     * @return true if player should return to overworld
     */
    public boolean hasPlayerShouldReturnToOverworld(Player player){

        if(this instanceof Environment env){
            boolean isExit = env.getExitPosition().stream().anyMatch(p-> p.equals(new Position(player.getPosition().getZoneCoordinates(), player.getPosition().getCellCoordinates())));
            return isExit &&  player.getDirection() == Directions.DOWN;
        }

        return false;
    }

    /**
     * This method returns an environment, if present, in the box indicated below by the player’s direction
     * @param player current player
     * @param direction player direction
     * @return environment on the next cell
     */
    public Environment getEnvironment(Player player, Directions direction){

        int newX = player.getPosition().getCellCoordinates().getX()+direction.getX();
        int newY = player.getPosition().getCellCoordinates().getY()+direction.getY();

        if (newX >= 0 && newX < Dimensions.ZONE_COLUMNS.get() && newY >= 0 && newY < Dimensions.ZONE_ROWS.get()){
            return this.getZone(player.getPosition().getZoneCoordinates()).getTile(new Coordinates(newX, newY)).getEnvironment();

        }

        return null;

    }


    /**
    * This function is used to indicate if player is at the border of the map
    * @param direction current player direction
    * @return true if player is at the border of the map
    */
    public boolean isPlayerAtTheBorderOfTheMap(Directions direction, Player player){

            boolean up    = direction == Directions.UP && player.getPosition().getCellCoordinates().getY() == 0 && player.getPosition().getZoneCoordinates().getY()-1 <= 0;
            boolean down  = direction == Directions.DOWN && player.getPosition().getCellCoordinates().getY() == Dimensions.ZONE_ROWS.get()-1 && player.getPosition().getZoneCoordinates().getY()+1 >= getMap().length;
            boolean left  = direction == Directions.LEFT && player.getPosition().getCellCoordinates().getX() == 0 &&  player.getPosition().getZoneCoordinates().getX()-1 <= 0;
            boolean right = direction == Directions.RIGHT && player.getPosition().getCellCoordinates().getX() == Dimensions.ZONE_COLUMNS.get()-1 && player.getPosition().getZoneCoordinates().getX()+1 >= getMap()[0].length;

            return up || down || left || right;

    }


    /**
     * This method adds an item to the list in a cell
     */
    public void addItemToACell(Position position, Item item){
        getZone(position.getZoneCoordinates())
                .getTile(position.getCellCoordinates()).getCellItems().add(item);
    }






}
