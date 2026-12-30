package com.jdelza.model;

import com.jdelza.model.characters.Enemy;
import com.jdelza.model.characters.Player;
import com.jdelza.model.enemies.ArmedEnemy;
import com.jdelza.model.entities.Coordinates;
import com.jdelza.model.entities.Position;
import com.jdelza.model.game_data.GameDataStorage;
import com.jdelza.model.items.Item;
import com.jdelza.model.items.Key;
import com.jdelza.model.items.Rupie;
import com.jdelza.model.world.*;
import com.jdelza.utils.enums.*;
import com.jdelza.utils.events.*;
import com.jdelza.utils.interfaces.Buyable;
import com.jdelza.utils.interfaces.Environment;
import com.jdelza.utils.interfaces.Storable;

import javax.sql.ConnectionPoolDataSource;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Observable;

/**
 * This class is responsible for managing all the actions that take place during a game
 */
public class GameModel extends Observable {

    private final Player player;
    private GameMap currentMap;
    private WorldMap overworld;
    private final GameDataStorage storage;


    public GameModel(Player player, GameDataStorage storage) throws IOException {
        this.player = player;
        this.storage = storage;

        initializeMap();
    }

    //Get methods
    public Player getPlayer() {return player;}
    public GameMap getCurrentMap() {return currentMap;}

    private void initializeMap(){this.overworld = storage.getSelectedPlayerData().getWorldMap();this.currentMap = overworld;}

    /**
     * This method initialises all the data when the game starts
     */
    public void startGame(){

        initializeMap();

        player.setPosition(storage.getSelectedPlayerData().getPlayerPosition());

        player.getPlayerRupie().setQuantity(storage.getSelectedPlayerData().getNumberOfRupies());

        player.setScore(storage.getSelectedPlayerData().getPlayerScore());
        player.setPlayerWeapon(storage.getSelectedPlayerData().getPlayerWeapon());
        player.setLives(storage.getSelectedPlayerData().getPlayerLives());
        player.setDirection(Directions.DOWN);

        setChanged();
        notifyObservers(new InitializeGame(currentMap, player));

    }

    /**
     * This method resets the data when the user wishes to continue the game
     */
    public void continueGame(){
        currentMap = overworld;

        player.setPosition(new Position(new Coordinates(7,7), new Coordinates(7,7)));
        player.setLives(3.0);
        player.setDirection(Directions.DOWN);

        setChanged();
        notifyObservers(new ContinueTheGame(player, currentMap.getZone(player.getPosition().getZoneCoordinates()).getEnemies()));
    }

    /**
     * This method saves the data to the data storage
     */
    public void saveGame(){


        player.setDirection(Directions.DOWN);

        storage.saveGame(player, overworld);

        setChanged();
        notifyObservers(new SaveGameData(player, storage.getSelectedPlayer().getId()-1));

        setChanged();
        notifyObservers(Events.SAVE_THE_GAME);
    }

    /**
     * This method resets the data when the ‘retry’ option is selected from the menu
     * @throws IOException
     */
    public void retry() throws IOException {
        storage.retry();

        setChanged();
        notifyObservers(Events.RETRY);

        startGame();
    }


    /**
     * This method is called when the game over menu needs to be enabled.
     */
    public void goToGameOverMenu(){setChanged();notifyObservers(Events.GO_TO_GAME_OVER_MENU);}

    /**
     * When play/pause button is pressed, this method will call the view for play or pause the game
     * @param gameStatus play or pause status
     */
    public void playPauseTheGame(GameStatus gameStatus){
        setChanged();
        notifyObservers(gameStatus);
    }

