package com.oop.memorygame.filemodifiers;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

public abstract class FileModifier<T extends Savable> {
     /***This class and its children need to inherit methods to read and write to files***/
    private String filePath;
    private String deliminator;
    private List<String[]> inputListOfLists;
    private List<T> outputList;

    public static void eraseFile(String filePath){
        try (FileWriter fileWriter = new FileWriter(filePath))
        {
            String outputString = "";
            fileWriter.write(outputString);
        } catch(IOException outExc){
            System.out.println("I/O Error" + outExc);
        }
    }
    public FileModifier(String filePath, String delimin){
        outputList = new LinkedList<>();
        inputListOfLists = new LinkedList<>();
        this.filePath = filePath; //the file to read from and write to
        this.deliminator = delimin;
        readFile();
    }

    public List<T> readFile(){
        String str;
        try(BufferedReader bufferedReader = new BufferedReader(new FileReader(filePath))){
            while((str = bufferedReader.readLine()) != null) {
                if(str.length()!=0) {inputListOfLists.add(str.split(deliminator));}
            }
        } catch(IOException exc) {
            System.out.println("I/O Error" + exc);
        }
        return initialiseCollection(inputListOfLists);
    }

    public abstract List<T> initialiseCollection(List<String[]> fileData);

    public List<String[]> getFileData(){
        return inputListOfLists;
    }

    public List<T> getOutputList(){
        return outputList;
    }

    public void saveToFile(){
        /***Take a list of savables and write them to the file***/
        if(outputList.size()!=0){
        try (FileWriter fileWriter = new FileWriter(filePath))
        {
            String outputString = "";
            for (T savable : outputList) {
                outputString += savable.toFile() + "\r\n";
            }
            fileWriter.write(outputString);
        } catch(IOException outExc){
            System.out.println("I/O Error" + outExc);
            }
        }
    }

    public boolean add(T savable){
        if(!this.containsID(savable)){
            outputList.add(savable);
            return true;
        }
        return false;
    }

    public boolean containsID(T checkedSavable){
        /** check our list of items to see if one with this matching ID is present**/
        for (T savable : outputList) {
            if(savable.ID().equals(checkedSavable.ID())){
                return true;
            }
        }
        return false;
    }

    public boolean containsID(String checkedSavable){
        /** check our list of items to see if one with this matching ID is present**/
        if((outputList==null)||(outputList.size()==0)){ return false;}
        for (T savable : outputList) {
            if(savable.ID().equals(checkedSavable)){
                return true;
            }
        }
        return false;
    }

    public boolean contains(T checkedSavable){
        /** check our list of items to see if one with this matching memory reference exists**/
        if((outputList==null)||(outputList.size()==0)){ return false;}
        for (T savable : outputList) {
            if(savable == checkedSavable){
                return true;
            }
        }
        return false;
    }

    public boolean equals(FileModifier<T> checkedFileModifier){
        if(((outputList==null)||(outputList.size()==0))&&
                ((checkedFileModifier.getOutputList()==null)||
                        (checkedFileModifier.getOutputList().size()==0))){
            return true;}
        List<T> checkList = checkedFileModifier.getOutputList();
        for (T savable : outputList) {
            if(!checkMetaData(savable,checkedFileModifier)){
                return false;}
        }
        for (T savable : checkList) {
            if(!checkMetaData(savable,this)){
                return false;}
        }
        return true;
    }

    private boolean checkMetaData(T savable, FileModifier<T> checkedFileModifier){
        List<T> checkList = checkedFileModifier.getOutputList();
        for (T s : checkList) {
            if(savable.toFile().equals(s.toFile())){return true;}
        }
        return false;
    }

    public int size(){return this.outputList.size();}

    public T get(String id){
        for (T ob : outputList) {
            if(ob.ID().equals(id)){
                return ob;}
        }
        return null;
    }


}
