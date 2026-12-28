package com.shop.square;

/** Represents the blocked square (e.g. drawer) in the grid */
public final class BlockedSquare extends StaticSquare {

    @Override
    public String getSymbol() {
        return "XXX";
    }
}
