package com.oop.memorygame.gameobjects;

import com.oop.memorygame.drivers.MainDriver;
import com.oop.memorygame.filemodifiers.FileModifier;
import java.lang.reflect.Constructor;
import java.util.List;
import java.util.Scanner;

public class LoadGameBoard<T extends Tile> extends FileModifier<T> {
    public int numberOfRows;
    public int numberOfCollumns;
    private int round;
    private Move currentMove;
    private boolean quit;


    public LoadGameBoard(String filePath, String deliminator){
        super(filePath, deliminator);
        this.numberOfRows = setNumberOfRows();
        this.numberOfCollumns = setNumberOfCollumns();
        this.round = 1;
        this.quit = false;

    }

    public synchronized Move getCurrentMove(){
        return this.currentMove;
    }
    public synchronized boolean checkPairMatch(Move move){
        if(getTile1(move).ID().equals(getTile2(move).ID())){
            getTile1(move).setMatched(true);
            getTile2(move).setMatched(true);
            return true;
        }return false;
    }
    public synchronized boolean checkAllMatches(){
        for (T tile : this.getOutputList()) {
            if(!tile.isMatched()){return false;}
        }return true;
    }

    public synchronized void flashMove(Move move, boolean face){
        getTile1(move).setFacedUp(face);
        getTile2(move).setFacedUp(face);
    }

    public synchronized T getTile1(Move move){
        return getTile(move.row1(), move.coll1());
    }

    public synchronized T getTile2(Move move){
        return getTile(move.row2(),move.coll2());
    }
    public synchronized boolean validateMove(Move move){
        return (posOccupied(move.row1(), move.coll1())&&posOccupied(move.row2(), move.coll2()));
    }



    @Override
    public synchronized List<T> initialiseCollection(List<String[]> fileData) {

        for (String[] line : fileData) {
            int row = Integer.parseInt(line[0]);
            int collumn = Integer.parseInt(line[1]);
            String idNumber = line[2];
            String tileClassString = line[3];
            this.add(constructTileFromString(tileClassString,row,collumn,Integer.parseInt(idNumber)));
        }

        return getOutputList();
    }

    public synchronized T constructTileFromString(String tileClassString, int row, int collumn,int idNumber){
        try {
            Object object = getTileConstructor(tileClassString).newInstance(row,collumn,idNumber);
            return (T) object;
        }catch(Exception ex){System.out.println("I/O Error" + ex);}
        return null;
    }

    public synchronized int setNumberOfRows(){
        int i = 0;
        for(T tile: getOutputList()){
            if(i<tile.getRow()){i= tile.getRow();}
        }
        return i;
    }

    public synchronized int setNumberOfCollumns(){
        int i = 0;
        for(T tile: getOutputList()){
            if(i<tile.getCollumn()){i= tile.getCollumn();}
        }
        return i;
    }

    public synchronized Class<?> getTileType(String tileType) {
        try {
            Class<?> tile = Class.forName(tileType);
            return tile;
        } catch(Exception exc) {
            System.out.println("I/O Error" + exc);
        }
        return null;
    }

    public synchronized Constructor<?> getTileConstructor(String tileClassString){
        try {
            Class<?> clazz = Class.forName(tileClassString);
            Class[] parameterType = new Class[]{int.class, int.class, int.class};
            Constructor<?> ctor = clazz.getConstructor(parameterType);
            return ctor;
        }catch(Exception ex){
            System.out.println("I/O Error" + ex);
        }
        return null;
    }
    public boolean hasQuit(){return this.quit;}
    public void updateQuit(boolean status){this.quit = status;}

    public synchronized T getTile(int row, int col){
        for (T tile : this.getOutputList()) {
            if((tile.getRow()==row)&&(tile.getCollumn()==col)){return tile;}
        }
        return null;
    }

    public synchronized void printBoard(boolean facedUp){
        changeAllCardFaces(facedUp);
        sendToScreen();
    }

    public synchronized void printBoard(){
        sendToScreen();
    }

    public void changeAllCardFaces(boolean facedUp){
        for (T tile : this.getOutputList()) {
            tile.setFacedUp(facedUp);
        }
    }


