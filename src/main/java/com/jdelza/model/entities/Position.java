package com.jdelza.model.entities;

import com.jdelza.model.world.Zone;
import com.jdelza.utils.enums.Dimensions;

import java.util.Objects;
import java.util.Random;

/**
 * Position represent the position in the map
 * the position is indicated by zone coordinates and cell coordinates
 * Neither the zone coordinate alone nor the cell coordinate alone is sufficient:
 * every object on the map is located in a zone and, within that zone, in a cell.
 * Both are therefore required.
 */
public class Position {

    private Coordinates zoneCoordinates;
    private Coordinates cellCoordinates;

    /**
     * Position constructor
     * @param zoneCoordinates coordinate that locates the zone
     * @param cellCoordinates coordinate that identifies a cell in a zone
     */
    public Position(Coordinates zoneCoordinates, Coordinates cellCoordinates) {
        this.zoneCoordinates = zoneCoordinates;
        this.cellCoordinates = cellCoordinates;
    }

    //Get methods
    public Coordinates getZoneCoordinates() {
        return zoneCoordinates;
    }
    public Coordinates getCellCoordinates() {
        return cellCoordinates;
    }

    //Set methods
    public void setZoneCoordinates(Coordinates zoneCoordinates) {this.zoneCoordinates = zoneCoordinates;}
    public void setCellCoordinates(Coordinates cellCoordinates) {this.cellCoordinates = cellCoordinates;}

    /**
     * This function is used for return new instance of another object position
     * @param position old position
     * @return cloned position
     */
    public static Position clonePosition(Position position){

        Coordinates clonedZoneCoordinates = new Coordinates(
               position.getZoneCoordinates().getX(),
               position.getZoneCoordinates().getY()
        );
        Coordinates clonedCellCoordinates = new Coordinates(
               position.getCellCoordinates().getX(),
               position.getCellCoordinates().getY()
        );

        return new Position(
                clonedZoneCoordinates,
                clonedCellCoordinates
        );
    }

    /**
     * This method creates a new random position based on the area provided as input.
     * The edges of the map are excluded.
     * @param currentZone the area where you want to obtain the position
     * @return new random position
     */
    public static Position getRandomWalkablePositionByZone(Zone currentZone){

            Random random = new Random();

            int x = random.nextInt(Dimensions.ZONE_COLUMNS.get()-3)+2;
            int y = random.nextInt(Dimensions.ZONE_ROWS.get() -3)+2;

            Coordinates cellCoordinates = new Coordinates(x,y);

            while (!currentZone.getTile(cellCoordinates).isWalkable()) {
                x = random.nextInt(Dimensions.ZONE_COLUMNS.get() - 2) + 1;
                y = random.nextInt(Dimensions.ZONE_ROWS.get() - 2) + 1;

                cellCoordinates = new Coordinates(x, y);
            }

            return new Position(currentZone.getZoneMapPosition(), cellCoordinates);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Position position = (Position) o;
        return Objects.equals(zoneCoordinates, position.zoneCoordinates) && Objects.equals(cellCoordinates, position.cellCoordinates);
    }

    @Override
    public int hashCode() {
        return Objects.hash(zoneCoordinates, cellCoordinates);
    }

    @Override
    public String toString(){
        return getZoneCoordinates().toString() + " | " + getCellCoordinates().toString();
    }
}
