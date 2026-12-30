package com.jdelza.model.game_data;

import com.jdelza.model.enemies.Octorock;
import com.jdelza.model.enemies.Tektite;
import com.jdelza.model.entities.Coordinates;
import com.jdelza.model.entities.Position;
import com.jdelza.model.items.Life;
import com.jdelza.model.items.Sword;
import com.jdelza.model.weapons.Weapon;
import com.jdelza.model.world.DungeonMap;
import com.jdelza.model.world.ShopMap;
import com.jdelza.model.world.WorldMap;
import com.jdelza.utils.enums.EnemyType;
import com.jdelza.utils.enums.Level;
import com.jdelza.utils.enums.NPCType;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * This class contains data for a single user
 */
public class PlayerData {

    private WorldMap worldMap;
    private List<Coordinates> excludedZones;
    private String playerName;

    private double playerLives;
    private int playerScore;
    private int numberOfRupies;
    private Weapon playerWeapon;
    private Position playerPosition;

    private boolean playerRegistered = false;


    public PlayerData() throws IOException {

        this.worldMap = new WorldMap();
        this.excludedZones = generateExcludedZone();

        this.playerWeapon = null;
        this.playerScore = 0;
        this.numberOfRupies = 0;
        this.playerLives = 3.0;
        this.playerPosition = new Position(new Coordinates(7,7), new Coordinates(7,7));

        placeDungeons();
        placeShops();

        createAndPlaceEnemiesInAnArea(EnemyType.OCTOROK, 3, 4, 4, 6, 14);
        createAndPlaceEnemiesInAnArea(EnemyType.TEKTITE, 3, 0, 2, 3, 9);
        createAndPlaceEnemiesInAnArea(EnemyType.TEKTITE, 2, 0, 0, 1, 15);
        createAndPlaceEnemiesInAnArea(EnemyType.OCTOROK, 2, 2, 0, 7, 3);
        createAndPlaceEnemiesInAnArea(EnemyType.TEKTITE, 2, 2, 2, 7, 3);
        createAndPlaceEnemiesInAnArea(EnemyType.TEKTITE, 2, 7, 9, 7, 11);
        createAndPlaceEnemiesInAnArea(EnemyType.TEKTITE, 2, 3, 15, 7, 15);
        createAndPlaceEnemiesInAnArea(EnemyType.OCTOROK, 2, 2, 10, 3, 11);
        createAndPlaceEnemiesInAnArea(EnemyType.TEKTITE, 1, 2, 10, 3, 11);
        createAndPlaceEnemiesInAnArea(EnemyType.OCTOROK, 1, 0, 0, 1, 15);
        createAndPlaceEnemiesInAnArea(EnemyType.OCTOROK, 2, 7, 12, 7, 15);
        createAndPlaceEnemiesInAnArea(EnemyType.OCTOROK, 3, 7, 5, 7, 5);
        createAndPlaceEnemiesInAnArea(EnemyType.OCTOROK, 2, 7, 4, 7, 4);
    }

    //Get methods
    public String getPlayerName() {
        return playerName;
    };
    public boolean isPlayerRegistered() {return playerRegistered;}
    public int getNumberOfRupies() {return numberOfRupies;}
    public int getPlayerScore() {return playerScore;}
    public Weapon getPlayerWeapon() {return playerWeapon;}
    public double getPlayerLives() {return playerLives;}
    public Position getPlayerPosition() {return playerPosition;}
    public WorldMap getWorldMap() {return worldMap;}

