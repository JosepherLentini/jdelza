package com.jdelza.model.entities;

import java.util.Objects;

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
               position.getCellCoordinates().getX()
        );

        return new Position(
                clonedZoneCoordinates,
                clonedCellCoordinates
        );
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
