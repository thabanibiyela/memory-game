package com.oop.memorygame.gameobjects;
import com.oop.memorygame.filemodifiers.*;
import com.oop.memorygame.drivers.Constants;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class PlayerGroup extends SortedFileModifier<Player> {
    /** A collection of players that can be printed to the screen and saved to a file**/

    //private Set<Player> rankedPlayers;
    public PlayerGroup(String filePath, String deliminator){
        super(filePath, deliminator);
        setRankedPlayers();
    }

    public List<Player> initialiseCollection(List<String[]> fileData){
        this.rankedObjects = new TreeSet<>();
        for (String[] player : fileData) {
            String user = player[0];
            int highScore = Integer.parseInt(player[1]);
            String password = player[2];
            if(!this.containsID(user)){
                this.add(new Player(user,highScore,password));
                //System.out.println("it is "+ this.add(new Player(user,highScore,password)) + user + " added");
            }
        }
        return getOutputList();
    }

    private void setRankedPlayers() {
        if(this.getOutputList().size()!=0) {
            for (Player player : this.getOutputList()) {
                this.rankedObjects.add(player);
            }
        }
    }

    public boolean add(Player savable){
        boolean result = super.add(savable);
        setRankedPlayers();
        return result;
    }
    public String highscoresToString(){
        int count = 1;
        if(this.size()==0){
            return "There are no highscores yet";
        }else {
            String outputString = "Highscores - Challenge Them!" + "\n";
            for (Player player : rankedObjects) {
                outputString += count + ". " + player.toString() + "\n";
                count++;
                if (count-1 == Constants.getNumberOfHighscores()) {
                    return outputString;
                }
            }
            return outputString;
        }
    }

    public void printHighscores(){
        System.out.println(highscoresToString());
    }
}
