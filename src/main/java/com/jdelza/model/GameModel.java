package com.jdelza.model;

import com.jdelza.model.characters.Enemy;
import com.jdelza.model.characters.Player;
import com.jdelza.model.enemies.ArmedEnemy;
import com.jdelza.model.entities.Coordinates;
import com.jdelza.model.entities.Position;
import com.jdelza.model.game_data.GameDataStorage;
import com.jdelza.model.items.Item;
import com.jdelza.model.items.Rupie;
import com.jdelza.model.world.*;
import com.jdelza.utils.enums.*;
import com.jdelza.utils.events.*;
import com.jdelza.utils.interfaces.Buyable;
import com.jdelza.utils.interfaces.Environment;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Observable;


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
     * This function calls the view to launch the game screen
     */
    public void startGame(){



        //setChanged();
        //notifyObservers("START_GAME");
        //notifyObservers(Events.START_GAME);
        initializeMap();

        player.setPosition(storage.getSelectedPlayerData().getPlayerPosition());
        player.setNumberOfRupies(storage.getSelectedPlayerData().getNumberOfRupies());
        player.setScore(storage.getSelectedPlayerData().getPlayerScore());
        player.setPlayerWeapon(storage.getSelectedPlayerData().getPlayerWeapon());
        player.setLivesLeft(storage.getSelectedPlayerData().getPlayerLives());
        player.setPlayerDirection(Directions.DOWN);

        setChanged();
        notifyObservers(new InitializeGame(currentMap, player));

    }


    public void continueGame(){
        currentMap = overworld;

        player.setPosition(new Position(new Coordinates(7,7), new Coordinates(7,7)));
        player.setLivesLeft(3.0);
        player.setPlayerDirection(Directions.DOWN);

        setChanged();
        notifyObservers(new ContinueTheGame(player, currentMap.getZone(player.getPosition().getZoneCoordinates()).getEnemies()));
    }


    public void saveGame(){

        //player.setPosition(new Position(new Coordinates(7,7), new Coordinates(7,7)));
        //player.setLivesLeft(3.0);
        player.setPlayerDirection(Directions.DOWN);

        storage.saveGame(player, overworld);

        setChanged();
        notifyObservers(new SaveGameData(player, storage.getSelectedPlayer().getId()-1));

        setChanged();
        notifyObservers(Events.SAVE_THE_GAME);
    }


    public void retry() throws IOException {
        storage.retry();

        setChanged();
        notifyObservers(Events.RETRY);

        startGame();
    }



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
        player.setPlayerDirection(direction);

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

            setChanged();

            notifyObservers(new EnterOverworld(overworld, direction, enemies));

            //player.setPlayerMapPosition(overworld.getEntryPosition().getZoneCoordinates());
            //player.setPosition(overworld.getEntryPosition().getCellCoordinates());
            player.setPosition(overworld.getEntryPosition());

            this.currentMap = overworld;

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
            //wm.setEntryPosition(new Position(player.getPlayerMapPosition(), player.getCoordinates()));
            wm.setEntryPosition(player.getPosition());

        }

        switch (env.getEnvironmentType()){
            case SHOP -> {
                notifyObservers(new EnterTheShop((ShopMap) env, direction, enemies));
            }
            case OVERWORLD -> {
                notifyObservers(new EnterOverworld((WorldMap) env, direction, enemies));
            }
            case DUNGEON -> {
                notifyObservers(new EnterDungeon((DungeonMap)env, direction, enemies));
            }
        }


        //this.currentMap = new ShopMap(new Coordinates(4,1));
        //player.setPlayerMapPosition(env.getEntryPosition().getZoneCoordinates());
        //player.setPosition(env.getEntryPosition().getCellCoordinates());
        player.setPosition(env.getEntryPosition());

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
        Arrays.stream(currentMap.getZone(player.getPosition().getZoneCoordinates()).getZone()).flatMap(Arrays::stream).forEach(t->{


            if(t.getItem() != null){
                Position currentItemPosition = new Position(player.getPosition().getZoneCoordinates(), t.getZoneTilePosition());

                setChanged();
                notifyObservers(new DeleteItems(currentItemPosition));
            }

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
     * This method is called when player and items are at the same position
     * so player will pik them.
     */
    public void playerTakeItem(){

        if(!(currentMap instanceof ShopMap)){

            Zone currentZone = currentMap.getZone(new Coordinates(player.getPosition().getZoneCoordinates().getX(), player.getPosition().getZoneCoordinates().getY()));

            Position currentPlayerPosition = player.getPosition();

            Item itemInTheSameCell = currentZone.itemInTheSamePlayerCell(player);
            if (itemInTheSameCell != null) {

                player.takeItem(itemInTheSameCell);
                currentZone.removeItem(player);

                if (itemInTheSameCell instanceof Rupie) {
                    setChanged();
                    notifyObservers(new PlayerTakeItem(itemInTheSameCell.getItemType(), player.getNumberOfRupies(), false, currentPlayerPosition));
                } else {
                    setChanged();
                    notifyObservers(new PlayerTakeItem(itemInTheSameCell.getItemType(), false, currentPlayerPosition));
                }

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

                if(player.getNumberOfRupies() >= buyable.getCost()){

                    //Decrements rupies
                    player.setNumberOfRupies(player.getNumberOfRupies()-buyable.getCost());

                    //remove item from shop
                    sm.removeItem();
                    player.setTakingItem(true);

                    //take item animation
                    setChanged();
                    notifyObservers(new PlayerTakeItem(itemInTheZone.getItemType(), GameStatus.START, true));

                    //Decrement rupies
                    setChanged();
                    notifyObservers(new BuyItemEvent(player.getNumberOfRupies(), itemInTheZone.getItemType()));


                    //Do item specific action
                    switch (itemInTheZone.getItemType()){
                        case LIFE -> {
                            player.incrementsLeftLives(1.0);

                            //view incremented lives
                            setChanged();
                            notifyObservers(new IncrementItems(itemInTheZone.getItemType(), player.getTotalLives(), player.getLivesLeft()));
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
        //System.out.println("player position "+ player.getPosition());


        if(!currentMap.isZoneChanging()){
            Zone currentZone = currentMap.getZone(player.getPosition().getZoneCoordinates());


            Coordinates nextCoordinates = new Coordinates(
                    player.getPosition().getCellCoordinates().getX() + direction.getX(),
                    player.getPosition().getCellCoordinates().getY() + direction.getY()
            );

            if (currentZone.getZone()[nextCoordinates.getY()][nextCoordinates.getX()].isWalkable() && !player.isTakingItem()) {

                boolean collide = player.hasPlayerCollidedWithEnemy(currentMap.getZone(player.getPosition().getZoneCoordinates()), direction);

                if (collide && !player.isHasPlayerInjuring()) {

                    //Player has collided
                    playerHurts(DamageType.LIGHT);
                    /*
                    player.takeDamage(DamageType.LIGHT);

                    if (player.getLivesLeft() <= 0){
                        System.out.println(GameStatus.GAME_OVER);
                    }

                    setChanged();
                    notifyObservers(new PlayerTakeDamage(direction, player.getTotalLives(), player.getLivesLeft()));

                     */
                }

                //player.move(direction);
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

    /*
    /**
     * This function controls the enemy’s attack and movement actions

    public void enemyActions(){
        //Set the same zone of the player
        Zone currentPlayerZone = currentMap.getZone(getPlayer().getPosition().getZoneCoordinates());

        //Enemies in the zone
        List<Enemy> playerSameZoneEnemies = currentPlayerZone.getEnemies();

        //if there is some enemies in the zone
        if (!playerSameZoneEnemies.isEmpty() && !currentMap.isZoneChanging()) {

            //Create empty list for enemy to delete
            List<Enemy> removeEnemy = new ArrayList<>();

            List<Enemy> toReset = new ArrayList<>();

            //for each enemy
            for (Enemy enemy : playerSameZoneEnemies) {

                //System.out.println("Enemi position "+ enemy.getPosition());


                //has enemy collided with enemy?
                boolean enemyCollisionWithPlayer = enemy.hasEnemyCollidedWithPlayer(player);

                //switch enemy current action
                switch (enemy.getEnemyAction()){

                    //if enemy is walking
                    case WALK -> {
                        //if enemy collided with player
                        if( enemyCollisionWithPlayer && !player.isHasPlayerInjuring()){

                            //player will lose some life points
                            player.takeDamage(enemy.getDamageType());

                            //Show player collision
                            setChanged();
                            notifyObservers(new PlayerTakeDamage(player.getPlayerDirection(), player.getTotalLives(), player.getLivesLeft()));
                        }

                        //if enemy collided with player weapon
                        if(enemy.collisionWithPlayerWeapon(player) && player.isWeaponThrowing()){

                            //enemy lose some of his life points
                            enemy.takeDamage(player.getPlayerWeapon().getAttackPoints());

                            //if enemy lose all his life points
                            if (enemy.getLifePoints() <= 0){

                                //add to remove enemy list
                                removeEnemy.add(enemy);
                            }

                            //Show weapon collision on the view
                            setChanged();
                            notifyObservers(new SwordThrowing(player.getPlayerWeapon().getWeaponDirection(), StartEndStatus.END));
                        }
                        //move enemy to the next position
                        enemy.move(currentPlayerZone);

                        //Notify observer
                        setChanged();
                        notifyObservers(new EnemyMovement(playerSameZoneEnemies));
                        //notifyObservers(new EnemyMovement(enemy));

                    }

                    case ATTACK -> {
                        //if enemy has a weapon
                        if (enemy.hasWeapon() && !enemy.isAttacking()){

                            //Weapon newWeapon = enemy.enemyAttack();
                            //Weapon newWeapon = enemy.enemyAttack();



                            Weapon newWeapon = Weapon.createFromType(
                                    enemy.getEnemyWeapon().getWeaponType(),
                                    new Position(
                                            enemy.getPosition().getZoneCoordinates(),
                                            new Coordinates(
                                                    enemy.getPosition().getCellCoordinates().getX()+enemy.getEnemyDirection().getX(),
                                                    enemy.getPosition().getCellCoordinates().getY()+enemy.getEnemyDirection().getY()
                                            )
                                    ),
                                    enemy.getEnemyDirection()
                            );

                            if(newWeapon != null){
                                //Set weapon map coordinates
                                //newWeapon.setWeaponMapPosition(enemy.getEnemyMapCoordinates());
                                //Add weapon to the map

                                //newWeapon.setWeaponDirection(enemy.getEnemyDirection());
                                currentPlayerZone.addWeapon(newWeapon.setWeaponID());



                                //Show the attack
                                setChanged();
                                notifyObservers(newWeapon);
                            }
                        }

                        //remove ATTACK status from the enemy
                        enemy.resetEnemyAttack();

                    }
                }
            }





            if (!removeEnemy.isEmpty()){

                //Increment the player score
                player.setScore(player.getScore()+1);

                getCurrentMap().getZone(player.getPosition().getZoneCoordinates()).getEnemies().removeAll(removeEnemy);

                Position deathEnemyPosition = removeEnemy.getFirst().getPosition();


                currentMap.addRupies(
                        removeEnemy.getFirst().getAmountOfRupies(),
                        deathEnemyPosition
                );

                setChanged();
                notifyObservers(new EnemyDeath(removeEnemy.getFirst(), player.getScore(),deathEnemyPosition));
            }


        }
    }
    */

    /*
    /**
     * This function allows you to manage the movement of weapons
     * launched by the enemy and to handle their collisions

    public void moveEnemyWeapons(){
        //Set the same zone of the player
        Zone currentPlayerZone = currentMap.getZone(getPlayer().getPosition().getZoneCoordinates());

        //Enemies in the zone
        List<Weapon> playerSameZoneWeapons = currentPlayerZone.getWeapons();

        //Accumulate there the weapon need to delete
        List<Weapon> deleteWeapons = new ArrayList<>();


        //If zone has some weapons
        if (!playerSameZoneWeapons.isEmpty()) {

            //For each weapon in the zone
            for (Weapon weapon : playerSameZoneWeapons){

                //System.out.println(weapon.getPosition());

                //Has weapon collided with player?
                boolean weaponCollided = weapon.hasCollidedWithPlayer(player);

                //If weapon collided and player has not injuring
                if(weaponCollided && !player.isHasPlayerInjuring()){

                    //Hat to weapon to delete list
                    deleteWeapons.add(weapon);

                    //Player damage
                    player.takeDamage(weapon.getWeaponType().getDamageType());


                    //Notify the changes to the view
                    setChanged();
                    notifyObservers(new PlayerTakeDamage(player.getPlayerDirection(), player.getTotalLives(), player.getLivesLeft()));


                }
                //Else if the unit still has moves left to make
                else if (weapon.getWeaponRange() > 0) {
                    //move the weapon
                    weapon.moveWeapon(currentPlayerZone);

                    //Show weapon movement
                    setChanged();
                    notifyObservers(new Attack(playerSameZoneWeapons));
                }
                //weapon collided or weapon has finished the steps
                else{
                    //Add to the list of weapons to be removed
                    deleteWeapons.add(weapon);
                }


            }

            //If there are weapon to delete
            if (!deleteWeapons.isEmpty()){
                //Remove them
                playerSameZoneWeapons.removeAll(deleteWeapons);
                //Update the weapon list of the current zone
                currentMap.getZone(getPlayer().getPosition().getZoneCoordinates()).setWeapons(playerSameZoneWeapons);

                //Notify observer
                setChanged();
                notifyObservers(new RemoveWeapons(deleteWeapons));
            }

        }


    }
    */


    public void enemyMovementActions(){
        if(!currentMap.isZoneChanging()){

            //Create empty list for enemy to delete
            List<Enemy> removeEnemy = new ArrayList<>();

            List<Enemy> enemiesInCurrentZone = currentMap.getZone(player.getPosition().getZoneCoordinates()).getEnemies();

            enemiesInCurrentZone.forEach(enemy -> {

                if( enemy.hasEnemyCollidedWithPlayer(player) && !player.isHasPlayerInjuring()){

                    //player will lose some life points
                    playerHurts(enemy.getDamageType());
                    /*
                    player.takeDamage(enemy.getDamageType());

                    if (player.getLivesLeft() <= 0){
                        System.out.println(GameStatus.GAME_OVER);
                    }

                    //Show player collision
                    setChanged();
                    notifyObservers(new PlayerTakeDamage(player.getPlayerDirection(), player.getTotalLives(), player.getLivesLeft()));

                     */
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
                if(enemy.getLifePoints() <= 0){

                    //Increment the player score
                    player.setScore(player.getScore()+1);

                    //Add to removeEnemy list
                    removeEnemy.add(enemy);

                    //Save enemy position
                    Position deathEnemyPosition = enemy.getPosition();

                    currentMap.addRupies(
                            enemy.getAmountOfRupies(),
                            deathEnemyPosition
                    );

                    setChanged();
                    notifyObservers(new EnemyDeath(enemy, player.getScore(),deathEnemyPosition));

                }else if(enemy instanceof ArmedEnemy armedEnemy){

                    armedEnemyActions(armedEnemy);

                }else{
                    //System.out.println(enemy.getEnemyAction() + " " + enemy.getSteps());
                    moveEnemy(enemy);
                    //nonArmedEnemyAction(enemy);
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
            //System.out.println("attacca" + armedEnemy.getPosition());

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

    public void enemyAttack(){

        List<Enemy> enemiesInCurrentZone = currentMap.getZone(player.getPosition().getZoneCoordinates()).getEnemies();

        enemiesInCurrentZone.stream()
                .filter(enemy -> enemy instanceof ArmedEnemy)
                .map(enemy -> (ArmedEnemy)enemy)
                .filter(ArmedEnemy::isAttacking)
                .forEach(enemy -> {


            //If enemy collides with player
            if(enemy.getWeapon().isWeaponCollidedWithPlayer(player) && !player.isHasPlayerInjuring()){
                //System.out.println("collide col player");

                playerHurts(enemy.getWeapon().getWeaponType().getDamageType());

                //Player damage
                /*
                player.takeDamage(enemy.getWeapon().getWeaponType().getDamageType());

                if (player.getLivesLeft() <= 0){
                    System.out.println(GameStatus.GAME_OVER);
                }

                //Notify the changes to the view
                setChanged();
                notifyObservers(new PlayerTakeDamage(player.getPlayerDirection(), player.getTotalLives(), player.getLivesLeft()));

                 */

                //Reset enemy attack
                enemy.resetAttack();

                setChanged();
                notifyObservers(new RemoveWeapons(enemy.getWeapon()));


            }else if(enemy.getWeapon().isWeaponEndsAction(currentMap.getZone(player.getPosition().getZoneCoordinates()))){
                //System.out.println("termina azione");

                //Reset enemy attack
                enemy.resetAttack();

                //Notify observer
                setChanged();
                //si potrebbe anche far solo passare ID di weapon
                notifyObservers(new RemoveWeapons(enemy.getWeapon()));
            }else{
                //System.out.println("posizione weapon  " + enemy.getEnemyWeapon().getPosition() + " " + enemy.getEnemyWeapon().getWeaponDirection());

                //if(enemy.getEnemyWeapon() instanceof Boomerang bo)System.out.println("starting position " + bo.getStartingPosition());


                enemy.getWeapon().moveWeapon(currentMap.getZone(player.getPosition().getZoneCoordinates()));

                Attack at = new Attack(enemy.getWeapon());

                setChanged();
                notifyObservers(at);
            }




        });

    }

    /*
    public void moveWeapons(){
        List<Enemy> enemiesInCurrentZone = currentMap.getZone(player.getPosition().getZoneCoordinates()).getEnemies();

        enemiesInCurrentZone.stream().filter(Enemy::isAttacking).forEach(enemy -> {
            if (enemy.isAttacking()){

                if(enemy.getEnemyWeapon().getWeaponRange() > 0){
                    enemy.getEnemyWeapon().moveWeapon(currentMap.getZone(player.getPosition().getZoneCoordinates()));

                    setChanged();
                    notifyObservers(new Attack(enemy.getEnemyWeapon()));
                }else{
                    enemy.setAttacking(false);
                    enemy.getEnemyWeapon().setPosition(Position.clonePosition(enemy.getPosition()));
                    enemy.getEnemyWeapon().setWeaponRange(10);

                    List<Weapon> wep = new ArrayList<>();

                    wep.add(enemy.getEnemyWeapon());
                    setChanged();
                    notifyObservers(new RemoveWeapons(wep));

                }


            }
        });
    }

     */

    /*
        if (enemy.getEnemyAction() == Action.ATTACK ){
                //gorya poserebbe la sua arma se non la sta aspettando e se ce l'ha
                //generalmente qui si posa l'arma

                Weapon attackWeapon = enemy.enemyAttack();
                enemy.setEnemyAction(Action.WALK);

                if(attackWeapon != null){
                    setChanged();
                    notifyObservers(attackWeapon);
                }
                //System.out.println("attacco" + enemy.getEnemyID());

            }
     */



    /**
     * This method is triggered when you wish to initiate the player’s
     * attack action and carries out all the consequences thereof
     */
    public void playerAttack(){

       if (player.getPlayerWeapon() != null && !player.isAttacking() && !player.isWeaponThrowing()){

           player.attack(player.getPlayerDirection());

           //Store the enemy that was hit and killed in the variable
           Enemy removeEnemy = player.killedEnemy(currentMap);

           //if an enemy is dead
           if (removeEnemy != null){

               Position deathEnemyPosition = removeEnemy.getPosition();

               currentMap.addRupies(
                       removeEnemy.getAmountOfRupies(),
                       deathEnemyPosition
               );


               //remove enemy from current zone enemies list
               getCurrentMap().getZone(player.getPosition().getZoneCoordinates()).getEnemies().remove(removeEnemy);

               //Increment the player score
               player.setScore(player.getScore()+1);

               //Remove enemy from the view
               setChanged();
               notifyObservers(new EnemyDeath(removeEnemy, player.getScore(),deathEnemyPosition ));

               //Remove enemy weapon form view
                if (removeEnemy instanceof ArmedEnemy armedEnemy){
                    setChanged();
                    notifyObservers(new RemoveWeapons(armedEnemy.getWeapon()));
                }
           }

           PlayerAttack attack = new PlayerAttack(
                   player.getPlayerWeapon(),
                   player.getTotalLives() == player.getLivesLeft(),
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
            //System.out.println(player.getPlayerWeapon().getPosition());

            //for each enemy in the current zone
            currentPlayerZone.getEnemies().forEach(
                    (e)-> {

                        //if player weapon hit an enemy
                        if (player.getPlayerWeapon().getPosition().equals(e.getPosition())) {

                            //the enemy will lose life points
                            e.takeDamage(player.getPlayerWeapon().getAttackPoints());

                            //if enemy lost all lives
                            if (e.getLifePoints() <= 0) killedEnemy.add(e);

                            //The weapon throw ends
                            //player.endPlayerWeaponThrowing();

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

                Position deathEnemyPosition = killedEnemy.getFirst().getPosition();


                currentMap.addRupies(
                        killedEnemy.getFirst().getAmountOfRupies(),
                        deathEnemyPosition
                );

                //increment player score
                player.setScore(player.getScore()+1);

                //Remove enemy from the view
                setChanged();
                notifyObservers(new EnemyDeath(killedEnemy.getFirst(), player.getScore(), deathEnemyPosition));

                //Remove enemy weapon form view
                if (killedEnemy.getFirst() instanceof ArmedEnemy armedEnemy){
                    setChanged();
                    notifyObservers(new RemoveWeapons(armedEnemy.getWeapon()));
                }

            }


            //System.out.println(player.getPlayerWeapon().getPosition() + " " + nextPlayerWeaponCoordinates);

        /*
         If no enemy at the weapon’s current coordinates is hit, the next line of code is executed
         */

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

    public void playerHurts(DamageType damageType){
        //player.setHasPlayerInjuring(true);

        //Player damage
        player.takeDamage(damageType);

        if (player.getLivesLeft() <= 0){

            setChanged();
            notifyObservers(new PlayerTakeDamage(player.getPlayerDirection(), player.getTotalLives(), player.getLivesLeft()));

            setChanged();
            notifyObservers(GameStatus.GAME_OVER);

        }else{

            //Notify the changes to the view
            setChanged();
            notifyObservers(new PlayerTakeDamage(player.getPlayerDirection(), player.getTotalLives(), player.getLivesLeft()));

        }


    }




}
