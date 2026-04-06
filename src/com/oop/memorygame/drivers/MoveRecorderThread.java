package com.oop.memorygame.drivers;


import com.oop.memorygame.gameobjects.LoadGameBoard;
import com.oop.memorygame.gameobjects.MoveCollection;
import com.oop.memorygame.gameobjects.Player;
import com.oop.memorygame.gameobjects.Tile;

public class MoveRecorderThread extends Thread {

    private LoadGameBoard<? extends Tile> board;
    private MoveCollection moveCollection;



    public MoveRecorderThread(LoadGameBoard<? extends Tile> board, MoveCollection moveColl){
        this.board = board;
        this.moveCollection = moveColl;

    }

    public void addMove(){
        moveCollection.add(board.getCurrentMove());
    }

    public void run(){

        try {
            sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        synchronized (board) {
            while (!board.checkAllMatches()&&!board.hasQuit()) {
                addMove();
                board.notify();
                try {
                    board.wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            addMove();
            moveCollection.saveToFile();
            board.notify();
            System.out.println("\n Move data saved to file....");
        }
    }
}