    /**
     * This method is used to move the player in to the map and
     * execute all events that happens during player movement
     * @param direction player movement direction
     */
    public void movePlayer(Directions direction){
        player.setDirection(direction);

        Environment env = currentMap.getEnvironment(player, direction);


        if (currentMap.hasPlayerShouldReturnToOverworld(player) && currentMap.isPlayerAtTheBorderOfTheMap(direction, player)){
            returnToOverworld(direction);

        }
        else if(currentMap.hasPlayerShouldReturnToOverworld(player)){
            returnToOverworld(direction);

        }else if (env != null){
            enterEnvironment(env, direction);

        }
        else if(currentMap.shouldPlayerChangeZone(direction, player) || currentMap.shouldPlayerChangeDungeonZone(direction,player)){
            switchZone(direction);
        }
        else{

            playerWalk(direction);
        }

        playerTakeItem();
        playerBuyItem(direction);

    }


    /**
     * This function is called when player should come back to overworld
     */
    private void returnToOverworld(Directions direction){
            List<Enemy> enemies = overworld.getZone(overworld.getEntryPosition().getZoneCoordinates()).getEnemies();
            player.setPosition(Position.clonePosition(overworld.getEntryPosition()));

            this.currentMap = overworld;

            setChanged();
            notifyObservers(new EnterOverworld(overworld, direction, enemies));

    }

    /**
     * This function is called when player should go in to another environment
     * @param env next environment
     */
    private void enterEnvironment(Environment env, Directions direction){

        setChanged();

        GameMap newMap = (GameMap) env;

        List<Enemy> enemies = newMap.getZone(env.getEntryPosition().getZoneCoordinates()).getEnemies();


        //If player go from overworld to another environment
        if (currentMap instanceof WorldMap wm){
            //set player position before entry in an environment
            wm.setEntryPosition(Position.clonePosition(player.getPosition()));


        }



        switch (env.getEnvironmentType()){
            case SHOP -> {
                notifyObservers(new EnterTheShop((ShopMap) env, direction, enemies));
            }
            case OVERWORLD -> {
                notifyObservers(new EnterOverworld((WorldMap) env, direction, enemies));
            }
            case DUNGEON -> {

                DungeonMap currentDungeonMap = (DungeonMap)env;

                Coordinates closedDoorCoordinates = currentDungeonMap.hasClosedDoor() ? currentDungeonMap.getClosedDoorCoordinates() : null;

                notifyObservers(new EnterDungeon(currentDungeonMap, direction, enemies, closedDoorCoordinates));
            }
        }


        player.setPosition(Position.clonePosition(env.getEntryPosition()));

        this.currentMap = (GameMap) env;

    }

    /**
     * This function is called when player should change zone
     * @param direction next zone
     */
    private void switchZone(Directions direction){

        //Remove all weapons
        currentMap.getZone(player.getPosition().getZoneCoordinates()).getWeapons().clear();

        //Before zone changing, remove all items in the zone


        Arrays.stream(currentMap.getZone(player.getPosition().getZoneCoordinates()).getZone())
                .flatMap(Arrays::stream)
                .flatMap(tile -> tile.getCellItems().stream())
                .forEach(item -> {
                    setChanged();
                    notifyObservers(new DeleteItems(item.getPosition()));
                });


        //Now the zone can be changed
            //set status to zone changing
            currentMap.setZoneChanging(true);

            //Update player settings
            player.changeZone(direction, (Environment) currentMap);

            //Notify the observers
            setChanged();
            notifyObservers(new ChangeZone(player.getPosition().getZoneCoordinates(),direction, currentMap.getZone(player.getPosition().getZoneCoordinates())));
    }

    /**
     * This method updates the status when the zone change action is complete
     */
    public void endOfSwitchZone(){
        Arrays.stream(currentMap.getZone(player.getPosition().getZoneCoordinates()).getZone())
                .flatMap(Arrays::stream)
                .flatMap(tile -> tile.getCellItems().stream())
                .forEach(item -> {
                    setChanged();
                    notifyObservers(new PlaceItemToTheMap(item.getPosition(), item.getItemType()));
                });
    }

