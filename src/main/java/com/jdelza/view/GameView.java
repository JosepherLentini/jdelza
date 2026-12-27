package com.jdelza.view;

import com.jdelza.model.characters.Enemy;
import com.jdelza.model.entities.Coordinates;
import com.jdelza.model.items.Rupie;
import com.jdelza.model.weapons.Weapon;
import com.jdelza.utils.enums.*;
import com.jdelza.utils.events.*;
import com.jdelza.view.characters.EnemyView;

import com.jdelza.view.characters.*;
import com.jdelza.view.characters.PlayerView;
import com.jdelza.view.characters.TektiteView;
import com.jdelza.view.items_objects.ItemView;
import com.jdelza.view.overworld.Overworld;
import com.jdelza.view.screen.DungeonScreen;
import com.jdelza.view.screen.GameScreen;
import com.jdelza.view.screen.ShopScreen;
import javafx.animation.AnimationTimer;
import javafx.animation.ParallelTransition;
import javafx.animation.TranslateTransition;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

import java.util.*;
import java.util.List;


public class GameView extends Observable implements Observer{


    private GameScreen gamescreen;
    private PlayerView player;

    /**
     * GameView constructor
     */
    public GameView() {

        this.player = new PlayerView();
        this.gamescreen = new GameScreen(new Overworld(), player);

    }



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

