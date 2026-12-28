package com.shop.display;

import com.shop.model.ICaseObject;

/**
 * Holds one occupant, or null for an empty square. The puzzle can also
 * represent a vacant display position with an EmptySquare object.
 */
public class GridSquare<T extends ICaseObject> {
    private T occupant;

    public GridSquare(T object) {
        occupant = object;
    }

    // All squares covered by an item share the same reference.
    public T get() {
        return occupant;
    }

    /** Pass null to clear the square. */
    public void set(T object) {
        occupant = object;
    }
}
