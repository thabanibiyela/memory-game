import com.oop.memorygame.drivers.Constants;
import com.oop.memorygame.drivers.MainDriver;
import com.oop.memorygame.filemodifiers.FileModifier;
import com.oop.memorygame.gameobjects.*;
import org.junit.Test;

import static org.junit.Assert.*;

public class GameBoardTest {

    private LoadGameBoard loadBoardFromFile(){
        return new LoadGameBoard<>(MainDriver.testBoardFilePath, Constants.getDeliminator());
    }

    private NewGameBoard<EmojiTile> createNewEmojiBoard(){
        return new NewGameBoard<>(MainDriver.testBoardFilePath, Constants.getDeliminator(),4,5,1);
    }

    private NewGameBoard<LatinTile> createLatinBoard(){
        return new NewGameBoard<>(MainDriver.testBoardFilePath, Constants.getDeliminator(),4,5,2);
    }

    @Test
    public void test1EqualsAndReadWrite() throws Exception{
        /** Check that the equals method performs as expected. To qualify as equal
         * a board must have the same number of rows and collumns and the tiles for each coordinate...
         * must have matching data (coordinates, class type)
         *
         * Check teh readFile, writeFile write capabilites of the class by making sure that the...
         *          * saved data when reloaded creates a group that is equal
         *
         *          this also indirectly tests the initialisation, construct from string, add methods**/

        NewGameBoard<EmojiTile> newEmojiBoard = createNewEmojiBoard();
        newEmojiBoard.saveToFile();
        LoadGameBoard<EmojiTile> loadedEmojiBoard = loadBoardFromFile();
        loadedEmojiBoard.saveToFile();
        assertTrue(newEmojiBoard.equals(loadedEmojiBoard)&&loadedEmojiBoard.equals(newEmojiBoard));

        NewGameBoard<LatinTile> newLatinBoard = createLatinBoard();
        newLatinBoard.saveToFile();
        LoadGameBoard<LatinTile> loadedLatinBoard = loadBoardFromFile();
        //System.out.println();
        assertTrue(newLatinBoard.equals(loadedLatinBoard)&&loadedLatinBoard.equals(newLatinBoard));

        assertFalse(newLatinBoard.equals(newEmojiBoard));
        assertFalse(loadedLatinBoard.equals(loadedEmojiBoard));
        assertFalse(newLatinBoard.equals(loadedEmojiBoard));
        assertFalse(loadedLatinBoard.equals(newEmojiBoard));

    }

    @Test
    public void test2size() throws Exception{
        /** Tests for the size**/
        NewGameBoard<EmojiTile> newEmojiBoard = createNewEmojiBoard();
        newEmojiBoard.saveToFile();
        LoadGameBoard<EmojiTile> loadedEmojiBoard = loadBoardFromFile();
        assertTrue(newEmojiBoard.size()==loadedEmojiBoard.size());

        NewGameBoard<LatinTile> newLatinBoard = createLatinBoard();
        newLatinBoard.saveToFile();
        LoadGameBoard<LatinTile> loadedLatinBoard = loadBoardFromFile();
        assertTrue(newLatinBoard.size()==loadedLatinBoard.size());
        assertTrue(newLatinBoard.size()==newEmojiBoard.size());

        assertTrue(newLatinBoard.size()!=0);

        NewGameBoard<EmojiTile> board = new NewGameBoard(MainDriver.testBoardFilePath,Constants.getDeliminator(),
                6,6,1);
        assertTrue(board.size()==(6*6));

    }


    @Test
    public void test3getAndContains() throws Exception{
        NewGameBoard<EmojiTile> newEmojiBoard = createNewEmojiBoard();
        EmojiTile emojiTile = newEmojiBoard.getTile(1,1);
        EmojiTile emojiTile1 = newEmojiBoard.getTile(1,1);
        EmojiTile emojiTile2 = newEmojiBoard.getTile(2,2);
        EmojiTile emojiTile3 = new EmojiTile(1,1,2);

        assertTrue((emojiTile.getRow()==1)&&(emojiTile.getCollumn()==1));
        assertTrue((emojiTile2.getRow()==2)&&(emojiTile2.getCollumn()==2));
        assertTrue(newEmojiBoard.contains(emojiTile)&&
                newEmojiBoard.contains(emojiTile1)&&(newEmojiBoard.contains(emojiTile2)));
        assertFalse(newEmojiBoard.contains(emojiTile3));

        NewGameBoard<LatinTile> newLatinBoard = createLatinBoard();
        LatinTile latinTile = newLatinBoard.getTile(1,1);
        LatinTile latinTile1 = newLatinBoard.getTile(1,1);
        LatinTile latinTile2 = newLatinBoard.getTile(2,2);
        LatinTile latinTile3 = new LatinTile(2,2,2);

        assertTrue((latinTile.getRow()==1)&&(latinTile.getCollumn()==1));
        assertTrue((latinTile2.getRow()==2)&&(latinTile2.getCollumn()==2));
        assertTrue(newLatinBoard.contains(latinTile)&&
                newLatinBoard.contains(latinTile1)&&(newLatinBoard.contains(latinTile2)));
        assertFalse(newLatinBoard.contains(latinTile3));
    }

    @Test
    public void test4Add() throws Exception{
        NewGameBoard<EmojiTile> newEmojiBoard = new NewGameBoard(MainDriver.testBoardFilePath,
                Constants.getDeliminator(),4,5,1);
        EmojiTile emojiTile = new EmojiTile(2,2,2);
        newEmojiBoard.add(emojiTile);

        //should not be able to add tile to occupied coordinates, add method should return false
        assertFalse(newEmojiBoard.contains(emojiTile));
        assertFalse(newEmojiBoard.add(emojiTile));

        NewGameBoard<LatinTile> newLatinBoard = new NewGameBoard(MainDriver.testBoardFilePath,
                Constants.getDeliminator(),4,5,2);
        LatinTile latinTile = new LatinTile(2,2,2);
        newLatinBoard.add(latinTile);

        //should not be able to add tile to occupied coordinates, add method should return false
        assertFalse(newLatinBoard.contains(latinTile));
        assertFalse(newLatinBoard.add(latinTile));
    }
}
