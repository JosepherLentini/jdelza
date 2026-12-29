package com.jdelza.model.world;

import com.jdelza.model.entities.Coordinates;
import com.jdelza.model.entities.Position;
import com.jdelza.model.items.Item;
import com.jdelza.model.items.Life;
import com.jdelza.model.items.Sword;
import com.jdelza.utils.enums.Directions;
import com.jdelza.utils.enums.EnvironmentType;
import com.jdelza.utils.enums.ItemType;
import com.jdelza.utils.enums.NPCType;
import com.jdelza.utils.interfaces.Buyable;
import com.jdelza.utils.interfaces.Environment;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 * This class represent the game shop.
 * The structure of the shop is similar to a GameMap class.
 */
public class ShopMap extends GameMap implements Environment {

    //shopMap position
    private Position shopMapPosition;

    //shopMap exit
    private Position entryExitPosition;

    private List<Position> exitPositions;

    //NPC
    private NPCType npcType;

    //Item
    private ItemType itemType;

    //Exit direction
    private final Directions exitDirection = Directions.DOWN;

    //Cost
    private int cost;


    public ShopMap(Position shopMapPosition, NPCType npc, Item item) {

        this.shopMapPosition = shopMapPosition;
        this.npcType = npc;
        this.itemType = item.getItemType();

        if (item instanceof Buyable buyable){
            this.cost = buyable.getCost();
        }


        //exit coordinates
        this.entryExitPosition = new Position(new Coordinates(0,0), new Coordinates(7,10));


        super.map = new Zone[1][1];
        Coordinates zoneCoordinates = new Coordinates(0,0);

        super.map[0][0] = new Zone(zoneCoordinates);

        //!!!BISOGNA SETTARE ANCHE ENVIRONMENT DI RITORNO QUANDO SI ESCE DA UNO SHOP O DA UN DUNGEON !!!
        //getMap()[0][0].getTile(new Coordinates(7,10)).setEnvironment(overworld);
        //getMap()[0][0].getTile(new Coordinates(8,10)).setEnvironment(overworld);

        exitPositions =  new ArrayList<>(List.of(
                new Position(new Coordinates(0,0), new Coordinates(7, 10)),
                new Position(new Coordinates(0,0), new Coordinates(8, 10))
        ));


        addItemIntoTheShop(itemType);

        setLogicMap();
    }

    //Get methods
    public Directions getExitDirection() {return exitDirection;}


    @Override
    public void setLogicMap() {

        String logicMapPath = "src/main/java/com/jdelza/model/model_game_constructions/Shop_walkable.txt";
        List<List<Integer>> logicMap = new ArrayList<>();
        String[][] loma = new String[11][16];

        File myObj = new File(logicMapPath);

        try (Scanner myReader = new Scanner(myObj)) {
            int y = 0;

            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();

                loma[y] = data.split("");
                y++;

            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }


        for (int y = 0; y<11; y++){
            for (int x = 0; x<16; x++){
                super.getMap()[0][0].getZone()[y][x].setWalkable(loma[y][x].equals("0"));
            }
        }

    }

    //Get methods
    public Position getEntryExitPortal() {return entryExitPosition;}
    public NPCType getNpcType() {return npcType;}
    public ItemType getItemType() {

        if (getMap()[0][0].getTile(new Coordinates(7,5)).getItem() != null){
            return getMap()[0][0].getTile(new Coordinates(7,5)).getItem().getItemType();
        }
        return null;

    }
    public int getCost() {return cost;}

    //Set methods
    public void setEntryExitPosition(Position entryExitPosition) {this.entryExitPosition = entryExitPosition;}
    public void setNpcType(NPCType npcType) {this.npcType = npcType;}
    public void setItemType(ItemType itemType) {this.itemType = itemType;}


    public void removeItem(){
        Arrays.stream(getMap()[0][0].getZone()).flatMap(Arrays::stream).forEach(tile -> tile.setItem(null));
        //Arrays.stream(getMap()[0][0].getZone()).flatMap(Arrays::stream).forEach(tile -> tile.getCellItems().clear());
    }

    public void addItemIntoTheShop(ItemType itemType){

        Position leftitemPosition = new Position(
                new Coordinates(0,0),
                new Coordinates(7,5)
        );

        Position rightItemPosition = new Position(
                new Coordinates(0,0),
                new Coordinates(8,5)
        );

        switch (itemType){
            case SWORD -> {
                getMap()[0][0].getTile(new Coordinates(7,5)).setItem(new Sword(leftitemPosition));
                getMap()[0][0].getTile(new Coordinates(8,5)).setItem(new Sword(rightItemPosition));

                //getMap()[0][0].getTile(new Coordinates(7,5)).getCellItems().add(new Sword(leftitemPosition));
                //getMap()[0][0].getTile(new Coordinates(8,5)).getCellItems().add(new Sword(rightItemPosition));
            }
            case LIFE -> {

                getMap()[0][0].getTile(new Coordinates(7,5)).setItem(new Life(leftitemPosition));
                getMap()[0][0].getTile(new Coordinates(8,5)).setItem(new Life(rightItemPosition));

                //getMap()[0][0].getTile(new Coordinates(7,5)).getCellItems().add(new Life(leftitemPosition));
                //getMap()[0][0].getTile(new Coordinates(8,5)).getCellItems().add(new Life(rightItemPosition));
            }

        }
    }

    @Override
    public Position getEntryPosition() {
        return this.entryExitPosition;
    }

    @Override
    public List<Position> getExitPosition() {
        return this.exitPositions;
    }

    @Override
    public Position getEnvironmentPosition() {
        return this.shopMapPosition;
    }

    @Override
    public EnvironmentType getEnvironmentType() {
        return EnvironmentType.SHOP;
    }
}
