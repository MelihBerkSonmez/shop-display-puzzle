package com.shop.square;

/** Represents the empty square on the display (grid). Can be later replaced by an item. */
public final class EmptySquare extends StaticSquare {

    @Override
    public String getSymbol() {
        return "   ";
    }

    @Override
    public boolean isPlaceable() {
        return true;
    }

    @Override
    public boolean providesSupport() {
        return false;
    }

}
