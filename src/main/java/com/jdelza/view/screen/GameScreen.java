package com.jdelza.view.screen;

import com.jdelza.model.characters.Enemy;
import com.jdelza.model.characters.Player;
import com.jdelza.model.entities.Position;
import com.jdelza.model.weapons.Weapon;
import com.jdelza.utils.enums.*;
import com.jdelza.utils.events.ContinueTheGame;
import com.jdelza.utils.events.EnemyDeath;
import com.jdelza.utils.events.IncrementItems;
import com.jdelza.utils.events.PlayerMovement;
import com.jdelza.view.AudioManager;
import com.jdelza.view.characters.*;
import com.jdelza.view.items_objects.ItemView;
import com.jdelza.view.status.GameOverStatus;
import com.jdelza.view.status.StatusBar;
import com.jdelza.view.weapons.BoomerangView;
import com.jdelza.view.weapons.RockView;
import com.jdelza.view.weapons.WeaponView;
import com.jdelza.view.overworld.Overworld;
import javafx.animation.TranslateTransition;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.*;
import javafx.util.Duration;
import java.util.ArrayList;
import java.util.List;

import static com.jdelza.utils.enums.ItemType.*;


/**
 * This class represents the graphics for the game screen.
 * It therefore handles the animations for everything that happens during a match.
 */
public class GameScreen extends VBox {

    private final int gameScreenHeight = Dimensions.RENDER_SCREEN_HEIGHT.get();
    private final int gameScreenWidth = Dimensions.RENDER_SCREEN_WIDTH.get();

    //Main game screen components
    private final Overworld overworld;        //This is the container of overwold class (not Overwolrd class)
    private final StatusBar statusBar;

    //environment
    private Pane currentEnvironment;

    //Player
    private final PlayerView player;  //player view

    //Overworld
    private final Pane overworldWrapper;

    //Game over panel
    private final GameOverStatus gameOverStatus;

    /**
     * GameScreen constructor
     *
     * @param overworld   //current overworld instance
     * @param player      //current view player instance
     */
    public GameScreen(Overworld overworld, PlayerView player) {
        //Main game screen components
        this.statusBar = new StatusBar();
        this.overworld = overworld;

        //Player
        this.player = player;

        //Overworld
        this.overworldWrapper = new Pane(overworld);

        //environment
        this.currentEnvironment = overworld;

        //Game over
        this.gameOverStatus = new GameOverStatus();


        this.setMinSize(gameScreenWidth, gameScreenHeight);
        this.setPrefSize(gameScreenWidth, gameScreenHeight);
        this.setMaxSize(gameScreenWidth, gameScreenHeight);

        //LEGGE GLI EVENTI PRIMA DEL COMPONENTE WRAPPER
        this.setFocusTraversable(true);
        this.requestFocus();

        //Rectancle clip
        Rectangle overwoldClip = new Rectangle(gameScreenWidth, Dimensions.MAP_HEIGHT.get());


        //OverwoldWrapper contains overwold
        overworldWrapper.setPrefSize(gameScreenWidth, Dimensions.MAP_HEIGHT.get());
        overworldWrapper.setMinSize(gameScreenWidth, Dimensions.MAP_HEIGHT.get());
        overworldWrapper.setMaxSize(gameScreenWidth, Dimensions.MAP_HEIGHT.get());
        overworldWrapper.setClip(overwoldClip);
        //overworldWrapper.getChildren().add(player);

        Pane p = new Pane();

        p.setPrefSize(gameScreenWidth, 208);

        //If you set minimum and maximum dimensions, the component will not adapt to its parent
        p.setMinSize(gameScreenWidth, 208);
        p.setMaxSize(gameScreenWidth, 208);


        this.getChildren().addAll(this.statusBar, overworldWrapper);
        //this.getChildren().addAll(p, new ShopScreen(player));

        Rectangle clip = new Rectangle(gameScreenWidth, gameScreenHeight);
        this.setClip(clip);

    }

    //Get methods
    public PlayerView getPlayer() {
        return player;
    }
    public Overworld getOverworld() {
        return overworld;
    }
    public Pane getOverworldWrapper() {
        return overworldWrapper;
    }
    public Pane getCurrentEnvironment() {return currentEnvironment;}
    public StatusBar getStatusBar() {return statusBar;}
    public GameOverStatus getGameOverStatus() {return gameOverStatus;}

    //Set methods
    public void setCurrentEnvironment(Pane currentEnvironment) {
        this.currentEnvironment = currentEnvironment;
    }


