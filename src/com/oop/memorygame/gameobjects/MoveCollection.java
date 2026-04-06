package com.oop.memorygame.gameobjects;

import com.oop.memorygame.filemodifiers.SortedFileModifier;

import java.util.List;
import java.util.TreeSet;

public class MoveCollection extends SortedFileModifier<Move> {

    public MoveCollection(String filePath, String deliminator) {
        super(filePath, deliminator);
    }
    @Override
    public List<Move> initialiseCollection(List<String[]> fileData) {
        this.rankedObjects = new TreeSet<>();
        for (String[] move : fileData) {
            int moveNumber = Integer.parseInt(move[0]);
            int r1 = Integer.parseInt(move[1]);
            int c1 = Integer.parseInt(move[2]);
            int r2 = Integer.parseInt(move[3]);
            int c2 = Integer.parseInt(move[4]);
            if(!this.containsID(""+moveNumber)){
                this.add(new Move(moveNumber,r1,c1,r2,c2));
            }
        }
        return getOutputList();
    }
    public Move get(int move){
        return super.get(""+move);
    }
}