    //Set methods
    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }
    public void setPlayerRegistered(boolean registered) {this.playerRegistered = registered;}
    public void setPlayerWeapon(Weapon playerWeapon) {this.playerWeapon = playerWeapon;}
    public void setNumberOfRupies(int numberOfRupies) {this.numberOfRupies = numberOfRupies;}
    public void setPlayerScore(int playerScore) {this.playerScore = playerScore;}
    public void setWorldMap(WorldMap worldMap) {this.worldMap = worldMap;}
    public void setPlayerPosition(Position playerPosition) {this.playerPosition = playerPosition;}

    /**
     * This function return a list of zone which enemy can't appear in the gamemap
     * @return
     */
    private List<Coordinates> generateExcludedZone(){
        return this.excludedZones = List.of(
                new Coordinates(0,0),
                new Coordinates(14,0),
                new Coordinates(15,0),
                new Coordinates(7,1),
                new Coordinates(8,1),
                new Coordinates(9,1),
                new Coordinates(13,1),
                new Coordinates(15,1),
                new Coordinates(0,2),
                new Coordinates(1,2),
                new Coordinates(2,2),
                new Coordinates(15,2),
                new Coordinates(0,3),
                new Coordinates(1,3),
                new Coordinates(7,3),
                new Coordinates(12,3),
                new Coordinates(0,4),
                new Coordinates(1,4),
                new Coordinates(5,4),
                new Coordinates(2,7),
                new Coordinates(4,7),
                new Coordinates(7,7)
        );
    }


    /**
     * This method places the desired number of enemies within a group of areas bounded by the columns and rows of the map specified in the input
     * @param enemyType enemy type
     * @param quantity enemy quantity
     * @param startRow start map row
     * @param startColumn start map column
     * @param endRow end map row
     * @param endColumn end map column
     *
     */
    public void createAndPlaceEnemiesInAnArea(EnemyType enemyType, int quantity, int startRow, int startColumn, int endRow, int endColumn){


        for (int y = startRow; y <= endRow; y++){
            for (int x = startColumn; x <= endColumn; x++){

                Coordinates currentCoordinates = new Coordinates(x, y);

                if(excludedZones.stream().noneMatch(ex -> ex.equals(currentCoordinates))) {

                    //worldMap.getZone(currentCoordinates).addEnemy();

                    for (int k = 0; k < quantity; k++){
                        Random random = new Random();

                        int row = random.nextInt(9)+1;
                        int column = random.nextInt(13)+1;

                        Coordinates cellCoordinates = new Coordinates(column, row);


                        if (enemyType != EnemyType.TEKTITE){

                            boolean isCollocable = worldMap.getZone(currentCoordinates).getTile(cellCoordinates).isWalkable();
                            Coordinates finalCellCoordinates = cellCoordinates;


                            boolean enemyInSamePosition = worldMap.getZone(currentCoordinates).getEnemies()
                                    .stream()
                                    .map(enemy -> enemy.getPosition().getCellCoordinates())
                                    .anyMatch(p-> p.equals(finalCellCoordinates));

                            while (!isCollocable && !enemyInSamePosition){
                                row = random.nextInt(9)+1;
                                column = random.nextInt(13)+1;
                                cellCoordinates = new Coordinates(column, row);
                                isCollocable = worldMap.getZone(currentCoordinates).getTile(cellCoordinates).isWalkable();

                            }

                        }

                        Position enemyPosition = new Position(
                                currentCoordinates,
                                cellCoordinates

                        );



                        switch (enemyType){


                            case OCTOROK ->  worldMap.getZone(currentCoordinates)
                                    .addEnemy(
                                            new Octorock(enemyPosition)
                                                    .setEnemyID()
                                    );
                            case TEKTITE ->  worldMap.getZone(currentCoordinates)
                                    .addEnemy(
                                            new Tektite(enemyPosition)
                                                    .setEnemyID()
                                    );


                        }
                    }


                }


            }
        }



    }


    /**
     * This method creates and places all the dungeons in the game on the map
     */
    private void placeDungeons(){

        //Create and add FIRST dungeon
        worldMap.addEnvironment(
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


        //Create and add SECOND dungeon
        worldMap.addEnvironment(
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



        //Create and add THIRD dungeon
        worldMap.addEnvironment(
                new DungeonMap(
                        new Position(new Coordinates(4,7), new Coordinates(8, 4)),
                        Level.THIRD,
                        new Position(new Coordinates(2,3), new Coordinates(7, 9)),
                        new ArrayList<>(List.of(
                                new Position(new Coordinates(2,3), new Coordinates(7, 9)),
                                new Position(new Coordinates(2,3), new Coordinates(8, 9))
                        ))
                )

        );


        //Create and add FOURTH dungeon
        worldMap.addEnvironment(
                new DungeonMap(
                        new Position(new Coordinates(5,4), new Coordinates(8, 4)),
                        Level.FOURTH,
                        new Position(new Coordinates(2,3), new Coordinates(7, 9)),
                        new ArrayList<>(List.of(
                                new Position(new Coordinates(2,3), new Coordinates(7, 9)),
                                new Position(new Coordinates(2,3), new Coordinates(8, 9))
                        ))
                )

        );

        //Create and add FIFTH dungeon
        worldMap.addEnvironment(
                new DungeonMap(
                        new Position(new Coordinates(11,0), new Coordinates(7, 4)),
                        Level.FIFTH,
                        new Position(new Coordinates(0,2), new Coordinates(7, 9)),
                        new ArrayList<>(List.of(
                                new Position(new Coordinates(0,2), new Coordinates(7, 9)),
                                new Position(new Coordinates(0,2), new Coordinates(8, 9))
                        ))
                )

        );

        //Create and add SIXTH dungeon
        worldMap.addEnvironment(
                new DungeonMap(
                        new Position(new Coordinates(2,2), new Coordinates(7, 5)),
                        Level.SIXTH,
                        new Position(new Coordinates(2,2), new Coordinates(7, 9)),
                        new ArrayList<>(List.of(
                                new Position(new Coordinates(2,2), new Coordinates(7, 9)),
                                new Position(new Coordinates(2,2), new Coordinates(8, 9))
                        ))
                )

        );

        //Create and add SEVENTH dungeon
        worldMap.addEnvironment(
                new DungeonMap(
                        new Position(new Coordinates(15,0), new Coordinates(8, 4)),
                        Level.SEVENTH,
                        new Position(new Coordinates(1,3), new Coordinates(7, 9)),
                        new ArrayList<>(List.of(
                                new Position(new Coordinates(1,3), new Coordinates(7, 9)),
                                new Position(new Coordinates(1,3), new Coordinates(8, 9))
                        ))
                )

        );


        //Create and add EIGHTH dungeon
        worldMap.addEnvironment(
                new DungeonMap(
                        new Position(new Coordinates(15,2), new Coordinates(6, 4)),
                        Level.EIGHTH,
                        new Position(new Coordinates(2,3), new Coordinates(7, 9)),
                        new ArrayList<>(List.of(
                                new Position(new Coordinates(2,3), new Coordinates(7, 9)),
                                new Position(new Coordinates(2,3), new Coordinates(8, 9))
                        ))
                )

        );




    }

    /**
     * This method creates and places all the shops in the game on the map
     */
    private void placeShops(){

        worldMap.addEnvironment(
                new ShopMap(
                        new Position(new Coordinates(7,7), new Coordinates(4,1)),
                        NPCType.OLD_MAN,
                        new Sword(new Position(new Coordinates(0,0), new Coordinates(7,5))


                        ))
        );

        worldMap.addEnvironment(
                new ShopMap(
                        new Position(new Coordinates(5,7), new Coordinates(2,1)),
                        NPCType.MERCHANT,
                        new Life(new Position(new Coordinates(0,0), new Coordinates(7,5))

                        ))
        );


        worldMap.addEnvironment(
                new ShopMap(new Position(new Coordinates(6,6), new Coordinates(7,1)),
                        NPCType.MERCHANT,
                        new Life(new Position(new Coordinates(0,0), new Coordinates(7,5))
                        ))
        );


        worldMap.addEnvironment(
                new ShopMap(new Position(new Coordinates(10,0), new Coordinates(2,1)),
                        NPCType.MERCHANT,
                        new Life(new Position(new Coordinates(0,0), new Coordinates(7,5))
                        ))
        );




        worldMap.addEnvironment(
                new ShopMap(new Position(new Coordinates(4,6), new Coordinates(7,1)),
                        NPCType.MERCHANT,
                        new Life(new Position(new Coordinates(0,0), new Coordinates(7,5))
                        ))
        );

        worldMap.addEnvironment(
                new ShopMap(new Position(new Coordinates(4,4), new Coordinates(4,1)),
                        NPCType.MERCHANT,
                        new Life(new Position(new Coordinates(0,0), new Coordinates(7,5))
                        ))
        );


        worldMap.addEnvironment(
                new ShopMap(new Position(new Coordinates(10,4), new Coordinates(11,1)),
                        NPCType.MERCHANT,
                        new Life(new Position(new Coordinates(0,0), new Coordinates(7,5))
                        ))
        );

        worldMap.addEnvironment(
                new ShopMap(new Position(new Coordinates(14,5), new Coordinates(7,1)),
                        NPCType.MERCHANT,
                        new Life(new Position(new Coordinates(0,0), new Coordinates(7,5))
                        ))
        );

        worldMap.addEnvironment(
                new ShopMap(new Position(new Coordinates(15,6), new Coordinates(3,1)),
                        NPCType.MERCHANT,
                        new Life(new Position(new Coordinates(0,0), new Coordinates(7,5))
                        ))
        );


        worldMap.addEnvironment(
                new ShopMap(new Position(new Coordinates(15,6), new Coordinates(3,1)),
                        NPCType.MERCHANT,
                        new Life(new Position(new Coordinates(0,0), new Coordinates(7,5))
                        ))
        );


        worldMap.addEnvironment(
                new ShopMap(new Position(new Coordinates(14,0), new Coordinates(5,4)),
                        NPCType.MERCHANT,
                        new Life(new Position(new Coordinates(0,0), new Coordinates(7,5))
                        ))
        );



    }


}