    /**
     * This method sets the starting graphics for a game
     * @param player player
     */
    public void startGameView(Player player){

        //Set environment to overwold
        setCurrentEnvironment(getOverworld());
        getOverworldWrapper().getChildren().remove(getCurrentEnvironment());
        getOverworldWrapper().getChildren().add(getOverworld());

        //Place the map at the correct position
        mapPlacement(player.getPosition());

        //Reset player image
        //getPlayer().changePlayerImageView(player.getPlayerDirection());
        getPlayer().changePlayerImageView(player.getDirection());

        //add player if not removed
        if(!getOverworldWrapper().getChildren().contains(getPlayer())){
            getOverworldWrapper().getChildren().add(getPlayer());
        }

        //Place the player at current position
        playerPlacement(player.getPosition());

        //reset status bar map
        getStatusBar().getStatusMap().drawMap(
                Dimensions.MAP_ROWS.get(),
                Dimensions.MAP_COLUMNS.get(),
                player.getPosition().getZoneCoordinates().getX(),
                player.getPosition().getZoneCoordinates().getY()
        );

        //Reset status bar lives
        getStatusBar().getStatusLifeBar().drawHearts(player.getTotalLives(), /*player.getLivesLeft()*/ player.getLives());

        //reset status bar weapon
        if(player.getPlayerWeapon() == null){
            getStatusBar().getStatusWeaponBar().removeSword();
        }else{
            getStatusBar().getStatusWeaponBar().addSword();
        }

        //Reset status bar rupies
        getStatusBar().getItemsBar().getRupie().changeItemQuantity(player.getPlayerRupie().getQuantity());

        //Reset status bar score
        getStatusBar().getStatusScoreBar().drawPlayerScore(player.getScore());
    }


    /**
     * Player movement and zone changing
     * @param playerMovement is the player move event
     */
    public void movePlayer(PlayerMovement playerMovement) {

        Directions dir = playerMovement.getDirection();

            getPlayer().setPlayerDirection(dir);
            //Create transition
            TranslateTransition transition = new TranslateTransition();
            transition.setNode(player);


            if (playerMovement.isInjuring()){
                //player.playerInjured(playerMovement.getDirection());

                player.changeSpriteWhileInjuring(playerMovement.getDirection());


            }else{
                player.changeSprite(playerMovement.getDirection());
            }

            switch (dir) {
                //Move the player in the indicated direction; translate the player by a certain distance
                case UP:
                    transition.setByY(-player.getHeight());
                    break;
                case DOWN:
                    transition.setByY(+player.getHeight());
                    break;
                case LEFT:
                    transition.setByX(-player.getWidth());
                    break;
                case RIGHT:
                    transition.setByX(+player.getWidth());
                    break;
            }

            //Setting transition duration
            transition.setDuration(Duration.millis(160));

            //Start transition
            transition.play();

    }

    /**
     * This method moves an enemy to the specified cell
     * @param enemy enemy
     */
    public void moveEnemy(Enemy enemy) {
        if (enemy == null) {
            return;
        }

        EnemyView enemyView = getEnemyViewById(enemy.getEnemyID());

        if (enemyView != null) {

            if (!(enemyView instanceof TektiteView)) {
                enemyView.setEnemyDirection(/*enemy.getEnemyDirection()*/enemy.getDirection());
            }

            int x = enemyView.getTileWidth() * enemy.getPosition().getCellCoordinates().getX();
            int y = enemyView.getTileHeight() * enemy.getPosition().getCellCoordinates().getY();

            double durationMs = (enemyView instanceof TektiteView) ? 300.0 : 250.0;
            TranslateTransition transition = new TranslateTransition(Duration.millis(durationMs), enemyView);
            transition.setToX(x);
            transition.setToY(y);
            transition.play();
        }
    }



    /**
     * This method is used to place a group of enemies on the map
     * @param enemies enemies
     */
    public void placeEnemiesInToTheMap(List<Enemy> enemies){
        enemies.forEach(
                enemy -> {
                    EnemyView newEnemy = null;

                    int x = enemy.getPosition().getCellCoordinates().getX()*Dimensions.TILE_WIDTH.get();
                    int y = enemy.getPosition().getCellCoordinates().getY()*Dimensions.TILE_HEIGT.get();

                    switch (enemy.getEnemyType()){
                        case OCTOROK -> newEnemy = new OctorockView(enemy.getEnemyID());
                        case TEKTITE -> newEnemy = new TektiteView(enemy.getEnemyID());
                        case GORYA -> newEnemy = new GoryaView(enemy.getEnemyID());
                    }

                    if (newEnemy != null){
                        newEnemy.setTranslateY(y);
                        newEnemy.setTranslateX(x);

                        getOverworldWrapper().getChildren().add(newEnemy);
                    }

                }
        );
    }


