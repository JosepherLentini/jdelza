package com.jdelza.model.world;

import com.jdelza.model.characters.Enemy;
import com.jdelza.model.enemies.Gorya;
import com.jdelza.model.enemies.Octorock;
import com.jdelza.model.enemies.Tektite;
import com.jdelza.model.entities.Coordinates;
import com.jdelza.model.entities.Position;
import com.jdelza.model.items.Life;
import com.jdelza.model.items.Sword;
import com.jdelza.utils.enums.*;
import com.jdelza.utils.interfaces.Environment;

import java.io.BufferedReader;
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
    private Position exitPosition;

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



        this.getZone(new Coordinates(6, 6)).addEnemy(
                new Octorock(new Position(new Coordinates(6, 6), new Coordinates(10, 6))).setEnemyID("1"));




        /*

                this.getZone(new Coordinates(6, 6)).addEnemy(
                new Octorock(
                        new Position(new Coordinates(6, 6), new Coordinates(8, 8))
                ).setEnemyID("8")
        );

           this.getZone(new Coordinates(6, 6)).addEnemy(
                new Octorock(
                        new Position(new Coordinates(6, 6), new Coordinates(6, 6))
                ).setEnemyID("0")
        );
 */

        this.getZone(new Coordinates(6, 7)).addEnemy(
                new Octorock(new Position(new Coordinates(6, 7), new Coordinates(3, 4))).setEnemyID()

        );



        this.getZone(new Coordinates(8, 7)).addEnemy(
                new Gorya(new Position(new Coordinates(8,7), new Coordinates(7,7))).setEnemyID()
        );

        //createEnemiesFromFile().stream().forEach(e-> this.getZone(e.getEnemyMapCoordinates()).addEnemy(e));



        addEnvironment(
                new ShopMap(
                        new Position(new Coordinates(7,7), new Coordinates(4,1)),
                        NPCType.OLD_MAN,
                        new Sword(new Position(new Coordinates(0,0), new Coordinates(7,5))


                ))
        );

        addEnvironment(
                new ShopMap(
                        new Position(new Coordinates(5,7), new Coordinates(2,1)),
                        NPCType.MERCHANT,
                        new Life(new Position(new Coordinates(0,0), new Coordinates(7,5))

                ))
        );


        addEnvironment(
                new ShopMap(new Position(new Coordinates(6,6), new Coordinates(7,1)),
                        NPCType.MERCHANT,
                        new Life(new Position(new Coordinates(0,0), new Coordinates(7,5))
                ))
        );


        //dungeon
        addEnvironment(
                new DungeonMap(
                        new Position(new Coordinates(7,3), new Coordinates(7, 4)),
                        Level.FIRST,
                        new Position(new Coordinates(1,2), new Coordinates(7, 9)),
                        new ArrayList<>(List.of(
                                new Position(new Coordinates(1, 2), new Coordinates(7, 9)),
                                new Position(new Coordinates(1, 2), new Coordinates(8, 9))
                        ))
                )

        );



        addEnvironment(
                new DungeonMap(
                        new Position(new Coordinates(12,3), new Coordinates(7, 4)),
                        Level.SECOND,
                        new Position(new Coordinates(1,2), new Coordinates(7, 9)),
                        new ArrayList<>(List.of(
                                new Position(new Coordinates(1, 2), new Coordinates(7, 9)),
                                new Position(new Coordinates(1, 2), new Coordinates(8, 9))
                        ))
                )

        );

        /*
        addEnvironment(
                new DungeonMap(
                        new Position(new Coordinates(4,7), new Coordinates(8, 4)),
                        Level.FOURTH,
                        new Position(new Coordinates(2,3), new Coordinates(7, 9)),
                        new ArrayList<>(List.of(
                                new Position(new Coordinates(2,3), new Coordinates(7, 9)),
                                new Position(new Coordinates(2,3), new Coordinates(8, 9))
                        ))
                )

        );

         */


        addEnvironment(
                new DungeonMap(
                        new Position(new Coordinates(4,7), new Coordinates(8, 4)),
                        Level.FOURTH,
                        new Position(new Coordinates(2,3), new Coordinates(7, 9)),
                        new ArrayList<>(List.of(
                                new Position(new Coordinates(2,3), new Coordinates(7, 9)),
                                new Position(new Coordinates(2,3), new Coordinates(8, 9))
                        ))
                )

        );


    }



    //Set methods
    public void setMap(Zone[][] map) {
        this.map = map;
    }

    public void setEntryPosition(Position entryPosition) {this.entryPosition = entryPosition;}

    /**
     * Add zone in to the map by coordinates expressed by an object of type "Coordinates"
     * @param zone
     * @param coordinates
     */
    public void addZone(Zone zone, Coordinates coordinates){
        int y = coordinates.getY();
        int x = coordinates.getX();
        map[y][x] = zone;
    }

    /**
     * Add zone in to the map by coordinates int y and int x
     * @param zone      a zone type object to be inserted
     * @param y         height position
     * @param x         width position
     */
    public void addZone(Zone zone, int y, int x){
        map[y][x] = zone;
    }




    private void addEnvironment(Environment environment){

        getZone(environment.getEnvironmentPosition().getZoneCoordinates())
                .getTile(environment.getEnvironmentPosition().getCellCoordinates())
                .setEnvironment(environment);
    }

    @Override
    public void setLogicMap(){
        //System.out.println("crea logic");
        String collisionPath = "C:/Users/Giuseppe Lentini/OneDrive/Immagini/Zelda/logic-world/Overworld_collisioni.csv";
        List<List<Integer>> logicMap = new ArrayList<>();

        try {
            // Legge tutte le righe del file e le elabora una alla volta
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

                       //System.out.print(logicMap.get(i).get(j) == 0);

                        //this.getZone(new Coordinates(x,y)).getZone()[i/11][j/16].setWalkable(logicMap.get(i).get(j) == 0); //logicMap.get(i).get(j) == 0
                        int localY = i % 11;
                        int localX = j % 16;
                        this.getMap()[y][x].getZone()[localY][localX].setWalkable(logicMap.get(i).get(j) == 0);


                    }

                    //System.out.println();

                }
                //System.out.print(x + " ");
                //System.out.print(y);
                //System.out.println();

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

    @Override
    public Directions getExitDirection() {
        return null;
    }
}
