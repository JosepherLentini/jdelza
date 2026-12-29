package com.jdelza.model.world;

import com.jdelza.model.characters.Enemy;
import com.jdelza.model.enemies.Gorya;
import com.jdelza.model.enemies.Octorock;
import com.jdelza.model.entities.Coordinates;
import com.jdelza.model.entities.Position;
import com.jdelza.utils.enums.*;
import com.jdelza.utils.interfaces.Environment;

import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Random;

public class DungeonMap extends GameMap implements Environment {

    //Dungeon position
    private Position dungeonOverworldPosition;

    //Entry coordinates
    private Position entryPosition;

    //Exit coordinates
    private List<Position> exitPositions;

    //Dungeon level
    private Level dungeonLevel;


    public DungeonMap(Position dungeonOverworldPosition, Level dungeonLevel, Position entryPosition, List<Position> exitPositions) {

        this.dungeonOverworldPosition = dungeonOverworldPosition;
        this.dungeonLevel = dungeonLevel;
        this.entryPosition = entryPosition;
        this.exitPositions = exitPositions;

        //SET MAP HEIGHT AND WIDTH
        generateDungeonMap();

        for (int i = 0; i< super.map.length; i++){
            for (int j=0; j<super.map[0].length; j++){
                Coordinates zoneCoordinates = new Coordinates(j,i);
                super.map[i][j] = new Zone(zoneCoordinates);
            }
        }


       //


        setLogicMap();

        this.getZone(0,2).addEnemy(
                new Gorya(
                        new Position(new Coordinates(0,2), new Coordinates(2,2))

                ).setEnemyID()

        );

        setClosedDoor();
        addEnemies();

    }


    public Level getDungeonLevel() {
        return dungeonLevel;
    }


    private void generateDungeonMap(){
        switch (dungeonLevel){
            case FIRST, SECOND -> super.map = new Zone[3][3];
            case THIRD, FOURTH -> super.map = new Zone[4][3];
            case FIFTH, SIXTH -> super.map = new Zone[3][4];
            case SEVENTH, EIGHTH -> super.map = new Zone[4][4];
        }
    }

    @Override
    public Position getEntryPosition() {
        return this.entryPosition;
    }

    @Override
    public List<Position> getExitPosition() {
        return this.exitPositions;
    }

    @Override
    public Position getEnvironmentPosition() {
        return this.dungeonOverworldPosition;
    }

    @Override
    public EnvironmentType getEnvironmentType() {
        return EnvironmentType.DUNGEON;
    }

    @Override
    public Directions getExitDirection() {
        return Directions.DOWN;
    }

    @Override
    public void setLogicMap() {

        for (int y = 0; y < this.getMap().length; y++){
            for (int x = 0; x < this.getMap()[0].length; x++){

                //String path = "C:/Users/Giuseppe Lentini/OneDrive/Immagini/Zelda/dungeons/FIRST_LEVEL/FIRST_LEVEL_LOGIC_MAP_"+y+x+".txt";

                String path = "src/main/java/com/jdelza/model/model_game_constructions/dungeons/level_"
                        + this.dungeonLevel.getLevel()
                        + "/" +
                        this.dungeonLevel.name() +
                        "_LEVEL_LOGIC_MAP_" +y+x+".txt";

                try(BufferedReader br = Files.newBufferedReader(Paths.get(path))){

                    String currentLine = br.readLine();
                    int row = 0;

                    while (currentLine != null){

                        String[] line = currentLine.split("");

                        //System.out.println(Arrays.toString(line));
                        //System.out.println(row);
                        //logicMap[row]  = currentLine.split("");

                        for (int column = 0; column < line.length; column++){
                            //System.out.println(this.getMap()[y][x] + " | " + "(" + column + "," + row + ")");
                            //this.getMap()[y][x].getTile(new Coordinates(column, row));
                            this.getMap()[y][x].getTile(new Coordinates(column, row)).setWalkable(Objects.equals(line[column], "0"));

                        }

                        currentLine = br.readLine();
                        row++;

                    }

                } catch (Exception e) {
                    throw new RuntimeException(e);
                }



            }
        }

        //System.out.println(Arrays.deepToString(logicMap));

    }