    /**
     * This method is called when player and items are at the same position
     * so player will pik them.
     */
    public void playerTakeItem(){

        if(!(currentMap instanceof ShopMap)){

            Zone currentZone = currentMap.getZone(new Coordinates(player.getPosition().getZoneCoordinates().getX(), player.getPosition().getZoneCoordinates().getY()));

            Position currentPlayerPosition = player.getPosition();


            if(currentZone.thereAreItemsInPlayerCell(player)){

                currentZone.getTile(player.getPosition().getCellCoordinates()).getCellItems().forEach( item -> {
                    player.takeItem(item);


                    if (item instanceof Storable){
                        setChanged();
                        notifyObservers(new PlayerTakeItem(item.getItemType(), player.getStored(item.getItemType()).getQuantity(), false, currentPlayerPosition));

                        setChanged();
                        notifyObservers(new IncrementItems(item.getItemType(), player.getStored(item.getItemType()).getQuantity()));
                    }else {
                        setChanged();
                        notifyObservers(new PlayerTakeItem(item.getItemType(), false, currentPlayerPosition));

                    }

                });

                currentZone.getTile(player.getPosition().getCellCoordinates()).getCellItems().clear();
            }

        }

    }

    /**
     * When player is in the shop he can buy something
     * For buying something, player should have got enough rupee.
     * @param direction player movement direction
     */
    public void playerBuyItem(Directions direction){

        Zone currentZone = currentMap.getZone(new Coordinates(player.getPosition().getZoneCoordinates().getX(), player.getPosition().getZoneCoordinates().getY()));

        if(currentMap instanceof ShopMap sm) {
            Item itemInTheZone = currentZone.itemInTheShopCell(player, direction);


            if (itemInTheZone != null && itemInTheZone.getItemType() == ItemType.SWORD) {
                player.takeItem(itemInTheZone);
                sm.removeItem();

                setChanged();
                notifyObservers(new PlayerTakeItem(itemInTheZone.getItemType(), GameStatus.START, true));

            }else if(itemInTheZone instanceof Buyable buyable){

                if(player.getPlayerRupie().getQuantity() >= buyable.getCost()){

                    //Decrements rupies
                    player.getPlayerRupie().setQuantity(player.getPlayerRupie().getQuantity()-buyable.getCost());

                    //remove item from shop
                    sm.removeItem();
                    player.setTakingItem(true);

                    //take item animation
                    setChanged();
                    notifyObservers(new PlayerTakeItem(itemInTheZone.getItemType(), GameStatus.START, true));

                    //Decrement rupies
                    setChanged();
                    notifyObservers(new BuyItemEvent(player.getPlayerRupie().getQuantity(), itemInTheZone.getItemType()));


                    //Do item specific action
                    switch (itemInTheZone.getItemType()){
                        case LIFE -> {
                            player.incrementsLeftLives(1.0);

                            //view incremented lives
                            setChanged();
                            notifyObservers(new IncrementItems(itemInTheZone.getItemType(), player.getTotalLives(), /*player.getLivesLeft()*/ player.getLives()));
                        }
                    }

                }

            }


        }
    }

    /**
     * The player moves to the next square according to the direction given in the input
     * @param direction direction pressed
     */
    private void playerWalk(Directions direction) {

        if(!currentMap.isZoneChanging()){
            Zone currentZone = currentMap.getZone(player.getPosition().getZoneCoordinates());


            Coordinates nextCoordinates = new Coordinates(
                    player.getPosition().getCellCoordinates().getX() + direction.getX(),
                    player.getPosition().getCellCoordinates().getY() + direction.getY()
            );

            if (currentMap instanceof DungeonMap dungeonMap && !currentZone.getZone()[nextCoordinates.getY()][nextCoordinates.getX()].isWalkable()
                    &&  currentZone.getZone()[nextCoordinates.getY()][nextCoordinates.getX()].isClosedDoor()

            ){

                if(player.getPlayerKey().getQuantity() > 0 ){

                    dungeonMap.removeClosedDoor(player.getPosition().getZoneCoordinates());
                    player.getPlayerKey().setQuantity( player.getPlayerKey().getQuantity() - 1);

                    setChanged();
                    notifyObservers(new IncrementItems(ItemType.KEY,player.getPlayerKey().getQuantity() ));

                    setChanged();
                    notifyObservers(Events.OPEN_DUNGEON_DOOR);

                }


            }

            if (currentZone.getZone()[nextCoordinates.getY()][nextCoordinates.getX()].isWalkable() && !player.isTakingItem()) {

                boolean collide = player.hasPlayerCollidedWithEnemy(currentMap.getZone(player.getPosition().getZoneCoordinates()), direction);

                if (collide && !player.isHasPlayerInjuring()) {

                    //Player has collided
                    playerHurts(DamageType.LIGHT);

                }

                player.movePlayer(direction);


                setChanged();
                notifyObservers(new PlayerMovement(direction, player.isHasPlayerInjuring()));

            }

            if (!currentZone.getZone()[nextCoordinates.getY()][nextCoordinates.getX()].isWalkable()){

                setChanged();
                notifyObservers(new WalkMovement(direction));
            }
        }


    }


