package com.oop.memorygame.drivers;
import com.oop.memorygame.gameobjects.*;
import com.oop.memorygame.userinputs.DimensionsParameter;
import com.oop.memorygame.userinputs.FlashTime;
import com.oop.memorygame.userinputs.GameTypeParameter;
import com.oop.memorygame.userinputs.InputPlayerName;

import java.util.*;

import static java.lang.Thread.sleep;

public class MainDriver {

    public static String boardFilePath = "boardfile.txt";
    public static String playersFilePath = "playersfile.txt";
    public static String gameSettingsFilePath = "gamesettings.txt";
    public static String moveCollectionFilePath = "movecollection.txt";
    public static String testBoardFilePath = "testboardfile.txt";
    public static String testPlayersFilePath = "testplayersfile.txt";
    public static String testGameSettingsFilePath = "testgamesettings.txt";
    public static String testMoveCollectionFilePath = "testmovecollection.txt";


    public MainDriver(){

    }

    public static int calcHighscore(int moves, int waitTime, int rows, int coll){
        waitTime = waitTime/1000;
        int tiles = rows*coll;
        int exposure = moves*waitTime;
        int perfectflips = moves/2;
        int basescore = (tiles*tiles)-((moves-perfectflips)*(moves-perfectflips));
        basescore = basescore-(exposure-(perfectflips*2));
        return basescore*200000;
    }

    public static int convertToInt(String str){
        int count = 0;
        String output = "";
        for(int i=0; i < str.length(); i++) {
            boolean isDig = Character.isDigit(str.charAt(i));
            if(isDig) {
                count ++;
                output += str.charAt(i);
            }
        }
        if(count==0){
            return -1;
        }
        else {
            return Integer.parseInt(output);}
    }

    public static boolean confirmAllDigits(String number){
        return number.matches("[0-9]+");
    }

    public static boolean confirmEven(int... args){
        for(int i=0; i<args.length;i++){
            if((args[i]%2)!=0){return false;}
        }
        return true;
    }

    public static String scanStringInput(){
        Scanner input = new Scanner(System.in);
        return input.nextLine();
    }

