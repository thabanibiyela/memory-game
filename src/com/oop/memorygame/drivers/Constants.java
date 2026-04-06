package com.oop.memorygame.drivers;

import com.oop.memorygame.gameobjects.EmojiTile;
import com.oop.memorygame.gameobjects.LatinTile;

public class Constants {
    private static final String cardBack = "*";
    private static final int NUMBEROFGAMETYPES = 2;
    private static final int MAXCOLLS = 10;
    public static int getMaxcolls(){return MAXCOLLS;}

    private static final int STANDARDWAIT = 3000;
    public static int getStandardwait(){return STANDARDWAIT;}

    public static int getMaxNumTiles(){
        if((latinCardFaces.length()*2)<(EmojiCardFaces.length)*2){
            return (latinCardFaces.length()*2);
        }
        return EmojiCardFaces.length*2;
    }

    public static int getNumberofgametypes(){return NUMBEROFGAMETYPES;}

    public static String getCardback() {
        return cardBack;
    }

    private static int ScreenHeight = 20;
    public static int getScreenHeight() {
        return ScreenHeight;
    }
    public static void setScreenHeight(int screenHeight) {
        ScreenHeight = screenHeight;
    }

    private static int ScreenWidth = 30;

    public static int getScreenWidth() {
        return ScreenWidth;
    }
    public static void setScreenWidth(int screenWidth) {
        ScreenWidth = screenWidth;
    }

    private static int NumberOfHighscores = 5;
    public static int getNumberOfHighscores() {
        return NumberOfHighscores;
    }

    private static int MaxUsernameLength= 8;
    private static int lowerASCIIBound = 65;
    private static int upperASCIIBound = 90;
    public static int getMaxUsernameLength() {
        return MaxUsernameLength;
    }

    private static int UserNameJustification = 8;

    public static int getUserNameJustification() {
        return UserNameJustification;
    }

    private static int highscoreJustification = 6;
    public static int getHighscoreJustification() {
        return highscoreJustification;
    }

    private static String deliminator = ";";

    public static String getDeliminator() {
        return deliminator;
    }


    private static String[] EmojiCardFaces = {
            "\uD83D\uDE01","\uD83D\uDE02","\uD83D\uDE03","\uD83D\uDE04","\uD83D\uDE05",
            "\uD83D\uDE06","\uD83D\uDE09","\uD83D\uDE0A","\uD83D\uDE0B","\uD83D\uDE0C",
            "\uD83D\uDE0D","\uD83D\uDE0F","\uD83D\uDE12","\uD83D\uDE13","\uD83D\uDE14",
            "\uD83D\uDE16","\uD83D\uDE18","\uD83D\uDE1A","\uD83D\uDE1C","\uD83D\uDE1D",
            "\uD83D\uDE1E","\uD83D\uDE20","\uD83D\uDE21","\uD83D\uDE22","\uD83D\uDE23",
            "\uD83D\uDE24","\uD83D\uDE25","\uD83D\uDE28","\uD83D\uDE29","\uD83D\uDE2A",
            "\uD83D\uDE2B","\uD83D\uDE2D","\uD83D\uDE30","\uD83D\uDE31","\uD83D\uDE32",
            "\uD83D\uDE33","\uD83D\uDE35","\uD83D\uDE37","\uD83D\uDE38","\uD83D\uDE39",
            "\uD83D\uDE3A","\uD83D\uDE3B","\uD83D\uDE3C","\uD83D\uDE3D","\uD83D\uDE3E",
            "\uD83D\uDE3F","\uD83D\uDE40","\uD83D\uDE45","\uD83D\uDE46","\uD83D\uDE47",
            "\uD83D\uDE48","\uD83D\uDE49","\uD83D\uDE4A"
    };


    public static String getEmojiCardFace(int cardIndex) {
        if((cardIndex<0)||((cardIndex+1)>EmojiCardFaces.length)) {
            return null;
        } else {
            return EmojiCardFaces[cardIndex];
        }
    }

    public class latinCardFaces {
        public static int length(){return upperASCIIBound-lowerASCIIBound+1;}
    }

    public static String getlatinCardFace(int cardIndex){
        /** start indexing at 0**/
        cardIndex+=65;
        if((cardIndex<lowerASCIIBound)||((cardIndex)>upperASCIIBound)) {
            return null;
        } else {
            return ""+(char) cardIndex;
        }
    }
    public static int getCardFaceLength(int faceType){
        /**get the legth of available characters for card type. 1 for emoji list, 2 for latin list **/
        if (faceType==1) {
            return EmojiCardFaces.length;
        } else if (faceType==2) {
            return latinCardFaces.length();
        }else{
            return 0;
        }
    }

    private static String[][] EmojiAsCollumn = {
            {"A","\uD83C\uDD70"},{"B","\uD83C\uDD71"},{"O","\uD83C\uDD7E"},{"P","\uD83C\uDD7F"},
            {"AB","\uD83C\uDD8E"},{"CL","\uD83C\uDD91"},{"ID","\uD83C\uDD94"},{"NG","\uD83C\uDD96"},
            {"OK","\uD83C\uDD97"},{"VS","\uD83C\uDD9A"}
    };

    public static String[][] getEmojiAsCollumn() {
        return EmojiAsCollumn;
    }

    public static String getTileClass(int tileClass){
        if(tileClass==1){
            return EmojiTile.class.toString().split(" ")[1];
        } else if (tileClass==2) {
            return LatinTile.class.toString().split(" ")[1];
        }else {return null;
        }
    }
}