    private void addClosedDoor(int x, int y){
        getZone(x, y).setClosedDoor(true);

        getZone(x, y).getTile(new Coordinates(7, 1)).setWalkable(false);
        getZone(x, y).getTile(new Coordinates(8, 1)).setWalkable(false);

        getZone(x, y).getTile(new Coordinates(7, 1)).setClosedDoor(true);
        getZone(x, y).getTile(new Coordinates(8, 1)).setClosedDoor(true);

        //getZone(x, y).setClosedDoor(true);
    }

    private void addZoneWithKey(int x, int y){
        getZone(x, y).setZoneWithKey(true);
    }


    public void setClosedDoor(){
        switch(dungeonLevel){
            case FIRST, SECOND -> {
                addZoneWithKey(0,2);
                addClosedDoor(1,2);
            }
            case THIRD -> {
                addZoneWithKey(1,3);
                addClosedDoor(1,3);
            }

            case FOURTH -> {
                addZoneWithKey(0,3);
                addClosedDoor(0,2);
            }

            case FIFTH -> {
                addZoneWithKey(0,1);
                addClosedDoor(1,2);
            }

            case SIXTH -> {
                addZoneWithKey(1,2);
                addClosedDoor(0,2);
            }

            case SEVENTH -> {
                addZoneWithKey(3,3);
                addClosedDoor(2,2);
            }

            case EIGHTH -> {
                addZoneWithKey(0,3);
                addClosedDoor(1,3);
            }

        }
    }


    public boolean hasClosedDoor(){
        /*
        return Arrays.stream(getMap()).flatMap(Arrays::stream).anyMatch(Zone::hasClosedDoor);

         */
        return Arrays.stream(getMap())
                .flatMap(Arrays::stream)
                .flatMap(zone -> Arrays.stream(zone.getZone()))
                .flatMap(Arrays::stream).anyMatch(Tile::isClosedDoor);
    }

    public Coordinates getClosedDoorCoordinates(){
        return Arrays.stream(getMap())
                .flatMap(Arrays::stream)
                .filter(zone -> {
                    return Arrays.stream(zone.getZone()).flatMap(tiles -> Arrays.stream(tiles)).anyMatch(tile -> tile.isClosedDoor());
                }).findFirst().get().getZoneMapPosition();
    }

    private void addEnemies(){
        for (int y = 0; y < this.getMap().length; y++) {
            for (int x = 0; x < this.getMap()[0].length; x++) {

                if (getZone(x,y).isZoneWithKey()){

                    dungeonEnemyMaker(new Coordinates(x,y));
                    dungeonEnemyMaker(new Coordinates(x,y));


                }else if(!(getEntryPosition().getZoneCoordinates().getY() == y && getEntryPosition().getZoneCoordinates().getX() == x)){
                    Random random = new Random();

                    int n = random.nextInt(3);

                    for (int i = 0; i < n; i++){
                        dungeonEnemyMaker(new Coordinates(x,y));
                    }
                }


            }
        }
    }


    private void dungeonEnemyMaker(Coordinates zoneCoordinates){
        Random random = new Random();

        int x = random.nextInt(Dimensions.ZONE_COLUMNS.get()-3)+2;
        int y = random.nextInt(Dimensions.ZONE_ROWS.get() -3)+2;

        Coordinates cellCoordinates = new Coordinates(x,y);

        while (!getZone(zoneCoordinates).getTile(cellCoordinates).isWalkable()){
            x = random.nextInt(Dimensions.ZONE_COLUMNS.get() -3)+2;
            y = random.nextInt(Dimensions.ZONE_ROWS.get() -3)+2;

            cellCoordinates = new Coordinates(x,y);

        }

        this.getZone(zoneCoordinates).addEnemy(
                new Gorya(
                        new Position(new Coordinates(zoneCoordinates.getX(),zoneCoordinates.getY()), cellCoordinates)

                ).setEnemyID()

        );



    }

    public void removeClosedDoor(Coordinates currentPLayerZone){
        Arrays.stream(getZone(currentPLayerZone).getZone())
                .flatMap(Arrays::stream)
                .filter(Tile::isClosedDoor)
                .forEach(tile -> {

                    tile.setClosedDoor(false);
                    tile.setWalkable(true);
        });

        getZone(currentPLayerZone).setZoneWithKey(false);

    }





}
