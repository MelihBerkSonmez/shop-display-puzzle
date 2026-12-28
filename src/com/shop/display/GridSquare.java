package com.shop.display;

import com.shop.model.ICaseObject;

/**
 * Represents a single grid square containing an object of type T.
 */
public class GridSquare<T extends ICaseObject> {
    private T occupant;

    // Initializes the square with a non-null occupant.
    public GridSquare(T object) {
        set(object);
    }

    // Returns the stored object reference without creating a copy.
    public T get() {
        return occupant;
    }

    // Replaces the occupant; empty display squares are represented by EmptySquare, not null.
    public void set(T object) {
        if (object == null) {
            throw new NullPointerException("A square cannot be null, it must be represented by EmptySquare");
        }
        occupant = object;
    }
}