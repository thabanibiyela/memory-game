package com.oop.memorygame.gameobjects;
import com.oop.memorygame.drivers.Constants;
import com.oop.memorygame.filemodifiers.*;


public abstract class Tile implements Savable {

    private int collumn;
    private int row;
    private String cardFront;
    private String cardBack;
    private int indexNumber;
    private boolean tileFinalised;

    private boolean facedUp;

    private boolean matched;

    public Tile(int row, int coll, int cardFrontIndex){
        this.tileFinalised = false;
        this.matched = false;
        this.indexNumber = cardFrontIndex;
        this.cardFront = constructorCardFront(indexNumber);
        this.row = row;
        this.collumn = coll;
        this.cardBack = Constants.getCardback();
        this.facedUp = false;
        if(this.cardFront instanceof String) {tileFinalised = true;}
        //return tileFinalised;
    }

    public abstract String constructorCardFront(int cardFrontIndex);

    public boolean isMatched() {
        return matched;
    }

    public void setMatched(boolean matched) {
        this.matched = matched;
    }

    public void setFacedUp(boolean face){
        this.facedUp = face;
    }

    public String getCardFront(){
        return cardFront;
    }

    public int getIndexNumber(){
        return this.indexNumber;
    }

    public String getCardBack(){
        return cardBack;
    }

    public String displayCard(){
        if(facedUp||matched){return getCardFront();
        }else{return getCardBack();}
    }

    public String getTileBack(){
        return cardBack;
    }
    public int getRow() {
        return row;
    }

    public int getCollumn() {
        return collumn;
    }

    public String toFile() {
        return String.join(Constants.getDeliminator(),
                Integer.toString(row),
                Integer.toString(collumn),
                this.ID(),
                String.valueOf(this.getClass()).split(" ")[1]);
    }
    @Override
    public String ID() {
        return ""+this.indexNumber;
    }

}