    public void enemyMovementActions(){
        if(!currentMap.isZoneChanging()){

            //Create empty list for enemy to delete
            List<Enemy> removeEnemy = new ArrayList<>();

            List<Enemy> enemiesInCurrentZone = currentMap.getZone(player.getPosition().getZoneCoordinates()).getEnemies();

            enemiesInCurrentZone.forEach(enemy -> {

                if( enemy.hasEnemyCollidedWithPlayer(player) && !player.isHasPlayerInjuring()){

                    //player will lose some life points
                    playerHurts(enemy.getDamageType());

                }

                //if enemy collided with player weapon
                if(enemy.collisionWithPlayerWeapon(player) && player.isWeaponThrowing()){

                    //enemy lose some of his life points
                    enemy.takeDamage(player.getPlayerWeapon().getAttackPoints());

                    //Show weapon collision on the view
                    setChanged();
                    notifyObservers(new SwordThrowing(player.getPlayerWeapon().getWeaponDirection(), GameStatus.END));
                }

                //if enemy lost all his life points
                if( enemy.getLives() <= 0){

                    //Increment the player score
                    player.setScore(player.getScore()+1);

                    //Add to removeEnemy list
                    removeEnemy.add(enemy);


                    Position itemPosition = Position.getRandomWalkablePositionByZone(currentMap.getZone(player.getPosition().getZoneCoordinates()));

                    currentMap.addItemToACell(
                            itemPosition,
                            new Rupie(itemPosition, enemy.getAmountOfRupies())
                    );

                    addDungeonKey();

                    setChanged();
                    notifyObservers(new EnemyDeath(enemy, player.getScore(),itemPosition));



                }else if(enemy instanceof ArmedEnemy armedEnemy){

                    armedEnemyActions(armedEnemy);

                }else{

                    moveEnemy(enemy);

                }

            });

            //Remove enemy
            getCurrentMap().getZone(player.getPosition().getZoneCoordinates()).getEnemies().removeAll(removeEnemy);

        }

    }

    /**
     * Armed enemy attack or movement
     * @param armedEnemy enemy
     */
    private void armedEnemyActions(ArmedEnemy armedEnemy){

        if(armedEnemy.getEnemyAction() == Action.ATTACK){

            armedEnemy.endAttack();

            //enemy.enemyAttack();
            armedEnemy.attack();

            setChanged();
            //notifyObservers(enemy.getEnemyWeapon());
            notifyObservers(new AddEnemyWeapon(armedEnemy.getWeapon(), armedEnemy.getEnemyID()));


        }else if(armedEnemy.getEnemyAction() == Action.WALK){

            if(armedEnemy.getSteps() > 0){
                moveEnemy(armedEnemy);
            }else{
                armedEnemy.chooseAndSetAnAction();
            }
        }

    }

    /**
     * Enemy movement action
     * @param enemy current enemy
     */
    private void moveEnemy(Enemy enemy){

            enemy.moveEnemy(currentMap.getZone(player.getPosition().getZoneCoordinates()));

            setChanged();
            notifyObservers(new EnemyMovement(enemy));
    }


