package com.oop.memorygame.userinputs;

import com.oop.memorygame.userinputs.GameParameter;

public class FlashTime extends GameParameter {
    public String outputStr;
    public FlashTime(int value){
        super(value*1000);
    }

    @Override
    public String getOutputString() {
        initiateValidStatus();
        return this.outputStr;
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
        } else{
            this.setQuit(false);
            this.setValid(true);
            this.outputStr = String.join(";","Game: "+getValue(),
                    "Quit: "+getQuit(),"Valid: "+ isValid());
        }
        return this.isValid();
    }
}