    public synchronized boolean equals(LoadGameBoard<T> checkedBoard) {
        if((this.numberOfRows!=checkedBoard.numberOfRows)||
                (this.numberOfCollumns!=checkedBoard.numberOfCollumns)){return false;}else {
            return super.equals(checkedBoard);
        }
    }

    public synchronized boolean posOccupied(int row, int coll){
        for (T tile : this.getOutputList()) {
            if((tile.getRow()==row)&&(tile.getCollumn()==coll)){return true;}
        }
        return false;
    }

    public synchronized boolean containsID(T tile){
            if(posOccupied(tile.getRow(), tile.getCollumn())){
                return true;
            }
        return false;
    }

    public synchronized Move moveScanner(){
        String moveString;
        Scanner input = new Scanner(System.in);
        boolean delimIncluded = false;
        String delim = ") (";
        boolean quit = false;
        boolean moveValid = false;
        System.out.println();

        while((!moveValid)&&(!quit)) {
            System.out.println("Enter your move: ");
            moveString = input.nextLine();
            moveValid = validateMoveString(moveString);
            if (moveValid) {
                System.out.println("That is a valid move. You moved: ");
                System.out.println(currentMove);
                if(checkPairMatch(currentMove)){
                    System.out.println("Well done. It's a match!");
                }else{
                    System.out.println("Hard luck. It's not a match!");}
                this.round ++;
                quit = true;
                return this.currentMove;
            } else if (moveString.equalsIgnoreCase("end")) {
                quit = true;
                System.out.println("You have quit");
                System.out.println();
            } else {
                System.out.println();
                this.sendToScreen();
                System.out.println();
                System.out.println("That is not a valid input. Insert input in form: (r1,c1) (r2,c2)");
                System.out.println("Your move must be a valid position on the board");
                System.out.println("Alternatively enter END to quit.");
                System.out.println();
            }
        }

        return null;

    }

    public synchronized boolean validateMoveString(String move){
        String delim = "\\) \\(";
        Character openB = '(';
        Character closeB = ')';
        int r1, c1, r2, c2;
        if(!move.contains(" ")){return false;}
        String[] moveArray = move.split(delim);
        String[] move1 = moveArray[0].split(",");
        String[] move2 = moveArray[1].split(",");
        if ((move1.length!=2)||(move2.length!=2)){return false;}


        if(!(openB.equals(move1[0].charAt(0))&&closeB.equals(move2[1].charAt(move2[1].length()-1)))){return false;}
        r1= MainDriver.convertToInt(move1[0]);
        c1=MainDriver.convertToInt(move1[1]);
        r2=MainDriver.convertToInt(move2[0]);
        c2=MainDriver.convertToInt(move2[1]);
        if((r1==-1)||(c1==-1)|| (r2==-1)||(c2==-1)){
            return false;
        }
        if((r1==r2)&&(c1==c2)){
            return false;
        }

        if(!(posOccupied(r1,c1)&&posOccupied(r2,c2))){return false;}
        this.currentMove = new Move(this.round,r1,c1,r2,c2);
        return true;
    }



    private synchronized void sendToScreen(){
        for(int row = numberOfRows; row > 0; row--)
        {
            for(int col = 0; col < numberOfCollumns+1; col++)
            {
                if(col==0) {System.out.printf("%3s| ", ""+(row));
                } else{
                    System.out.printf("%3s ", this.getTile(row,col).displayCard());
                }
            }
            System.out.println();
        }
        for(int col = 0; col < numberOfCollumns+1; col++)
        {
            if(col==0){
                System.out.printf("%3s| ", "");
            }else{
                System.out.printf("%3s", "----"); //"\uD83D\uDD1F"
            }
        }
        System.out.println();
        for(int col = 0; col < numberOfCollumns+1; col++)
        {
            if(col==0){
                System.out.printf("%3s| ", "");
            }else{
                System.out.printf("%3s ", ""+col); //"\uD83D\uDD1F"
            }
        }
        System.out.println();
    }


}