    /**
     * This method carries out the attack for each enemy that is due to carry out an attack action
     */
    public void enemyAttack(){

        List<Enemy> enemiesInCurrentZone = currentMap.getZone(player.getPosition().getZoneCoordinates()).getEnemies();

        enemiesInCurrentZone.stream()
                .filter(enemy -> enemy instanceof ArmedEnemy)
                .map(enemy -> (ArmedEnemy)enemy)
                .filter(ArmedEnemy::isAttacking)
                .forEach(enemy -> {


            //If enemy collides with player
            if(enemy.getWeapon().isWeaponCollidedWithPlayer(player) && !player.isHasPlayerInjuring()){

                playerHurts(enemy.getWeapon().getWeaponType().getDamageType());


                //Reset enemy attack
                enemy.resetAttack();

                setChanged();
                notifyObservers(new RemoveWeapons(enemy.getWeapon()));


            }else if(enemy.getWeapon().isWeaponEndsAction(currentMap.getZone(player.getPosition().getZoneCoordinates()))){

                //Reset enemy attack
                enemy.resetAttack();

                //Notify observer
                setChanged();


                notifyObservers(new RemoveWeapons(enemy.getWeapon()));
            }else{


                enemy.getWeapon().moveWeapon(currentMap.getZone(player.getPosition().getZoneCoordinates()));

                Attack at = new Attack(enemy.getWeapon());

                setChanged();
                notifyObservers(at);
            }

        });

    }


    /**
     * This method is triggered when you wish to initiate the player’s
     * attack action and carries out all the consequences thereof
     */
    public void playerAttack(){

       if (player.getPlayerWeapon() != null && !player.isAttacking() && !player.isWeaponThrowing()){

           //player.attack(player.getPlayerDirection());
           player.attack(player.getDirection());

           //Store the enemy that was hit and killed in the variable
           Enemy removeEnemy = player.killedEnemy(currentMap);

           //if an enemy is dead
           if (removeEnemy != null){


               Position itemPosition = Position.getRandomWalkablePositionByZone(currentMap.getZone(player.getPosition().getZoneCoordinates()));
               currentMap.addItemToACell(
                       itemPosition,
                       new Rupie(itemPosition, removeEnemy.getAmountOfRupies())
               );


               //remove enemy from current zone enemies list
               getCurrentMap().getZone(player.getPosition().getZoneCoordinates()).getEnemies().remove(removeEnemy);

               //Increment the player score
               player.setScore(player.getScore()+1);

               //Remove enemy from the view
               setChanged();
               notifyObservers(new EnemyDeath(removeEnemy, player.getScore(),itemPosition ));

               //Remove enemy weapon form view
                if (removeEnemy instanceof ArmedEnemy armedEnemy){
                    setChanged();
                    notifyObservers(new RemoveWeapons(armedEnemy.getWeapon()));
                }
                //Add dungeon key
                addDungeonKey();
           }


           PlayerAttack attack = new PlayerAttack(
                   player.getPlayerWeapon(),
                  player.getTotalLives() ==player.getLives(),
                   GameStatus.START
           );

           setChanged();
           notifyObservers(attack);

       }

   }


