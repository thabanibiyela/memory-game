package com.oop.memorygame.gameobjects;
import com.oop.memorygame.drivers.Constants;
import com.oop.memorygame.filemodifiers.Savable;

import java.util.HashSet;
import java.util.Set;
import java.util.Set;
import java.util.TreeSet;

public class Move implements Savable, Comparable<Move> {
    private int moveNumber;
    private int row1;
    private int row2;
    private int coll1;
    private int coll2;
    public Move(int move, int tile1row, int tile1coll, int tile2row, int tile2coll){
        this.moveNumber = move;
        this.row1 = tile1row;
        this.coll1 = tile1coll;
        this.row2 = tile2row;
        this.coll2 = tile2coll;
    }

    public Move(int move, String tile1row, String tile1coll, String tile2row, String tile2coll){
        this.moveNumber = move;
        this.row1 = Integer.parseInt(tile1row);
        this.coll1 = Integer.parseInt(tile1coll);
        this.row2 = Integer.parseInt(tile2row);
        this.coll2 = Integer.parseInt(tile2coll);
    }

    public Move(String move, String tile1row, String tile1coll, String tile2row, String tile2coll){
        this.moveNumber = Integer.parseInt(move);
        this.row1 = Integer.parseInt(tile1row);
        this.coll1 = Integer.parseInt(tile1coll);
        this.row2 = Integer.parseInt(tile2row);
        this.coll2 = Integer.parseInt(tile2coll);
    }

    public Move(int move, Tile tile1, Tile tile2){
        this.moveNumber = move;
        this.row1 = tile1.getRow();
        this.coll1 = tile1.getCollumn();
        this.row2 = tile2.getRow();
        this.coll2 = tile2.getCollumn();
    }

    public Move(String move, Tile tile1, Tile tile2){
        this.moveNumber = Integer.parseInt(move);
        this.row1 = tile1.getRow();
        this.coll1 = tile1.getCollumn();
        this.row2 = tile2.getRow();
        this.coll2 = tile2.getCollumn();
    }

    @Override
    public String toFile() {
        return "".join(Constants.getDeliminator(),
                ""+moveNumber,""+row1,""+coll1,""+row2,""+coll2);
    }

    @Override
    public String ID() {
        return ""+moveNumber;
    }

    @Override
    public int compareTo(Move o) {
        return this.moveNumber-o.moveNumber;
    }

    public int row1(){return this.row1;}
    public int coll1(){return this.coll1;}
    public int row2(){return this.row2;}
    public int coll2(){return this.coll2;}

    public int getMoveNumber(){return this.moveNumber;}

    @Override
    public String toString() {
        return "Move number "+moveNumber+" is: "+"("+row1+", "+coll1+"), "+"("+row2+", "+coll2+").";
    }

    public static void main(String[] args) {
        Move move = new Move(1,1,1,2,2);
        Move move2 = new Move(2,1,1,2,2);
        Move move3 = new Move(3,1,1,2,2);
        Move move4 = new Move(10,1,1,2,2);
        Move move5 = new Move(20,1,1,2,2);
        Set<Move> moves = new TreeSet<>();
        moves.add(move2);
        moves.add(move5);
        moves.add(move4);
        moves.add(move3);
        moves.add(move);
        System.out.println(moves);
        System.out.println(moves);
    }
}
