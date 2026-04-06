package com.oop.memorygame.gameobjects;

import com.oop.memorygame.drivers.Constants;
import com.oop.memorygame.filemodifiers.FileModifier;
import com.oop.memorygame.filemodifiers.Savable;

import java.util.List;
import java.util.Random;

public class NewGameBoard<T extends Tile> extends LoadGameBoard<T> {
    private int tileType;
    public NewGameBoard(String filePath, String deliminator,
                        int rows, int collumns, int tileType){
        super(filePath, deliminator);
        this.tileType = tileType;
        this.numberOfRows = rows;
        this.numberOfCollumns= collumns;
        initialiseCollection();
    }

    @Override
    public synchronized List<T> readFile() {
        return null;
    }


    public synchronized List<T> initialiseCollection() {
        int size = (numberOfRows*numberOfCollumns);
        String tileClassString = Constants.getTileClass(tileType);
        for(int s=0;s<size;s++){
            if (this.getOutputList().size()==size){return getOutputList();}
            int index = getRandomCardIndex(tileType);
            while(this.containsID(""+index)){
                if (this.getOutputList().size()==size){return getOutputList();}
                index = getRandomCardIndex(tileType);
            }
            int r1 = getRandomNumber(numberOfRows), c1 = getRandomNumber(numberOfCollumns);
            int r2 = getRandomNumber(numberOfRows), c2 = getRandomNumber(numberOfCollumns);
            while(this.posOccupied(r1,c1)||
                    (this.posOccupied(r2,  c2))||
                    ((r1==r2)&&(c1==c2))){
                if (this.getOutputList().size()==size){return getOutputList();}
                r1 = getRandomNumber(numberOfRows);
                c1 = getRandomNumber(numberOfCollumns);
                r2 = getRandomNumber(numberOfRows);
                c2 = getRandomNumber(numberOfCollumns);
            }
            this.add(constructTileFromString(tileClassString,r1,c1,index));
            this.add(constructTileFromString(tileClassString,r2,c2,index));
        }

        return getOutputList();
    }


    private synchronized int getRandomCardIndex(int max){
        return (int) (Math.random() * Constants.getCardFaceLength(max));
    }
    private synchronized int getRandomNumber(int max){
        return new Random().nextInt(max)+1;
    }

    public synchronized static void main(String[] args) {

        NewGameBoard<EmojiTile> board = new NewGameBoard<>("testinputfile.txt",Constants.getDeliminator(),
                10,4,1);

        System.out.println(""+board.numberOfCollumns +""+board.numberOfRows);
        board.printBoard(true);
        board.saveToFile();
        System.out.println();
        System.out.println();
        System.out.println();
        LoadGameBoard<EmojiTile> loadedGame = new LoadGameBoard<>("testinputfile.txt",Constants.getDeliminator());
        loadedGame.printBoard(true);
        System.out.println();
        NewGameBoard<LatinTile> board2 = new NewGameBoard<>("testinputfile.txt",Constants.getDeliminator(),
                5,4,2);
        board2.printBoard(true);
        board2.moveScanner();

    }
}
