package com.shop.model;

import java.util.Objects;

/** The height and width of an item in grid squares. */
public class Size {
    private final int height;
    private final int width;

    public Size(int height, int width) {
        if (height <= 0 || width <= 0) {
            throw new IllegalArgumentException("Height and width must be positive integers.");
        }

        this.height = height;
        this.width = width;
    }

    public Size(Size other) {
        if (other == null) {
            throw new IllegalArgumentException("Cannot copy from a null Size object.");
        }

        this.height = other.height;
        this.width = other.width;
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    // Cast before multiplying to avoid integer overflow.
    public long getArea() {
        return (long) height * width;
    }

    @Override
    public int hashCode() {
        return Objects.hash(height, width);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Size other = (Size) obj;
        return height == other.height && width == other.width;
    }

    @Override
    public String toString() {
        return height + "x" + width;
    }
}
