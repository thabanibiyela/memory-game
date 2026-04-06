package com.oop.memorygame.userinputs;

public abstract class GameParameter {
    private int value;
    private boolean quit;

    private boolean valid;

    public GameParameter(int value){
        this.value = value;
        this.valid = initiateValidStatus();

    }

    public abstract String getOutputString();

    @Override
    public String toString() {
        return getOutputString();
    }

    public int getValue(){return value;}

    public boolean getQuit(){return quit;}
    public abstract boolean initiateValidStatus();

    public void setValue(int value){this.value=value;}
    public void setQuit(boolean value){this.quit=value;}
    public void setValid(boolean status){this.valid=status;}
    public boolean isValid(){return this.valid;}

}
