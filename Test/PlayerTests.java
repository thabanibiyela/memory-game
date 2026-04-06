import com.oop.memorygame.gameobjects.Player;
import org.junit.Test;
import static org.junit.Assert.*;


public class PlayerTests {
    private Player createPlayer(){return new Player("Bani",300,"password");}
    @Test
    public void test1Constructor(){
        Player thabani = createPlayer();
        assertTrue(thabani.getUserName().equals("Bani"));
        assertTrue(thabani.getHighScore()==300);
        assertTrue(thabani.checkPassword("password"));
    }

    @Test
    public void test2SetterMethods(){
        Player thabani = createPlayer();

        //password
        assertTrue(thabani.updatePassword("something","password"));
        assertTrue(thabani.checkPassword("something"));

        //highscore
        thabani.turnEditModeOn("something");
        assertTrue(thabani.setNewHighScore(400));
        assertFalse(thabani.setNewHighScore(200)); //new highscore can't be lower
        assertTrue(thabani.getHighScore()==400);
        thabani.turnEditModeOff();

        assertFalse(thabani.setNewUserName("John")); //false as edit mode is off
        thabani.turnEditModeOn("something");
        assertTrue(thabani.setNewUserName("John"));
        assertTrue(thabani.getUserName().equals("John"));

    }

    //String methids getID and toFile have beeen tested in the "PlayerGroupTests class.
}