    /**
     * This method adds an enemy’s weapon to the screen
     * @param weapon weapon
     * @param enemyWeaponId weapon id
     */
    public void addWeapon(Weapon weapon, String enemyWeaponId){

      getEnemyViewById(enemyWeaponId).setEnemyDirection(weapon.getWeaponDirection());

      WeaponView weaponView = null;

      switch (weapon.getWeaponType()){
          case ROCK -> weaponView  = new RockView(weapon.getWeaponID());
          case BOOMERANG -> weaponView = new BoomerangView(weapon.getWeaponID());
      }


        int x = weapon.getPosition().getCellCoordinates().getX();
        int y = weapon.getPosition().getCellCoordinates().getY();

      weaponView.setTranslateX(Dimensions.TILE_WIDTH.get()*x);
      weaponView.setTranslateY(Dimensions.TILE_HEIGT.get()*y);


        overworldWrapper.getChildren().add(weaponView);
  }

    /**
     * This method moves an enemy’s weapon according to its movement type
     * @param weapon weapon
     */
    public void moveEnemyWeapon(Weapon weapon){
        if (weapon == null) {
            return;
        }

        WeaponView weaponView = overworldWrapper.getChildren().stream()
                .filter(node -> node instanceof WeaponView)
                .map(node -> (WeaponView) node)
                .filter(wv -> wv.getWeaponID().equals(weapon.getWeaponID()))
                .findFirst()
                .orElse(null);



        if (weaponView != null) {

            TranslateTransition transition = new TranslateTransition(Duration.millis(100), weaponView);
            switch (weapon.getWeaponDirection()) {
                case UP -> transition.setByY(-Dimensions.TILE_HEIGT.get());
                case DOWN -> transition.setByY(Dimensions.TILE_HEIGT.get());
                case LEFT -> transition.setByX(-Dimensions.TILE_WIDTH.get());
                case RIGHT -> transition.setByX(Dimensions.TILE_WIDTH.get());
            }
            transition.play();
        }
    }


    /**
     * This function allows you to remove the required weapons
     * @param weapon     weapon from model
     */
    public void removeEnemyWeapon(Weapon weapon){
        WeaponView weaponToRemove = overworldWrapper.getChildren().stream()
                .filter(node -> node instanceof WeaponView)
                .map(node -> (WeaponView)node)
                .filter(weaponView -> weaponView.getWeaponID().equals(weapon.getWeaponID())).findFirst().orElse(null);

        if(weaponToRemove != null) overworldWrapper.getChildren().remove(weaponToRemove);


    }

    /**
     * This method removes an enemy’s weapon from the screen
     */
    public void removeEnemyWeapon(){

        List<WeaponView> removeWeaponViews = new ArrayList<>();
        overworldWrapper.getChildren().forEach(node-> {
            //cast node into a weapon
            if (node instanceof WeaponView) {
                WeaponView w = (WeaponView)node;
                //Add to the list of enemies to be removed

                    removeWeaponViews.add(w);

            }
        });
        if (!removeWeaponViews.isEmpty()){overworldWrapper.getChildren().removeAll(removeWeaponViews);}
    }

    /**
     * It takes the enemy as input from the model that is to be removed and removes it from the view
     * @param deathEnemy       enemy from model
     */
    public void removeDeadEnemies(Enemy deathEnemy){

        //Find the corresponding enemy by ID
        EnemyView deadEnemyView = getEnemyViewById(deathEnemy.getEnemyID());


        //if enemy from model and EnemyView aren't null
        if(deathEnemy != null && deadEnemyView != null){
            //Set enemy status to dead

            //Call enemy death animation
            //deadEnemyView.enemyDeath(overworldWrapper);
            deadEnemyView.deathAnimation(overworldWrapper);

        }


    }

    /**
     * This method removes all enemies from the map on the screen
     */
    public void removeAllEnemies(){

        List<EnemyView> enemies = new ArrayList<>();
        overworldWrapper.getChildren().forEach(node -> {
            if (node instanceof EnemyView)enemies.add((EnemyView) node);
        });
        overworldWrapper.getChildren().removeAll(enemies);
    }

    /**
     * This method triggers graphical events when an enemy dies
     * @param enemyDeath enemy death class event
     */
    public void enemyDeath(EnemyDeath enemyDeath){
        removeDeadEnemies(enemyDeath.getDeathEnemy());
        getStatusBar().getStatusScoreBar().drawPlayerScore(enemyDeath.getPlayerScore());
        addItemInToTheMap(enemyDeath.getDeathEnemyPosition(), RUPEE);
    }

