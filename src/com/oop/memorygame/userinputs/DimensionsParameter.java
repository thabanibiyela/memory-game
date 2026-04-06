package com.oop.memorygame.userinputs;

import com.oop.memorygame.drivers.Constants;
import com.oop.memorygame.drivers.MainDriver;
import com.oop.memorygame.userinputs.GameParameter;

public class DimensionsParameter extends GameParameter {

    private String outputStr;
    private int secondValue;

    public DimensionsParameter(int value1, int value2){
        super(value1);
        this.secondValue = value2;
        this.setValid( this.initiateValidStatus());

    }
    public boolean initiateValidStatus(){
        if((this.getValue()==0)||(secondValue==0)){
            this.setQuit(true);
            this.outputStr = "User has quit.";
            return true;

        }else if((this.getValue()<0)||(secondValue<0)){
            this.setQuit(false);
            this.outputStr = "There is something wrong with your input. Try again.";
            return false;
        }
        else if(secondValue> Constants.getMaxcolls()){
            this.setQuit(false);
            this.outputStr = "The maximum allowable number of columns is: "+Constants.getMaxcolls();
            return false;
        }else if ((secondValue*this.getValue())>Constants.getMaxNumTiles()) {
            this.setQuit(false);
            this.outputStr = "The total number of tiles cannot exceed "+Constants.getMaxNumTiles()+".";
            return false;
        }else if(!MainDriver.confirmEven(this.getValue()*secondValue)){
            this.setQuit(false);
            this.outputStr = "The total number rows and columns must be even.";
            return false;
        }
        else{
            this.setQuit(false);
            this.outputStr = String.join(";","Rows: "+getValue(),
                    "Colls: "+secondValue,"Quit: "+getQuit(),"Valid: "+ isValid());
            return true;
        }
    }
    public int getValue2(){return secondValue;}

    public String getOutputString() {
        return outputStr;
    }
}
