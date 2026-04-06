package com.oop.memorygame.userinputs;

import com.oop.memorygame.drivers.Constants;
import com.oop.memorygame.userinputs.GameParameter;

public class GameTypeParameter extends GameParameter {
    private String outputStr;
    public GameTypeParameter(int value){
        super(value);
    }

    public boolean initiateValidStatus(){
        if(this.getValue()==0){
            this.setQuit(true);
            this.setValid(true);
            this.outputStr = "User has quit.\n";
        } else if (this.getValue()<0) {
            this.setQuit(false);
            this.setValid(false);
            this.outputStr = "There is something wrong with your input. Try again.\n";
        }else if(this.getValue()> Constants.getNumberofgametypes()){
            this.setQuit(false);
            this.setValid(false);
            this.outputStr = "That game type is not available.\n";
        } else{
            this.setQuit(false);
            this.setValid(true);
            this.outputStr = String.join(";","Game: "+getValue(),
                    "Quit: "+getQuit(),"Valid: "+ isValid());
        }
        return this.isValid();
    }

    @Override
    public String getOutputString() {
        return outputStr;
    }
}