                        gamescreen.getOverworldWrapper().getChildren().add(newEnemy);
                    }

                }
        );
    }


    //Get methods
    public GameScreen getGamescreen() {return gamescreen;}

    public void injuring(){

        //gamescreen.getPlayer().setInjuring(true);
        AnimationTimer injureAnimation = new AnimationTimer() {

            final long period = 200_000_000;
            final long end = 2_000_000_000;

            long current = 0;
            long start = 0;


            @Override
            public void handle(long l) {
                if (start == 0)start = l;

                if (l- start > end){
                    stop();

                    gamescreen.getPlayer().setTileImageView(gamescreen.getPlayer().getWalkingImage().get(gamescreen.getPlayer().getPlayerDirection())[0]);
                    //gamescreen.getPlayer().setInjuring(false);

                    setChanged();
                    notifyObservers(new PlayerTakeDamage(false));

                } else if(l - current > period){

                    player.changeInjureColor();
                    current = l;

                }
            }
        };

        injureAnimation.start();
    }

    public void playerViewAttack(Weapon weapon, boolean throwing){

        Directions direction = weapon.getWeaponDirection();
        player.attack(direction);

        AnimationTimer attackAnimation = new AnimationTimer() {

            final long period = 200_000_000;

            long current = 0;
            int count = 0;

            @Override
            public void handle(long l) {

                if (count == 0){
                    if(l - current > period){
                        changeHandle();
                        count ++;
                        current = l;

                        if (throwing && !gamescreen.getOverworldWrapper().getChildren().contains(player.getThrowingWeapon())){

                            player.addPlayerWeaponToTheScreen(gamescreen.getOverworldWrapper(), weapon);
                            setChanged();
                            notifyObservers(new SwordThrowing(direction, GameStatus.START));
                        }
                    }
                }else if(count > 0 && count < 3){
                    if(l - current > period){
                        changeHandle();
                        count ++;
                        current = l;
                    }

                }
                else{

                    stop();

                    player.endAttack();
                    setChanged();
                    notifyObservers(new PlayerAttack(weapon, throwing, GameStatus.END));
                }


            }

            private void changeHandle(){

                player.getPlayerSword().changeSwordImage(player.getSwordAttackImages().get(direction)[count]);
                player.setTileImageView(player.getPlayerAttackImages().get(direction)[count]);
            }

        };

        attackAnimation.start();

    }

    public void endMoveThrownWeaponView(){

        gamescreen.getPlayer().getThrowingWeapon().swordCollision(gamescreen.getOverworldWrapper(), player);

        setChanged();
        notifyObservers(new SwordThrowing(Directions.DOWN, GameStatus.END));

    }

    public void playerTakeItemAnimation(ItemType itemType){

        if(gamescreen.getCurrentEnvironment() instanceof ShopScreen sc){
            sc.removeShopItem();
            //player.takeItemAnimation(itemType);

            ItemView item = new ItemView(itemType);

            item.setLayoutY(-Dimensions.TILE_HEIGT.get()-10);

            player.takeItem(item);
            //player.setLayoutY( -Dimensions.TILE_HEIGT.get());

            TranslateTransition transition  = new TranslateTransition();
            transition.setNode(item);

            transition.setDuration(Duration.seconds(1));

            transition.play();

            transition.setOnFinished(e->{
                player.getChildren().remove(item);
                player.setTileImageView(player.getWalkingImage().get(Directions.DOWN)[0]);

                setChanged();
                notifyObservers(new PlayerTakeItem(itemType, GameStatus.END));

            });


        }

    }

    public void changeZone(Directions direction, Pane currentEnvironment, List<Enemy> enemies){

        int addPlayerPositionIfInDungeon = 0;

        if (currentEnvironment instanceof DungeonScreen){
            player.setOpacity(0);
            addPlayerPositionIfInDungeon = 1;
        }


        //Create traslate transitions
        TranslateTransition zoneSwitchTransition = new TranslateTransition();
        TranslateTransition playerSwitchTransition = new TranslateTransition();

        //Add node to transition
        zoneSwitchTransition.setNode(currentEnvironment);
        playerSwitchTransition.setNode(player);

        //Combine two transition witch works at the same time
        ParallelTransition parallel = new ParallelTransition(
                zoneSwitchTransition,playerSwitchTransition
        );

        switch (direction) {
            case UP:
                //World translation and player movement in tandem with the world
                zoneSwitchTransition.setToY(currentEnvironment.getTranslateY() + Dimensions.MAP_HEIGHT.get());
                playerSwitchTransition.setToY((Dimensions.ZONE_ROWS.get() - 1 - addPlayerPositionIfInDungeon) * player.getTileHeight() );

                break;

            case DOWN:
                //World translation and player movement in tandem with the world
                zoneSwitchTransition.setToY(currentEnvironment.getTranslateY() - Dimensions.MAP_HEIGHT.get());
                playerSwitchTransition.setToY(  addPlayerPositionIfInDungeon*player.getTileHeight());
                break;

            case LEFT:
                //World translation and player movement in tandem with the world
                zoneSwitchTransition.setToX(currentEnvironment.getTranslateX() + Dimensions.MAP_WIDTH.get());
                playerSwitchTransition.setToX((Dimensions.ZONE_COLUMNS.get() - 1 - addPlayerPositionIfInDungeon) * player.getTileWidth() );
                break;

            case RIGHT:
                //World translation and player movement in tandem with the world
                zoneSwitchTransition.setToX(currentEnvironment.getTranslateX() - Dimensions.MAP_WIDTH.get() );
                playerSwitchTransition.setToX(addPlayerPositionIfInDungeon*player.getTileWidth() );

                break;
        }

        //Transition duration
        zoneSwitchTransition.setDuration(Duration.millis(1000));
        playerSwitchTransition.setDuration(Duration.millis(1000));

        //Start transition
        parallel.play();

        //When transition ends
        parallel.setOnFinished(e-> {

            placeEnemiesInToTheMap(enemies);

            setChanged();
            notifyObservers(new ChangeZone(new Coordinates(0,0), direction, GameStatus.END));

            player.setOpacity(100);
            player.changeSprite(direction);

        });


    }

    public void playerDeath(){
        javafx.animation.AnimationTimer deadAnimation = new AnimationTimer() {

            int count = 1;
            long current = 0;
            final long period = 100_000_000;
            final String path = "com/jdelza/view/assets/death/DEATH_";

            @Override
            public void handle(long l) {

                if (l - current > period) {

                    if (count < 5){
                        gamescreen.getPlayer().getTileImageView().setImage(new Image(path+count+".png"));
                        current = l;
                        count++;

                    }else if(count < 100){
                        gamescreen.getOverworldWrapper().getChildren().remove(gamescreen.getPlayer());
                        getGamescreen().getGameOverStatus().addGameOverWord();

                        count++;
                    }
                    else {

                        setChanged();
                        notifyObservers(Events.GO_TO_GAME_OVER_MENU);

                        gamescreen.getGameOverStatus().getChildren().removeAll(gamescreen.getGameOverStatus().getGameOverWord(), gamescreen.getGameOverStatus().getBackGround());
                        gamescreen.getOverworldWrapper().getChildren().remove(gamescreen.getGameOverStatus());

                        stop();
                    }
                }
            }
        };

        deadAnimation.start();
    }


    public void gameOverEvents(){

        setChanged();
        notifyObservers(GameStatus.GAME_OVER);

        gamescreen.removeAllEnemies();
        gamescreen.removeAllWeapons();

        gamescreen.getOverworldWrapper().getChildren().remove(player);
        gamescreen.getOverworldWrapper().getChildren().add(gamescreen.getGameOverStatus());
        gamescreen.getOverworldWrapper().getChildren().add(player);

        AnimationTimer gameOverAnimation = new AnimationTimer() {

            int times = 3;
            int direction = 0;
            long current = 0;
            final long period = 200_000_000;

            @Override
            public void handle(long l) {

                if (l - current > period) {
                    if (times <= 0) {

                        playerDeath();
                        stop();
                    }
                    else {animation(); current = l;}

                }
            }

            public void animation(){

                if(direction >= 4){
                    direction = 0;
                    times--;
                }

                switch (direction){
                    case 0 -> gamescreen.getPlayer().setTileImageView(gamescreen.getPlayer().getWalkingImage().get(Directions.DOWN)[0]);
                    case 1 -> gamescreen.getPlayer().setTileImageView(gamescreen.getPlayer().getWalkingImage().get(Directions.LEFT)[0]);
                    case 2 -> gamescreen.getPlayer().setTileImageView(gamescreen.getPlayer().getWalkingImage().get(Directions.UP)[0]);
                    case 3 -> gamescreen.getPlayer().setTileImageView(gamescreen.getPlayer().getWalkingImage().get(Directions.RIGHT)[0]);
                }

                direction++;
            }

        };
        gamescreen.getGameOverStatus().gameOverAnimation();
        gameOverAnimation.start();
    }



    @Override
    public void update(Observable o, Object arg) {

        if (arg instanceof InitializeGame ig){

            placeEnemiesInToTheMap(ig.getStartMapEnemies());
            gamescreen.startGameView(ig.getPlayer());
        }

        if(arg instanceof ContinueTheGame continueTheGame){
            gamescreen.setCurrentEnvironment(gamescreen.getOverworld());

            gamescreen.getOverworldWrapper().getChildren().remove(gamescreen.getGameOverStatus());

            gamescreen.getOverworldWrapper().getChildren().remove(gamescreen.getCurrentEnvironment());
            gamescreen.getOverworldWrapper().getChildren().add(gamescreen.getOverworld());

            gamescreen.getStatusBar().getStatusMap().drawMap(
                    Dimensions.MAP_ROWS.get(),
                    Dimensions.MAP_COLUMNS.get(),
                    continueTheGame.getPlayer().getPosition().getZoneCoordinates().getX(),
                    continueTheGame.getPlayer().getPosition().getZoneCoordinates().getY()
            );

            placeEnemiesInToTheMap(continueTheGame.getEnemies());

            gamescreen.getPlayer().getTileImageView().setImage(gamescreen.getPlayer().getWalkingImage().get(continueTheGame.getPlayer().getPlayerDirection())[0]);
            gamescreen.getOverworldWrapper().getChildren().add(gamescreen.getPlayer());


            gamescreen.mapPlacement(continueTheGame.getPlayer().getPosition());
            gamescreen.playerPlacement(continueTheGame.getPlayer().getPosition());
            gamescreen.getStatusBar().getStatusLifeBar().drawHearts(continueTheGame.getPlayer().getTotalLives(),continueTheGame.getPlayer().getLivesLeft());
            gamescreen.getStatusBar().getItemsBar().getRupie().incrementItemQuantity(continueTheGame.getPlayer().getPlayerRupie().getQuantity());

        }

        if (arg instanceof PlayerMovement pm){gamescreen.movePlayer(pm);}

        if (arg instanceof WalkMovement walkMovement){player.changeSprite(walkMovement.getDirection());}

        if (arg instanceof ChangeZone cz){
            gamescreen.removeEnemyWeapon();
            gamescreen.removeAllEnemies();
            changeZone(cz.getDirection(), gamescreen.getCurrentEnvironment(), cz.getStartMapEnemies());
            gamescreen.getStatusBar().getStatusMap().moveIndicatorToCurrentPlayerPosition(cz.getZonePosition().getY(), cz.getZonePosition().getX());
        }

        if (arg instanceof EnemyMovement em){
            //gamescreen.moveEnemies(em.getEnemies());
            gamescreen.moveEnemy(em.getEnemy());
        }
        else if (arg instanceof Attack a){getGamescreen().moveEnemyWeapon(a.getWeapon());}
        else if(arg instanceof AddEnemyWeapon addEnemyWeapon){
            gamescreen.addWeapon(addEnemyWeapon.getEnemyWeapon(), addEnemyWeapon.getEnemyID());
        }
        else if (arg instanceof RemoveWeapons remove) {gamescreen.removeEnemyWeapon(remove.getDeleteWeapon());}

        if(arg instanceof PlayerTakeDamage pc){
            injuring();
            gamescreen.getStatusBar().getStatusLifeBar().drawHearts(pc.getTotalLives(), pc.getLivesLeft());
        }

        if(arg instanceof PlayerAttack pa){playerViewAttack(pa.getPlayerWeapon(), pa.isThrowWeapon());}

        if (arg instanceof SwordThrowing) {
            SwordThrowing s = (SwordThrowing) arg;
            if (s.getStatus() == GameStatus.END){
                endMoveThrownWeaponView();
            }else{
                player.moveThrownWeaponView(s.getDirection());
            }

        }

        if(arg instanceof EnemyDeath ed){
            gamescreen.removeDeadEnemies(ed.getDeathEnemy());
            gamescreen.getStatusBar().getStatusScoreBar().incrementPlayerScore(ed.getPlayerScore());
            gamescreen.addItemInToTheMap(ed.getDeathEnemyPosition(), ItemType.RUPEE);
        }

        if (arg instanceof EnterEnvironment env){

            gamescreen.removeEnemyWeapon();
            gamescreen.removeAllEnemies();

            switch (env.getEnvironmentType()){
                case SHOP -> {
                    EnterTheShop esh = (EnterTheShop) env;
                    gamescreen.enterTheShopView(esh.getPlayerEntryPosition(), esh.getNpcType(), esh.getItemType(), esh.getPlayerDirection(), esh.getCost());
                    gamescreen.getStatusBar().getStatusMap().drawMap(
                            env.getEnvironmentRows(),
                            env.getEnvironmentColumns(),
                            esh.getPlayerEntryPosition().getZoneCoordinates().getX(),
                            esh.getPlayerEntryPosition().getZoneCoordinates().getY()
                    );
                }
                case DUNGEON -> {

                    EnterDungeon edu = (EnterDungeon) env;
                    gamescreen.enterDungeon(edu.getEntryPosition(), edu.getDungeonLevel(), edu.getPlayerDirection(), edu.getYLength(), edu.getXLength());
                    gamescreen.getStatusBar().getStatusMap().drawMap(
                            env.getEnvironmentRows(),
                            env.getEnvironmentColumns(),
                            edu.getEntryPosition().getZoneCoordinates().getX(),
                            edu.getEntryPosition().getZoneCoordinates().getY()
                    );

                    if(edu.getClosedDoorZone() != null){
                        DungeonScreen currentDungeon = (DungeonScreen)gamescreen.getCurrentEnvironment();
                        currentDungeon.drawClosedDoor(edu.getDungeonLevel(), edu.getClosedDoorZone().getX(), edu.getClosedDoorZone().getY());
                    }

                }
                case OVERWORLD -> {

                    EnterOverworld eov = (EnterOverworld) env;
                    gamescreen.enterOverworld(eov.getPlayerEntryPosition(), eov.getPlayerDirection());
                    gamescreen.getStatusBar().getStatusMap().drawMap(
                            env.getEnvironmentRows(),
                            env.getEnvironmentColumns(),
                            eov.getPlayerEntryPosition().getZoneCoordinates().getX(),
                            eov.getPlayerEntryPosition().getZoneCoordinates().getY()
                    );
                }
            }
            placeEnemiesInToTheMap(env.getEnemies());
        }

        if (arg instanceof PlayerTakeItem pti){

            if (pti.isShop()) {
                if(pti.getItem() == ItemType.SWORD){

                    gamescreen.getStatusBar().getStatusWeaponBar().addSword();
                }else{
                    playerTakeItemAnimation(pti.getItem());
                }
                playerTakeItemAnimation(pti.getItem());

            }else{
                gamescreen.deleteItem(pti.getPosition());

            }
        }

        if (arg instanceof DeleteItems di){gamescreen.deleteItem(di.getItemPosition());}

        if (arg instanceof BuyItemEvent buyItemEvent){gamescreen.getStatusBar().getItemsBar().getRupie().incrementItemQuantity(buyItemEvent.getRemainingRupies());}

        if (arg instanceof IncrementItems incItem){

            switch(incItem.getItemType()){
                case LIFE -> gamescreen.getStatusBar().getStatusLifeBar().drawHearts(incItem.getMaxQuantity(), incItem.getFinalItemQuantity());
                case RUPEE -> gamescreen.getStatusBar().getItemsBar().getRupie().incrementItemQuantity((int)incItem.getFinalItemQuantity());
                case KEY -> gamescreen.getStatusBar().getItemsBar().getKey().incrementItemQuantity((int)incItem.getFinalItemQuantity());

            }
        }

        if(arg instanceof GameStatus gameStatus){
            if(gameStatus == GameStatus.GAME_OVER) {
                gameOverEvents();
            }
            else gamescreen.pauseTheGameView(gameStatus);

        }

        if (arg == Events.RETRY){
            gamescreen.getGameOverStatus().getChildren().removeAll(gamescreen.getGameOverStatus().getGameOverWord(), gamescreen.getGameOverStatus().getBackGround());
            gamescreen.getOverworldWrapper().getChildren().remove(gamescreen.getGameOverStatus());

        }

        if (arg == Events.OPEN_DUNGEON_DOOR){
            DungeonScreen dungeon = (DungeonScreen) gamescreen.getCurrentEnvironment();
            dungeon.removeClosedDoor();
        }

        if(arg instanceof PlaceItemToTheMap placeItem){
            System.out.println("mi sa che la sta collocando");
            gamescreen.addItemInToTheMap(placeItem.getItemPosition(), placeItem.getItemType());
        }

    }


}


