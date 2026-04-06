package com.oop.memorygame.filemodifiers;

import com.oop.memorygame.drivers.Constants;
import com.oop.memorygame.gameobjects.Player;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public abstract class SortedFileModifier<T extends Savable> extends FileModifier<T>{
    /** A collection of players that can be printed to the screen and saved to a file**/

    public Set<T> rankedObjects;
    public SortedFileModifier(String filePath, String deliminator){
        super(filePath, deliminator);
        setRankedObject();
    }


    private void setRankedObject() {
        if((this.getOutputList().size()!=0)&&(this.getOutputList()!=null)) {
            for (T rankedOb : this.getOutputList()) {
                this.rankedObjects.add( rankedOb);
            }
        }
    }

    public boolean add(T savable){
        if(savable!=null) {
            boolean result = super.add(savable);
            setRankedObject();
            return result;
        }return false;
    }
}