    /**
     * This method removes all enemies weapons from the map on the screen
     */
    public void removeAllWeapons(){
        List<WeaponView> weapons = new ArrayList<>();

        overworldWrapper.getChildren().forEach(node -> {
            if (node instanceof WeaponView)weapons.add((WeaponView) node);
        });
        overworldWrapper.getChildren().removeAll(weapons);
    }

    /**
     * This method changes the screen to show the overworld
     * @param position overworld position
     * @param direction player direction
     */
    public void enterOverworld(Position position, Directions direction){

        if(currentEnvironment instanceof DungeonScreen){
            AudioManager.getInstance().getSoundTrackClip().close();
            AudioManager.getInstance().playSoundtrack("src/main/java/com/jdelza/view/assets/audio_sample/overworld.wav");
        }

        getOverworldWrapper().getChildren().remove(getCurrentEnvironment());
        getOverworldWrapper().getChildren().add(getOverworld());
        setCurrentEnvironment(getOverworld());

        overworld.changeOverWorldPosition(position);
        getOverworldWrapper().getChildren().remove(player);
        player.playerChangePosition(position);
        getOverworldWrapper().getChildren().add(player);

        player.changePlayerDirection(direction);

    }

    /**
     * This method changes the screen to show the shop
     * @param playerEntryPosition entry position
     * @param npcType npc
     * @param itemType item
     * @param direction player direction
     * @param itemCost price of the item
     */
    public void enterTheShopView(Position playerEntryPosition, NPCType npcType, ItemType itemType, Directions direction, int itemCost){

        Pane newEnvironment = new ShopScreen(npcType, itemType);

        ShopScreen env = (ShopScreen)newEnvironment;
        env.drawCost(itemCost);
        getOverworldWrapper().getChildren().remove(getOverworld());
        getOverworldWrapper().getChildren().add(newEnvironment);
        setCurrentEnvironment(newEnvironment);

        overworldWrapper.getChildren().remove(player);
        player.playerChangePosition(playerEntryPosition);
        overworldWrapper.getChildren().add(player);

        player.changePlayerDirection(direction);
    }

    /**
     * This method changes the screen to show the dungeon
     * @param playerEntryPosition entry position
     * @param dungeonLevel level
     * @param direction player direction
     * @param YLength dungeon height
     * @param XLength dungeon width
     */
    public void enterDungeon(Position playerEntryPosition, Level dungeonLevel, Directions direction, int YLength, int XLength){

        Pane newEnvironment = new DungeonScreen(dungeonLevel, YLength, XLength);

        getOverworldWrapper().getChildren().remove(getOverworld());
        getOverworldWrapper().getChildren().add(newEnvironment);
        setCurrentEnvironment(newEnvironment);

        currentEnvironment.setTranslateX(-playerEntryPosition.getZoneCoordinates().getX()*Dimensions.MAP_WIDTH.get());
        currentEnvironment.setTranslateY(-playerEntryPosition.getZoneCoordinates().getY()*Dimensions.MAP_HEIGHT.get());


        overworldWrapper.getChildren().remove(player);
        player.playerChangePosition(playerEntryPosition);
        overworldWrapper.getChildren().add(player);

        player.changePlayerDirection(direction);

    }

    /**
     * This method adds an item to the screen
     * @param position item position
     * @param itemType item
     */
    public void addItemInToTheMap(Position position, ItemType itemType){

        ItemView itemView = new ItemView(itemType);

        int x = position.getZoneCoordinates().getX() * Dimensions.MAP_COLUMNS.get();
        int y = position.getZoneCoordinates().getY() * Dimensions.MAP_ROWS.get();


        itemView.setLayoutY(position.getCellCoordinates().getY()*Dimensions.TILE_HEIGT.get());
        itemView.setLayoutX(position.getCellCoordinates().getX()*Dimensions.TILE_WIDTH.get());

        overworldWrapper.getChildren().add(itemView);
        itemView.toFront();
    }

    /**
     * This method sets the new quantity of an item
     * @param incItem event
     */
    public void incrementItem(IncrementItems incItem){
        switch(incItem.getItemType()){
            case LIFE -> getStatusBar().getStatusLifeBar().drawHearts(incItem.getMaxQuantity(), incItem.getFinalItemQuantity());
            case RUPEE -> getStatusBar().getItemsBar().getRupie().changeItemQuantity((int)incItem.getFinalItemQuantity());
            case KEY -> getStatusBar().getItemsBar().getKey().changeItemQuantity((int)incItem.getFinalItemQuantity());

        }
    }

