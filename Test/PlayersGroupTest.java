import com.oop.memorygame.drivers.Constants;
import com.oop.memorygame.drivers.MainDriver;
import com.oop.memorygame.filemodifiers.FileModifier;
import com.oop.memorygame.gameobjects.Player;
import com.oop.memorygame.gameobjects.PlayerGroup;
import org.junit.Test;

import static org.junit.Assert.*;

public class PlayersGroupTest {
    private PlayerGroup createPlayers(){
        FileModifier.eraseFile(MainDriver.testPlayersFilePath); //erase file
        //create players
        Player thabani = new Player("Bani",300,"password");
        Player martin = new Player("Martin",400,"password4");
        Player zaid = new Player("Zaid",600,"password3");
        PlayerGroup players = new PlayerGroup(MainDriver.testPlayersFilePath, Constants.getDeliminator());
        //add players
        players.add(thabani);
        players.add(martin);
        players.add(zaid);
        return players;
    }
    private PlayerGroup loadPlayersFromFile(){
        //create players
        return new PlayerGroup(MainDriver.testPlayersFilePath, Constants.getDeliminator());
    }

    @Test
    public void test1PlayersEquals() throws Exception{
        /** Check that the equals method performs as expected. To qualify as equal
         * a player group must have teh same number of membes and each member must have the same
         * metadata that is written to the file (username, highscore and password)**/
        FileModifier.eraseFile(MainDriver.testPlayersFilePath); //erase file
        PlayerGroup players = createPlayers();
        PlayerGroup players2 = createPlayers();
        assertTrue(players.equals(players2)&&players2.equals(players));

        Player john = new Player("John",300,"johnny");
        players2.add(john);
        assertFalse(players.equals(players2)&&players2.equals(players));
    }

    @Test
    public void test2size() throws Exception{
        /** Tests for the size**/
        FileModifier.eraseFile(MainDriver.testPlayersFilePath); //erase file
        Player thabani = new Player("Bani",300,"password");
        Player martin = new Player("Martin",400,"password4");
        Player zaid = new Player("Zaid",600,"password3");
        PlayerGroup players = new PlayerGroup(MainDriver.testPlayersFilePath, Constants.getDeliminator());
        assertTrue( players.size()==0);
        //add players
        players.add(thabani);
        assertTrue( players.size()==1);
        players.add(martin);
        assertTrue( players.size()==2);
        players.add(zaid);
        assertTrue( players.size()==3);
    }
    @Test
    public void test3addContains() throws Exception{
        /** Tests for the add and contains methods**/
        FileModifier.eraseFile(MainDriver.testPlayersFilePath); //erase file
        PlayerGroup players = createPlayers();
        int startSize = players.size();

        Player john = new Player("john",300,"password");
        Player tracy = new Player("tracy",300,"password");

        assertFalse(players.contains(tracy)&& players.contains(john));

        players.add(john);
        players.add(tracy);
        assertTrue( players.size()==startSize+2);
        assertTrue(players.contains(tracy)&& players.contains(john));

    }

    @Test
    public void test4PlayersReadWrite() throws Exception{
        /** Check teh readFile, writeFile write capabilites of the class by making sure that the...
         * saved data when reloaded creates a group that is equal
         *
         * The equals method has been tested in test1
         * This also indirectly tests the initialisation, getOutputList and add methods**/
        FileModifier.eraseFile(MainDriver.testPlayersFilePath); //erase file
        PlayerGroup players = createPlayers();
        players.saveToFile();
        PlayerGroup loadedPlayers = loadPlayersFromFile();
        assertTrue(players.equals(loadedPlayers)&&loadedPlayers.equals(players));
    }

}
