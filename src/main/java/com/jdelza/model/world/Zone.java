package com.jdelza.model.world;

import com.jdelza.model.characters.Enemy;
import com.jdelza.model.characters.Player;
import com.jdelza.model.entities.Coordinates;
import com.jdelza.model.entities.Position;
import com.jdelza.model.items.Item;
import com.jdelza.model.weapons.Weapon;
import com.jdelza.utils.enums.Dimensions;
import com.jdelza.utils.enums.Directions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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
    //public List<Environment> getEnvironments() {return environments;}
    public boolean isZoneWithKey() {return zoneWithKey;}
    public Coordinates getZoneMapPosition() {
        return zoneMapPosition;
    }
    public boolean hasClosedDoor() {return closedDoor;}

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
            //return this.getTile(new Coordinates(newX, newY)).getCellItems().getFirst();
        }

        return null;

    }
    /*
    public Item itemInTheSamePlayerCell(Player player){

        boolean isInBound = player.getPosition().getCellCoordinates().getX() >= 0 && player.getPosition().getCellCoordinates().getX() < Dimensions.ZONE_COLUMNS.get() &&
                player.getPosition().getCellCoordinates().getY() >= 0 && player.getPosition().getCellCoordinates().getY() < Dimensions.ZONE_ROWS.get();

        if (isInBound) {
            return this.getTile(new Coordinates(player.getPosition().getCellCoordinates().getX(), player.getPosition().getCellCoordinates().getY())).getItem();
        }

        return null;
    }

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

    /*
    public void removeItem(Player player){

        boolean isInBound = player.getPosition().getCellCoordinates().getX() >= 0 && player.getPosition().getCellCoordinates().getX() < Dimensions.ZONE_COLUMNS.get() &&
                player.getPosition().getCellCoordinates().getY() >= 0 && player.getPosition().getCellCoordinates().getY() < Dimensions.ZONE_ROWS.get();


        if (isInBound) {

            Item itemInTheNextCell = this.getTile(new Coordinates(player.getPosition().getCellCoordinates().getX(),player.getPosition().getCellCoordinates().getY())).getItem();

            Arrays.stream(this.getZone()).flatMap(Arrays::stream).forEach(t-> {
                if(itemInTheNextCell != null && t.getItem() != null){

                    if(t.getItem().equals(itemInTheNextCell)){

                        t.setItem(null);
                    }

                }
            });


        }
    }

     */

    /**
     * This function allows to add new environment to the list of environments
     * @param environment new environment to insert
     */
    //public void addEnvironment(Environment environment){environments.add(environment);}

    /**
     * Methods to add or set a Tile objent placed in y, coordinates in to the zone
     * @param tile
     * @param y
     * @param x
     */
    public void addTile(Tile tile, int y, int x){
        zone[y][x] = tile;
    }

    /**
     * This method allow to add new weapon in the zone
     * @param newWeapon
     */
    public void addWeapon(Weapon newWeapon){
        this.weapons.add(newWeapon);
    }


    public int countWalkableCell(){
        return Arrays.stream(getZone())
                .flatMap(Arrays::stream)
                .map(t-> t.isWalkable() ? 1:0).reduce(Integer::sum).get();
    }

    /**
     * This method allow to remove a weapon
     * @param weapon
     */
    public void removeWeapon(Weapon weapon){
        this.weapons.remove(weapon);
    }


    public boolean isIsideBorders(int x, int y){
        return x >= 0 && x < getZone()[0].length
                && y >= 0 && y< getZone().length;
    }

    public boolean isInsideBorders(Coordinates coordinates){
        return coordinates.getX() >= 0 && coordinates.getX() < getZone()[0].length
                && coordinates.getY() >= 0 && coordinates.getY() < getZone().length;
    }


    public boolean isAtBorders(Coordinates coordinates){
        return coordinates.getX() == 0 || coordinates.getX() == getZone()[0].length-1
         || coordinates.getY() == 0 || coordinates.getY() == getZone().length-1;
    }



    @Override
    public String toString(){
        return "Zone: "+ this.zoneMapPosition.getX() + "  " + this.zoneMapPosition.getY();
    }


}
