package com.oop.memorygame.gameobjects;

import java.util.List;
import java.util.TreeSet;

public class NewMoveCollection extends MoveCollection{
    public NewMoveCollection(String filePath, String deliminator) {
        super(filePath, deliminator);
    }

    public List<Move> initialiseCollection(List<String[]> fileData){
        this.rankedObjects = new TreeSet<>();
        return this.getOutputList();
    }
}
