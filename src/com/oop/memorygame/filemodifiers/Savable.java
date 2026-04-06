package com.oop.memorygame.filemodifiers;

public interface Savable {
    String toFile(); //returns all relevant information for an object in the form of a string to save.
    // Dont confuse with toString
    String ID(); //returns a string that serves as the unique ID for the Savable
}