    /**
     * This method removes an item from the screen
     * @param position
     */
    public void deleteItem(Position position){

            List<ItemView> items = new ArrayList<>();

            if (position != null) {
                int y = position.getCellCoordinates().getY()*Dimensions.TILE_HEIGT.get();
                int x = position.getCellCoordinates().getX()*Dimensions.TILE_WIDTH.get();

                overworldWrapper.getChildren().stream().filter(
                        node -> node.getLayoutX() == x && node.getLayoutY() == y && node instanceof ItemView

                ).map(
                        node -> (ItemView)node
                ).forEach(
                        items::add
                );
            }

            overworldWrapper.getChildren().removeAll(items);
    }

    /**
     * This method stops all player animations because the game has been paused
     * @param gameStatus status
     */
    public void pauseTheGameView(GameStatus gameStatus){

        if (gameStatus == GameStatus.PAUSE){
            AudioManager.getInstance().getSoundTrackClip().stop();

        }else{
            AudioManager.getInstance().getSoundTrackClip().start();
        }


        overworldWrapper.getChildren().stream()
                .filter(node -> node instanceof EnemyView)
                .map(node -> (EnemyView)node).forEach(enemyView -> {
                    //
                    switch (gameStatus){
                        case PAUSE -> {
                            enemyView.getMovementAnimation().stop();


                        }
                        case PLAY -> {
                            enemyView.getMovementAnimation().start();

                        }
                    }
                });
    }

    /**
     * This method runs all the graphical animations when ‘continue the game’ is selected
     * @param continueTheGame event
     */
    public void continueTheGame(ContinueTheGame continueTheGame){

        AudioManager.getInstance().getSoundTrackClip().close();
        AudioManager.getInstance().playSoundtrack("src/main/java/com/jdelza/view/assets/audio_sample/overworld.wav");

        setCurrentEnvironment(getOverworld());

        getOverworldWrapper().getChildren().remove(getGameOverStatus());

        getOverworldWrapper().getChildren().remove(getCurrentEnvironment());
        getOverworldWrapper().getChildren().add(getOverworld());

        getStatusBar().getStatusMap().drawMap(
                Dimensions.MAP_ROWS.get(),
                Dimensions.MAP_COLUMNS.get(),
                continueTheGame.getPlayer().getPosition().getZoneCoordinates().getX(),
                continueTheGame.getPlayer().getPosition().getZoneCoordinates().getY()
        );

        placeEnemiesInToTheMap(continueTheGame.getEnemies());


        getPlayer().getTileImageView().setImage(getPlayer().getWalkingImage().get(continueTheGame.getPlayer().getDirection())[0]);
        getOverworldWrapper().getChildren().add(getPlayer());


        mapPlacement(continueTheGame.getPlayer().getPosition());
        playerPlacement(continueTheGame.getPlayer().getPosition());
        getStatusBar().getStatusLifeBar().drawHearts(continueTheGame.getPlayer().getTotalLives(),continueTheGame.getPlayer().getLives());
        getStatusBar().getItemsBar().getRupie().changeItemQuantity(continueTheGame.getPlayer().getPlayerRupie().getQuantity());
        getStatusBar().getItemsBar().getKey().changeItemQuantity(continueTheGame.getPlayer().getPlayerKey().getQuantity());
    }

    /**
     * This method is used to get enemy view using the id
     * @param id
     * @return
     */
    private EnemyView getEnemyViewById(String id){
        return overworldWrapper.getChildren().stream()
                .filter(n -> n instanceof EnemyView)               //filter by enemy in the view
                .map(n -> (EnemyView) n)                            //Cast it into an EnemyView
                .filter(ne -> ne.getId().equals(id))  //filter by id
                .findFirst()
                .orElse(null);

    }


    /**
     * Set map position to visualize correct current zone
     * @param mapPosition player position
     */
    public void mapPlacement(Position mapPosition){

        getOverworld().setTranslateX(-mapPosition.getZoneCoordinates().getX() * Dimensions.MAP_WIDTH.get());
        getOverworld().setTranslateY(-mapPosition.getZoneCoordinates().getY() * Dimensions.MAP_HEIGHT.get());

    }

    /**
     * Draw the player at the current position on the screen
     * @param playerPosition player position
     */
    public void playerPlacement(Position playerPosition){
        getPlayer().setTranslateX(getPlayer().getTileWidth()  * playerPosition.getCellCoordinates().getX());
        getPlayer().setTranslateY(getPlayer().getTileHeight() * playerPosition.getCellCoordinates().getY());

    }

}
