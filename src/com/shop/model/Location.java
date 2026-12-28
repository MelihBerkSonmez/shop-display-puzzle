package com.shop.model;

import java.util.Objects;

/** Coordinates are zero-based internally and one-based in the console. */
public class Location {
    private int row;
    private int column;

    public Location(int row, int column) {
        this.row = validateIndex(row, "row");
        this.column = validateIndex(column, "column");
    }

    public Location(Location other) {
        if (other == null) {
            throw new IllegalArgumentException("Location cannot be null.");
        }
        this.row = other.row;
        this.column = other.column;
    }

    // The upper bounds depend on the current display grid.
    private static int validateIndex(int value, String name) {
        if (value < 0) {
            throw new IllegalArgumentException("Invalid " + name + ": " + value + ". Expected a nonnegative index.");
        }
        return value;
    }

    public void setRow(int row) {
        this.row = validateIndex(row, "row");
    }

    public void setColumn(int column) {
        this.column = validateIndex(column, "column");
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    /**
     * Accepts coordinates such as 2-5 or R2-C5, ignoring case.
     *
     * @param input the one-based coordinates entered by the user
     * @return the corresponding zero-based location
     * @throws IllegalArgumentException if the format is invalid or an index is less than one
     */
    public static Location parse(String input) {
        if (input == null || !input.matches("(?i)(?:\\d+-\\d+|r\\d+-c\\d+)")) {
            throw new IllegalArgumentException("Invalid location format!");
        }

        String[] indices = input.replaceAll("(?i)[rc]", "").split("-");
        int row = Integer.parseInt(indices[0]);
        int column = Integer.parseInt(indices[1]);

        return new Location(row - 1, column - 1);
    }

    @Override
    public boolean equals(Object other) {
        if (other == null || other.getClass() != getClass()) {
            return false;
        }

        Location otherLocation = (Location) other;
        return row == otherLocation.row && column == otherLocation.column;
    }

    @Override
    public int hashCode() {
        return Objects.hash(row, column);
    }

    /** Converts both indices back to one-based coordinates. */
    @Override
    public String toString() {
        return ( row + 1) + "-" + ( column + 1);
    }
}
