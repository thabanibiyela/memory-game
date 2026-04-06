package com.oop.memorygame.drivers;

import com.oop.memorygame.gameobjects.LoadGameBoard;
import com.oop.memorygame.gameobjects.Move;
import com.oop.memorygame.gameobjects.MoveCollection;
import com.oop.memorygame.gameobjects.Tile;

import static java.lang.Thread.sleep;

public class Replayer extends Thread {
    private LoadGameBoard<? extends Tile> board;
    private MoveCollection moves;


    public Replayer(LoadGameBoard<? extends Tile> board, MoveCollection moves){
        this.board = board;
        this.moves = moves;
    }

    public void run() {
        if((moves.size()==0)||board.size()==0){
            System.out.println("Data error. No game data saved.");
        }else{
            MainDriver.clearScreen();
            System.out.println("Game starts....\n");
            board.printBoard();
            MainDriver.standardWait();
            MainDriver.clearScreen();
            for(int i=1; i<moves.size()+1;i++){
                Move move = moves.get(i);
                System.out.println(move);
                board.flashMove(move,true);
                if(board.checkPairMatch(move)){
                    System.out.println("It was a match!");
                }else{
                    System.out.println("It was not a match :(");
                    board.flashMove(move,false);
                }
                board.printBoard();
                try {
                    sleep(Constants.getStandardwait());
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                if(i!= moves.size())MainDriver.clearScreen();
            }
            System.out.println();
            System.out.println("Game finished in: "+moves.size()+" moves.");
            System.out.println("\nReturning to the main menu...\n");
            MainDriver.standardWait();
        }

    }

    public static void main(String[] args) {
        LoadGameBoard board = new LoadGameBoard(MainDriver.boardFilePath,Constants.getDeliminator());
        MoveCollection moves = new MoveCollection(MainDriver.moveCollectionFilePath,Constants.getDeliminator());
        Replayer player = new Replayer(board, moves);
        Thread thread1 = new Thread(player);
        thread1.start();
    }
}