    public static void standardWait(){

        try {
            sleep(Constants.getStandardwait());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

    public static void shortWait(){
        try {
            sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

    public static void clearScreen(){
        System.out.print(" \n".repeat(1000));
    }

    public static int scanMenuInput(){
        Scanner input = new Scanner(System.in);
        String strIn = input.nextLine();
        if(confirmAllDigits(strIn)){
            return convertToInt(strIn);
        }else{
            return -1;
        }

    }

    public static DimensionsParameter scanBoardDims(){
        String rowStr, colStr;
        DimensionsParameter dimensions;
        String strIn = scanStringInput();
        if(strIn.equals("0")){
            System.out.println("Now exiting...");
            standardWait();
            return new DimensionsParameter(0,0);}
        String[] strList = strIn.split("x");
        if(strList.length!=2){
            dimensions = new DimensionsParameter(-1,-1);
            System.out.println(dimensions);
            return dimensions;
        }else{
            rowStr = strList[0];
            colStr = strList[1];
            int rowInt = convertToInt(rowStr);
            int colInt = convertToInt(colStr);
            dimensions = new DimensionsParameter(rowInt,colInt);
            if(!dimensions.isValid()){System.out.println(dimensions);}
            return dimensions;
        }
    }
    private static GameTypeParameter getGameType(){
        String gamePrompt = "What type of game would you like to play? \n" +
                "Enter 1 for Emoji game or 2 for a classic game. \n" +
                "Alternatively enter 0 to return to the main menu";
        clearScreen();
        System.out.println(gamePrompt);
        GameTypeParameter type = new GameTypeParameter(scanMenuInput());
        if(type.getQuit()){return type;}
        while(!type.isValid()){
            System.out.println(type);
            shortWait();
            System.out.println(gamePrompt);
            type = new GameTypeParameter(scanMenuInput());
        }
        return type;
    }

    private static DimensionsParameter getBoardSize(){
        clearScreen();
        String gamePrompt = "\nEnter board dimensions in the format ROWxCOL.\n" +
                "As example enter 2x4 for a board with 2 rows and 4 columns.\n" +
                "Alternatively enter 0 to return to the main menu. \n";
        System.out.println(gamePrompt);
        DimensionsParameter dimensions = scanBoardDims();
        while(!dimensions.isValid()){
            shortWait();
            System.out.println(gamePrompt);
            dimensions = scanBoardDims();
        }
        return dimensions;
    }
    public static FlashTime getFlashTime(){
        //clearScreen();
        String gamePrompt = "\nHow much time do you need to see each pair of cards?.\n" +
                "Enter the number of seconds. For example 20 for 20 second flashes.\n" +
                "Alternatively enter 0 to return to the main menu. \n";
        System.out.println(gamePrompt);
        FlashTime flashTime = new FlashTime(scanMenuInput());
        while(!flashTime.isValid()){
            System.out.println(flashTime);
            shortWait();
            System.out.println(gamePrompt);
            flashTime = new FlashTime(scanMenuInput());
        }
        return flashTime;
    }

    public static int newGame(){
        GameTypeParameter type = getGameType();
        if (type.getQuit()) {return 0;}
        FlashTime ftime = getFlashTime();
        if (ftime.getQuit()) {return 0;}
        DimensionsParameter dimensions = getBoardSize();
        if (dimensions.getQuit()) {return 0;}
        Player player = initialisePlayer();
        if(player==null){return 0;}
        PlayerGroup players = new PlayerGroup(playersFilePath, Constants.getDeliminator());
        if(players.containsID(player)){
            player = players.get(player.ID());
        }else {
            players.add(player);
        }

        MoveCollection moves = new NewMoveCollection(moveCollectionFilePath,Constants.getDeliminator());
        NewGameBoard<? extends Tile> board = new NewGameBoard<>(MainDriver.boardFilePath,
                Constants.getDeliminator(), dimensions.getValue(), dimensions.getValue2(),
                type.getValue());

        BoardThread boardThread = new BoardThread(board,ftime.getValue(),player,players);
        Thread thread1 = new Thread(boardThread);
        MoveRecorderThread movesThread = new MoveRecorderThread(board, moves);
        Thread thread2 = new Thread(movesThread);
        thread1.start();
        thread2.start();

        try
        {
            thread1.join();
            thread2.join();
        }
        catch (InterruptedException e)
        {
            System.out.println("Interrupt Occurred");
            e.printStackTrace();
        }

        return 1;
    }
    public static int showHighscores(){
        PlayerGroup players = new PlayerGroup(playersFilePath, Constants.getDeliminator());
        clearScreen();
        players.printHighscores();
        System.out.println("Enter anything to return to the main menu.");
        return scanMenuInput();
    }

    public static int replayGame(){
        clearScreen();
        System.out.println("\nReplay starting....\n");
        standardWait();
        //while(replay==1) {
            LoadGameBoard<? extends Tile> board = new LoadGameBoard(MainDriver.boardFilePath, Constants.getDeliminator());
            MoveCollection moves = new MoveCollection(MainDriver.moveCollectionFilePath, Constants.getDeliminator());
            Replayer replayer = new Replayer(board, moves);
            //Thread thread1 = new Thread(replayer);
            //thread1.start();
            replayer.run();
            //replay = scanMenuInput();
        //}
        return 1;
    }

    public static InputPlayerName determinUser(){
        String gamePrompt = "\nEnter your username to begin playing....\n" +
                "Your user name can only contain numbers or the letters A-Z...\n" +
                "Additionally the maximum length for a user name is: "+Constants.getMaxUsernameLength()+".\n" +
                "Your user name can not be '0'. Enter '0' to return to the main menu.";
        System.out.println(gamePrompt);
        String nameStr = scanStringInput();
        InputPlayerName user = new InputPlayerName(nameStr);
        while(!user.isValid()){
            System.out.println(user);
            shortWait();
            System.out.println(gamePrompt);
            nameStr = scanStringInput();
            user = new InputPlayerName(nameStr);
        }
        System.out.println(user);
        return user;
    }

    public static  Player initialisePlayer(){
        PlayerGroup players = new PlayerGroup(playersFilePath,Constants.getDeliminator());
        InputPlayerName username = determinUser();
        String name = username.getUserName();
        if(username.getQuit()){return null;}
        if(players.containsID(name)){
            Player player = players.get(name);
            System.out.println("User exists. Enter your password to start playing or enter 'END' to exit to main menu.");
            String word = scanStringInput();
            if(player.turnEditModeOn(word)){
                System.out.println("Player unlocked....");
                standardWait();
                return player;
            }
            while(!player.getEditMode())
            {
                if(word.equalsIgnoreCase("END")){
                    System.out.println("Exciting to main menu....");
                    standardWait();
                    return null;
                }
                System.out.println("Incorrect password. Try again or enter 'END' to exit to main menu.");
                word = scanStringInput();
                if(player.turnEditModeOn(word)){
                    System.out.println("Player unlocked....");
                    standardWait();
                    return player;}
            };
        }else{
            System.out.println("New user. Creating profile....");
            standardWait();
            String passW = "";
            while(true){
                System.out.println("Create a password. The password must be more than 5 but less than 10 characters.");
                passW = scanStringInput();
                if(Player.validatePassword(passW)){
                    if(passW.equalsIgnoreCase("END")){
                        System.out.println("Exciting to main menu....");
                        standardWait();
                        return null;
                    }
                    System.out.println("This is a valid password. Re-enter to confirm. Enter 'END' to exit.");
                    String passW2 = scanStringInput();
                    if(passW.equals(passW2)){
                        System.out.println("Passwords match! Player created....");
                        standardWait();
                        Player p = new Player(name,0,passW);
                        p.turnEditModeOn(passW);
                        return p;
                    }else{
                        System.out.println("Passwords do not match. Try again.\n");
                    }
                }else{
                    if(passW.equalsIgnoreCase("END")){
                        System.out.println("Exciting to main menu....");
                        standardWait();
                        return null;}
                    System.out.println("Invalid password. The password must be more than 5 but less than 10 characters.\n" +
                            "Enter 'END' to exit to the main menu.\n");

                }
            }
        } return null;
    }

    public static void mainMenu(int option){
        System.out.println("Welcome to the memory game. Enter one of these options to continue...\n");
        shortWait();
        while(option!=0) {
            System.out.println("....Main Menu....\n" +
                    "1. Start a new game.\n" +
                    "2. View highscores.\n" +
                    "3. Relay the most recent game.\n" +
                    "Enter '0' to exit the game");
            option = scanMenuInput();
            //option = scanMenuInput();
            if (option == 1) {
                newGame();
            } else if (option == 2) {
                showHighscores();
            } else if (option == 3) {
                replayGame();
            } else if (option == 0) {
                System.out.println("Exciting the game...\n");
                standardWait();
            } else {
                System.out.println("That is not a valid option. Please select one of the available options.\n");
                shortWait();
            }
            clearScreen();
        }

    }
    public static void main(String[] args) {

        mainMenu(1);
        //newGame();

    }


}
