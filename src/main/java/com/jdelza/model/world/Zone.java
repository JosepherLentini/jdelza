package com.jdelza.model.world;

import com.jdelza.model.characters.Enemy;
import com.jdelza.model.characters.Player;
import com.jdelza.model.entities.Coordinates;
import com.jdelza.model.items.Item;
import com.jdelza.model.weapons.Weapon;
import com.jdelza.utils.enums.Dimensions;
import com.jdelza.utils.enums.Directions;
import java.util.ArrayList;
import java.util.List;

/**
 * This class represents an area on the map
 */
public class Zone {

    private Tile[][] zone;

    //Enemies
    private List<Enemy> enemies;                 //Some zone contains enemies

    //Weapons
    private List<Weapon> weapons;

    //Zone position
    private Coordinates zoneMapPosition;        //Zone map coordinates

    private boolean zoneWithKey;

    public boolean closedDoor;

    /**
     * Zone constructor
     */
    public Zone(Coordinates zoneMapPosition) {

        this.zoneWithKey = false;
        this.closedDoor = false;

        //Standard and global zone dimensions
        int zoneRows = Dimensions.ZONE_ROWS.get();
        int zoneColumns = Dimensions.ZONE_COLUMNS.get();

        //Class fields inizialization
        this.zone = new Tile[zoneRows][zoneColumns];

        this.zoneMapPosition = zoneMapPosition;
        this.enemies = new ArrayList<>();
        this.weapons = new ArrayList<>();
        //this.environments = new ArrayList<>();

        for (int i = 0; i<zoneRows; i++){
            for (int j=0; j<zoneColumns; j++){
                zone[i][j] = new Tile(new Coordinates(j,i));
            }
        }

    }

    //Get methods
    public Tile[][] getZone() {
        return zone;
    }
    public List<Enemy> getEnemies() {return enemies;}
    public Tile getTile(Coordinates coordinates){
        return this.getZone()[coordinates.getY()][coordinates.getX()];
    }
    public List<Weapon> getWeapons() {return weapons;}
    public boolean isZoneWithKey() {return zoneWithKey;}
    public Coordinates getZoneMapPosition() {
        return zoneMapPosition;
    }


    //set methods
    public void setWeapons(List<Weapon> weapons) {
        this.weapons = weapons;
    }
    public void setZoneWithKey(boolean zoneWithKey) {this.zoneWithKey = zoneWithKey;}
    public void setClosedDoor(boolean closedDoor){this.closedDoor = closedDoor;}

    /**
     * This method allows to add an enemy
     * @param e     new enemy
     */
    public void addEnemy(Enemy e){this.enemies.add(e);}

    public Item itemInTheShopCell(Player player, Directions direction) {

        int newX = player.getPosition().getCellCoordinates().getX() + direction.getX();
        int newY = player.getPosition().getCellCoordinates().getY() + direction.getY();

        boolean isInBound = newX >= 0 && newX < Dimensions.ZONE_COLUMNS.get() && newY >= 0 && newY < Dimensions.ZONE_ROWS.get();

        if (isInBound) {
            return this.getTile(new Coordinates(newX, newY)).getItem();
        }

        return null;

    }

    /**
     * This method tells us whether an item is present on the same player cell
     * @param player current player
     * @return true if there is an item
     */
    public boolean thereAreItemsInPlayerCell(Player player){
        boolean isInBound = player.getPosition().getCellCoordinates().getX() >= 0 && player.getPosition().getCellCoordinates().getX() < Dimensions.ZONE_COLUMNS.get() &&
                player.getPosition().getCellCoordinates().getY() >= 0 && player.getPosition().getCellCoordinates().getY() < Dimensions.ZONE_ROWS.get();

        if (isInBound) {
            return !this.getTile(new Coordinates(player.getPosition().getCellCoordinates().getX(), player.getPosition()
                    .getCellCoordinates().getY()))
                    .getCellItems().isEmpty();
        }
        return false;
    }


    /**
     * This method tells us whether an object is within the boundaries of a zone
     * @param coordinates object coordinates
     * @return true if an object is within the border
     */
    public boolean isInsideBorders(Coordinates coordinates){
        return coordinates.getX() >= 0 && coordinates.getX() < getZone()[0].length
                && coordinates.getY() >= 0 && coordinates.getY() < getZone().length;
    }

    /**
     * This method tells us whether an object is at the edge of the area
     * @param coordinates object coordinates
     * @return true if an object is at the border
     */
    public boolean isAtBorders(Coordinates coordinates){
        return coordinates.getX() == 0 || coordinates.getX() == getZone()[0].length-1
         || coordinates.getY() == 0 || coordinates.getY() == getZone().length-1;
    }



    @Override
    public String toString(){
        return "Zone: "+ this.zoneMapPosition.getX() + "  " + this.zoneMapPosition.getY();
    }


}
