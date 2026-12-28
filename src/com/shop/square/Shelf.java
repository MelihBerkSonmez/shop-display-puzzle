package com.shop.square;

/** Represents the Shelf squares on the grid */
public final class Shelf extends StaticSquare {

    @Override
    public String getSymbol() {
        return "###";
    }

    @Override
    public boolean allowsAdjacencyThrough() {
        return true;
    }
}
