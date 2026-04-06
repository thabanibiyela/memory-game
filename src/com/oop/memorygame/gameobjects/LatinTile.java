package com.oop.memorygame.gameobjects;

import com.oop.memorygame.drivers.Constants;

public class LatinTile extends Tile{
    public LatinTile(int row, int coll, int cardFrontIndex){
        super(row,coll,cardFrontIndex);
    }
    public String constructorCardFront(int cardFrontIndex) {
        return Constants.getlatinCardFace(cardFrontIndex);
    }
}