    /**
     * This function handles the movement and collisions of
     * the player’s weapon once it has been thrown
     */
    public void throwPlayerWeapon(){

            //player current zone
            Zone currentPlayerZone = currentMap.getZone(getPlayer().getPosition().getZoneCoordinates());

            //next player weapon coordinates
            int nextX = player.getPlayerWeapon().getPosition().getCellCoordinates().getX() + player.getPlayerWeapon().getWeaponDirection().getX();
            int nextY = player.getPlayerWeapon().getPosition().getCellCoordinates().getY() + player.getPlayerWeapon().getWeaponDirection().getY();

            //next weapon coordinates
            Coordinates nextPlayerWeaponCoordinates = new Coordinates(nextX, nextY);

            //Store the enemy that was hitted and killed
            List<Enemy> killedEnemy = new ArrayList<>();

            //for each enemy in the current zone
            currentPlayerZone.getEnemies().forEach(
                    (e)-> {

                        //if player weapon hit an enemy
                        if (player.getPlayerWeapon().getPosition().equals(e.getPosition())) {

                            //the enemy will lose life points
                            e.takeDamage(player.getPlayerWeapon().getAttackPoints());

                            //if enemy lost all lives
                            if (e.getLives() <= 0) killedEnemy.add(e);




                            //Show weapon collision on the view
                            setChanged();
                            notifyObservers(new SwordThrowing(player.getPlayerWeapon().getWeaponDirection(), GameStatus.END));

                        }

                    }
            );

            //If an enemy is killed
            if (!killedEnemy.isEmpty()){
                //remove killed enemy from the zone
                getCurrentMap().getZone(player.getPosition().getZoneCoordinates()).getEnemies().removeAll(killedEnemy);



                Position itemPosition = Position.getRandomWalkablePositionByZone(currentMap.getZone(player.getPosition().getZoneCoordinates()));

                currentMap.addItemToACell(
                        itemPosition,
                        new Rupie(itemPosition, killedEnemy.getFirst().getAmountOfRupies())
                );


                //increment player score
                player.setScore(player.getScore()+1);

                //Remove enemy from the view
                setChanged();
                notifyObservers(new EnemyDeath(killedEnemy.getFirst(), player.getScore(), itemPosition));

                //Remove enemy weapon form view
                if (killedEnemy.getFirst() instanceof ArmedEnemy armedEnemy){
                    setChanged();
                    notifyObservers(new RemoveWeapons(armedEnemy.getWeapon()));
                }


                addDungeonKey();


            }


            //If, at the next coordinate, the weapon is within the zone
            if (nextX > -1 && nextX < Dimensions.ZONE_COLUMNS.get()  && nextY > -1 && nextY < Dimensions.ZONE_ROWS.get()){

                //Move the player weapon
                player.swordThrowing(nextPlayerWeaponCoordinates);

                //Show weapon movement
                setChanged();
                notifyObservers(new SwordThrowing(player.getPlayerWeapon().getWeaponDirection(), GameStatus.START));

            }
            //weapon collide
            else{

                //Show collision
                setChanged();
                notifyObservers(new SwordThrowing(player.getPlayerWeapon().getWeaponDirection(), GameStatus.END));
            }
    }

    /**
     * This method updates the player’s status when they are injured
     * @param damageType type of damage
     */
    public void playerHurts(DamageType damageType){

        //Player damage
        player.takeDamage(damageType);

        if (player.getLives() <= 0){

            setChanged();
            notifyObservers(new PlayerTakeDamage(player.getDirection(), player.getTotalLives(), player.getLives()));

            setChanged();
            notifyObservers(GameStatus.GAME_OVER);

        }else{

            //Notify the changes to the view
            setChanged();
            notifyObservers(new PlayerTakeDamage(player.getDirection(), player.getTotalLives(), player.getLives()));

        }


    }

    /**
     * When all the enemies in a dungeon area have been defeated,
     * if that area has a key, it is created and placed there
     */
    private void addDungeonKey(){


        if (currentMap instanceof DungeonMap dungeonMap &&
                dungeonMap.getZone(player.getPosition().getZoneCoordinates()).getEnemies().isEmpty()
                && dungeonMap.getZone(player.getPosition().getZoneCoordinates()).isZoneWithKey())
        {

            //Random position
            Position keyPosition = Position.getRandomWalkablePositionByZone(dungeonMap.getZone(player.getPosition().getZoneCoordinates()));

            //Create new key
            Key newKey = new Key(keyPosition);

            //Add newKey to current dungeon zone
            dungeonMap
                    .getZone(newKey.getPosition().getZoneCoordinates())
                    .getTile(newKey.getPosition().getCellCoordinates())
                    .getCellItems().add(newKey);

            setChanged();
            notifyObservers(new PlaceItemToTheMap(newKey.getPosition(), newKey.getItemType()));

        }




    }




}
