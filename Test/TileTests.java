import com.oop.memorygame.drivers.Constants;
import com.oop.memorygame.gameobjects.EmojiTile;
import com.oop.memorygame.gameobjects.LatinTile;
import org.junit.Test;
import static org.junit.Assert.*;

import static org.junit.Assert.assertTrue;

public class TileTests {

    @Test
    public void test1CardMethods(){
        //constructors
        LatinTile tile = new LatinTile(1,1,1);
        assertTrue((tile.getRow()==1)&&(tile.getCollumn()==1));
        assertTrue(tile.getCardFront()!=null);

        EmojiTile tile2 = new EmojiTile(2,2,2);
        assertTrue((tile2.getRow()==2)&&(tile2.getCollumn()==2));
        assertTrue(tile2.getCardFront()!=null);

        //remaining critical methods are at the parent so we can test for Latin tile only

        //face up and down
        assertTrue(tile.displayCard().equals(Constants.getCardback())); //card should be facing down
        tile.setFacedUp(true);
        assertTrue(tile.displayCard().equals(tile.getCardFront()));
        tile.setFacedUp(false);
        assertTrue(tile.displayCard().equals(Constants.getCardback()));
    }
}

