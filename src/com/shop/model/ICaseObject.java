package com.shop.model;

public interface ICaseObject {
    //Returns the symbol used when displaying the object in the console
    String getSymbol();
    
    //Return true if object is moveable, false otherwise
    boolean isMovable();
    
    //Return true if item can be placed onto the square, false otherwise
    boolean isPlaceable();

    //Return true if object provides support for objects above it, false otherwise
    boolean providesSupport();

    //Return true if object allows adjacency through it, false otherwise
    boolean allowsAdjacencyThrough();
}
