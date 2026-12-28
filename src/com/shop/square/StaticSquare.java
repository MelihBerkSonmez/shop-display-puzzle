package com.shop.square;

import com.shop.model.ICaseObject;

/** Fixed squares share these defaults. Empty squares and shelves override them as needed. */
public abstract class StaticSquare implements ICaseObject {
    @Override
    public boolean isMovable() {
        return false;
    }

    @Override
    public boolean isPlaceable() {
        return false;
    }

    @Override
    public boolean providesSupport() {
        return true;
    }

    @Override
    public boolean allowsAdjacencyThrough() {
        return false;
    }
}
