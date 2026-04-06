package com.oop.memorygame.drivers;

import com.oop.memorygame.gameobjects.*;

import java.io.IOException;

public class BoardThread extends Thread {
    private LoadGameBoard board; //remember that NewGameBoard is a child of LoadGameBoard
    private int waitTime;
    private Player player;
    private PlayerGroup players;

    public BoardThread(LoadGameBoard<? extends Tile> board, int wait, Player player, PlayerGroup players){
        this.board = board;
        this.waitTime = wait;
        this.player = player;
        this.players = players;
    }

    public Move getMove(){
        return null;
    }

    @Override
    public void run() {

        synchronized (board) {
            board.saveToFile();
            boolean quit = false;
            while (!board.checkAllMatches()&&!board.hasQuit()) {
                System.out.println();
                board.printBoard();
                Move move = board.moveScanner();
                if(move==null){
                    board.updateQuit(true);
                }else {
                    board.flashMove(move, true);
                    board.printBoard();
                    try {
                        Thread.sleep(waitTime);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    board.flashMove(move, false);
                    MainDriver.clearScreen();
                    board.notify();
                    try {
                        board.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
            if(!board.hasQuit()) {
                if (player.setNewHighScore(MainDriver.calcHighscore(board.getCurrentMove().getMoveNumber(),
                        waitTime, board.numberOfRows, board.numberOfCollumns))) {
                    System.out.println("\nWell done. New personal best for player " + player.getUserName() + "!\n" +
                            "You scored " + player.getHighScore() + ". \n");
                    System.out.println(player);
                    MainDriver.standardWait();
                    MainDriver.standardWait();
                    MainDriver.standardWait();
                }
                players.saveToFile();
                System.out.println("Player data saved to file...");
                board.notify();
            }else{System.out.println("Exiting to main menu...");
                MainDriver.standardWait();
            }
            board.notify();
        }
    }
}
