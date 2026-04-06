package com.oop.memorygame.gameobjects;
import com.oop.memorygame.drivers.Constants;
import com.oop.memorygame.filemodifiers.Savable;
import java.io.*;
import java.util.*;

public class Player implements Savable, Comparable<Player> {
    private String userName;
    private int highScore;
    private boolean editMode;

    private String password;

    public Player(String name){
        this.userName = name;
        this.highScore = 0;
        this.editMode = false;
    }
    public Player(String name, int hScore, String passWord){
        this.userName = name;
        this.highScore = hScore;
        this.password = passWord;
        this.editMode = false;
    }

    public int compareTo(Player player) {
        if((this.getHighScore() - player.getHighScore())==0){return player.ID().compareTo(this.ID());}else{
            return player.getHighScore() - this.getHighScore();
        }
    }

    public boolean setNewHighScore(int score){
        if((this.highScore < score)){
            this.highScore = score;
            return true;
        }
        return false;
    }

    public int getHighScore(){return this.highScore;}

    public boolean setNewUserName(String newName){
        if(this.editMode&&validateUserName(newName)){
            this.userName = newName;
            return true;
        }
        return false;
    }

    public String getUserName(){
        return this.userName;
    }

    private boolean updatePassword(String newPassword){
        if(validatePassword(newPassword)&& this.password==null){
            this.password = newPassword;
            return true;
        }
        return false;
    }

    public boolean updatePassword(String newPassword, String oldPassword){
        if(oldPassword.equals(this.password)&&validatePassword(newPassword)){
            this.password = newPassword;
            return true;
        }
        return false;
    }

    public boolean checkPassword(String password){
        return password.equals(this.password);
    }

    public static boolean validatePassword(String newPassword){
            return (newPassword.length()>4)&&(newPassword.length()<10);
    }

    public static boolean validateUserName(String name){
        /**Validate teh string given as the user name**/
        if ((name.length()>Constants.getMaxUsernameLength())||(name.length()==0)) return false;
        int i;
        for (i = 0; i<name.length(); i++){
            int asciiValue = (int) name.charAt(i);
            if((asciiValue <48)
                    ||((asciiValue >57) &&(asciiValue <65))
                    ||((asciiValue >90) &&(asciiValue <97))
                    ||(asciiValue >122))
            {
                return false;} //username can only be a latin letter or arabic digit
        }
        return true;
    }

    public boolean getEditMode(){return this.editMode;}

    public boolean turnEditModeOn(String password){
        if(password.equals(this.password)||(this.password==null)){
            this.editMode = true;
            return true;
        }
        return false;
    }

    public void turnEditModeOff(){this.editMode = false;}

    @Override
    public String toString() {
        String name = userName;
        String score = ""+highScore;
        if((Constants.getHighscoreJustification()-score.length())>0) {
            score = (" ".repeat(Constants.getHighscoreJustification()-score.length()))+score;
        }
        name += " ".repeat((Constants.getUserNameJustification()-name.length()));
        return name + "- has a highscore of: " + score;
    }

    @Override
    public String toFile() {
        return String.join(Constants.getDeliminator(),
                userName,
                Integer.toString(highScore),
                password); //might consider encrypting the passwords later :)
    }

    @Override
    public String ID() {
        return userName;
    }
}
