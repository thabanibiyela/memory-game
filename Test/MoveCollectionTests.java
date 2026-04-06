import com.oop.memorygame.drivers.Constants;
import com.oop.memorygame.drivers.MainDriver;
import com.oop.memorygame.filemodifiers.FileModifier;
import com.oop.memorygame.gameobjects.Move;
import com.oop.memorygame.gameobjects.MoveCollection;
import com.oop.memorygame.gameobjects.Player;
import com.oop.memorygame.gameobjects.PlayerGroup;
import org.junit.Test;
import static org.junit.Assert.*;

public class MoveCollectionTests {

    private MoveCollection createMoveCollection(int size){
        MoveCollection output = new MoveCollection(MainDriver.testMoveCollectionFilePath,
                Constants.getDeliminator());
        for (int j = 1; j <size+1 ; j++) {
            Move move = new Move(j,j,j,j,j);
            output.add(move);
        }
        return output;
    }

    private MoveCollection loadMovesFromFile(){
        //create moves
        return new MoveCollection(MainDriver.testMoveCollectionFilePath,
                Constants.getDeliminator());
    }

    @Test
    public void moveCollectionTests() throws Exception{

        //test null collection
        FileModifier.eraseFile(MainDriver.testMoveCollectionFilePath);
        MoveCollection nullCollection = loadMovesFromFile();
        assertTrue(nullCollection.size()==0);

        //next two blocks test size and read/write methods. therefore indrectly tests the
        //initialise form file methods
        FileModifier.eraseFile(MainDriver.testMoveCollectionFilePath); //erase file
        MoveCollection moves = createMoveCollection(5);
        assertTrue(moves.size()==5);
        moves.saveToFile();

        MoveCollection moves2 = loadMovesFromFile();
        assertTrue(moves2.size()==5);
        assertTrue(moves.equals(moves2)&&moves2.equals(moves));

        //next two blocks test add
        Move m = new Move(20,20,20,20,20);
        moves.add(m);
        assertTrue(moves.size()==6);

        Move n = new Move(30,20,20,20,20);
        moves2.add(n);
        assertTrue(moves2.size()==6);

        assertFalse(moves.equals(moves2)&&moves2.equals(moves));

        //test contains
        assertTrue(moves.contains(m));
        assertTrue(moves2.contains(n));
        assertFalse(moves.contains(n));
        assertFalse(moves2.contains(m));

        //test get
        assertTrue(moves.get(20)==m);
        assertTrue(moves2.get(30)==n);
        assertTrue(moves.get("20")==m);
        assertTrue(moves2.get("30")==n);
    }

}
