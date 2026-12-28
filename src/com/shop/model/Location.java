package com.shop.model;

import java.util.Objects;

//Uses 0-based indexing
public class Location {
    private int row;
    private int column;

    public Location(int row, int column) {
        this.row = row;
        this.column = column;
    }

    public Location(Location other) {
        if (other == null) {
            throw new IllegalArgumentException("[Location-Copy Constructor] other cannot be null!");
        }

        this.row = other.row;
        this.column = other.column;
    }

    //Setters
    public void setRow(int row) {
        if (row < 0) {
            throw new IllegalArgumentException("Invalid row! Accepted range is [0, Integer.MAX_VALUE]");
        } else {
            this.row = row;
        }
    }

    public void setColumn(int column) {
        if (column < 0) {
            throw new IllegalArgumentException("Invalid column! Accepted range is [0, Integer.MAX_VALUE]");
        } else {
            this.column = column;
        }
    }

    //Getters
    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    //Utility Methods

    /**
     * Accepts a string input, if the input is valid
     * then parses it to a corresponding location object.
     * Otherwise, throws IllegalArgumentException.
     *
     * <p>Accepted format examples:
     * <p>2-5 or r2-c5 or R2-C5 (not case-sensitive)</p>
     * </p>
     * @param input the string representation of the string
     * @return {@code Location} object representing the location in terms of rows and columns
     * @throws IllegalArgumentException if the input is null, or invalid
     */
    public static Location parse(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("input cannot be null or empty!");
        }

        //Regex to validate the string
        if (!input.matches("(?i)(?:\\d+-\\d+|r\\d+-c\\d+)")) {
            throw new IllegalArgumentException("Invalid location format!");
        }

        String[] indices = input.replaceAll("(?i)[rc]", "").split("-");

        int row = Integer.parseInt(indices[0]);
        int column = Integer.parseInt(indices[1]);

       return new Location(row - 1, column - 1);
    }

    //Overridden Object-Inherited Methods
    @Override
    public boolean equals(Object other) {
        if (other == null) {
            return false;
        } else if (other.getClass() != this.getClass()) {
            return false;
        } else {
            //Down casting
            Location otherLocation = (Location) other;

            return row == otherLocation.row && column == otherLocation.column;
        }
    }

    //Returns a unique int hashCode, uses Objects.hash()
    @Override
    public int hashCode() {
        return Objects.hash(row, column);
    }

    /**
     * Caution! Returns a string representation of the
     * {@code Location} object in 1-based indexing format
     * The actual {@code Location} object uses 0-based indexing
     * internally!
     */
    @Override
    public String toString() {
        return (row + 1) + "-" + (column + 1);
    }
}
