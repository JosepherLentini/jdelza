package com.jdelza.model.world;

import com.jdelza.model.entities.Coordinates;
import com.jdelza.model.entities.Position;
import com.jdelza.utils.enums.*;
import com.jdelza.utils.interfaces.Environment;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;

/**
 * This class represent the current logic view of the game
 */
public class WorldMap extends GameMap implements Environment {

    private Position entryPosition;


    /**
     * Constructor
     */
    public WorldMap() throws IOException {
        super();

        final int mapHeigt = Dimensions.MAP_ROWS.get();
        final int mapWidth = Dimensions.MAP_COLUMNS.get();

        super.map = new Zone[mapHeigt][mapWidth];

        for (int i = 0; i< mapHeigt; i++){
            for (int j=0; j<mapWidth; j++){
                Coordinates zoneCoordinates = new Coordinates(j,i);
                super.map[i][j] = new Zone(zoneCoordinates);
            }
        }

        setLogicMap();


    }

    //Set methods
    public void setMap(Zone[][] map) {
        this.map = map;
    }
    public void setEntryPosition(Position entryPosition) {this.entryPosition = entryPosition;}


    /**
     * This method adds a new environment to the map
     * @param environment new environment
     */
    public void addEnvironment(Environment environment){

        getZone(environment.getEnvironmentPosition().getZoneCoordinates())
                .getTile(environment.getEnvironmentPosition().getCellCoordinates())
                .setEnvironment(environment);
    }

    @Override
    public void setLogicMap(){
        String collisionPath = "src/main/java/com/jdelza/model/model_game_constructions/overworld_logic_map.csv";
        List<List<Integer>> logicMap = new ArrayList<>();

        try {

            Files.lines(Paths.get(collisionPath)).forEach(riga -> {
                String[] valori = riga.split(","); // Separa per VIRGOLA

                List<Integer> rig = Arrays.stream(valori).map(n -> Integer.parseInt(n.equals("0") ? "0" : "1")).collect(Collectors.toList());

                logicMap.add(rig);

            });
        } catch (IOException e) {
            e.printStackTrace();
        }


        for (int y = 0; y<8; y++) {
            for (int x = 0; x < 16; x++) {

                for (int i = y * 11; i < (y * 11) + 11; i++) {
                    for (int j = x * 16; j < (x * 16) + 16; j++) {

                        int localY = i % 11;
                        int localX = j % 16;
                        this.getMap()[y][x].getZone()[localY][localX].setWalkable(logicMap.get(i).get(j) == 0);


                    }


                }


            }

        }
    }


    @Override
    public Position getEntryPosition() {
        return this.entryPosition;
    }

    @Override
    public List<Position> getExitPosition() {
        return new ArrayList<>();
    }

    @Override
    public Position getEnvironmentPosition() {
        return null;
    }

    @Override
    public EnvironmentType getEnvironmentType() {
        return EnvironmentType.OVERWORLD;
    }


}
