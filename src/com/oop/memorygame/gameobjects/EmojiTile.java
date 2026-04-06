package com.oop.memorygame.gameobjects;
import com.oop.memorygame.drivers.Constants;

public class EmojiTile extends Tile{
    public EmojiTile(int row, int coll, int cardFrontIndex){
        super(row,coll,cardFrontIndex);
    }

    @Override
    public String constructorCardFront(int cardFrontIndex) {
        return Constants.getEmojiCardFace(cardFrontIndex);
    }

    public static int getIntRow(String textCol){
        for (int i = 0; i < Constants.getEmojiAsCollumn().length; i++ ) {
            if(Constants.getEmojiAsCollumn()[i][0].equals(textCol)) {return i+1;}
        }
        return -1;
    }

    public static String getUnicodeString(int intColl){
        if ((intColl>Constants.getEmojiAsCollumn().length)||(intColl<1)){
            return null;
        }else {
            return Constants.getEmojiAsCollumn()[intColl-1][1];
        }
    }

}
