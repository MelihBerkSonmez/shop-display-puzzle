package com.shop.square;

import com.shop.model.ICaseObject;

/** Fixed StaticSquare features. Subclasses specialize support and visibility by overriding. */
public abstract class StaticSquare implements ICaseObject {

    //Naturally, StaticSquare is not movable, placeable
    //And they do provide support and do not allow adjacency through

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
