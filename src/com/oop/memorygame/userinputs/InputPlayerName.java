package com.oop.memorygame.userinputs;

import com.oop.memorygame.drivers.Constants;
import com.oop.memorygame.gameobjects.Player;

public class InputPlayerName extends GameParameter{
    private String userName;
    private String outputStr;

    public InputPlayerName(String nameStr){
        super(0);
        this.setQuit("0".equals(nameStr));
        this.userName = nameStr;
        initiateValidStatus();
    }
    public String getUserName(){return userName;}
    @Override
    public boolean initiateValidStatus() {
        if(userName==null){
            return false;
        } else if (this.getQuit()) {
            this.outputStr = "User has chosen to exit to the main menu";
            this.setValid(true);
        }else if (Player.validateUserName(userName)){
            this.outputStr = "User "+userName+" is a valid user name.";
            this.setValid(true);
        }else{
            this.outputStr = "Username is not valid. Your username can only contain letters\n" +
                    "of the latin alphabet and the numbers 0-9. Additionally.... \n" +
                    "your username can only be a maximum of "+ Constants.getMaxUsernameLength()+" characters.";
            setValid(false);
        }
        return Player.validateUserName(userName);
    }

    @Override
    public String getOutputString() {
        return outputStr;
    }
}
