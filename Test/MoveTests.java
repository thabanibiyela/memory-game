import com.oop.memorygame.gameobjects.Move;
import com.oop.memorygame.gameobjects.Player;
import org.junit.Test;
import static org.junit.Assert.assertTrue;

public class MoveTests {

    private Move createMove(int moveNum){return new Move(moveNum,moveNum,
            moveNum,moveNum,moveNum);}
    @Test
    public void test1Constructor(){
        int j = 5;
        Move move = createMove(j);
        assertTrue(move.row1()==j&&move.coll1()==j&&move.row2()==j&&move.coll2()==j);

        j = 3;
        move = createMove(j);
        assertTrue(move.row1()==j&&move.coll1()==j&&move.row2()==j&&move.coll2()==j);

    }
}
