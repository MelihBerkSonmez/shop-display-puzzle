package com.shop.display;

/*
 * ANSWER TO COLLECTIONS QUESTION:
 * A two-dimensional ArrayList is used to store the grid because Java
 * does not allow the direct creation of arrays with generic types such
 * as GridSquare<T>. Using nested ArrayLists avoids this type-related
 * limitation while preserving type safety. It also represents the grid
 * structure naturally and allows direct access to individual squares
 * using their row and column indices, without requiring index conversion.
 */

import java.util.ArrayList;

import com.shop.model.*;

/**
 * Represents a two-dimensional grid of squares and provides access
 * to their occupants.
 */
public class DisplayGrid<T extends ICaseObject> {
    private int rows;
    private int cols;
    private ArrayList<ArrayList<GridSquare<T>>> squares;

    // Creates independent squares in a grid of at most 9 rows and 10 columns.
    public DisplayGrid(int rows, int cols, T initial) {
        if (rows < 1 || rows > 9 || cols < 1 || cols > 10) {
            throw new IllegalArgumentException("Invalid display grid dimensions.");
        }

        this.rows = rows;
        this.cols = cols;

        squares = new ArrayList<>(rows);
        for (int r = 0; r < rows; r++) {
            squares.add(r, new ArrayList<>(cols));
            for (int c = 0; c < cols; c++) {
                squares.get(r).add(c, new GridSquare<T>(initial));
            }
        }
    }

    // Returns the number of rows in the grid.
    public int getRows() {
        return rows;
    }

    // Returns the number of columns in the grid.
    public int getColumns() {
        return cols;
    }

    // Checks whether the zero-based coordinates are within the grid.
    public boolean contains(int r, int c) {
        return r >= 0 && c >= 0 && r < rows && c < cols;
    }

    // Checks the location using the existing coordinate-based bounds check.
    public boolean contains(Location location) {
        return contains(location.getRow(), location.getColumn());
    }

    // Returns the occupant at a valid coordinate, otherwise throws a bounds exception.
    public T get(int r, int c) {
        if (contains(r, c)) {
            return squares.get(r).get(c).get();
        } else {
            throw new IndexOutOfBoundsException("The location is not valid.");
        }
    }

    // Updates only the selected square without applying placement rules.
    public void set(int r, int c, T value) {
        if (contains(r, c)) {
            squares.get(r).get(c).set(value);
        } else {
            throw new IndexOutOfBoundsException("The location is not valid.");
        }
    }

    // Prints the grid with one-based labels and fixed-width object symbols.
    public void print() {
        String separator = "    +" + "---+".repeat(cols);

        System.out.print("    ");
        for (int c = 0; c < cols; c++) {
            System.out.printf(" %-3s", "C" + (c + 1));
        }
        System.out.println();
        System.out.println(separator);

        for (int r = 0; r < rows; r++) {
            System.out.printf("%-4s|", "R" + (r + 1));
            for (int c = 0; c < cols; c++) {
                T object = get(r, c);
                String symbol = object == null ? "" : object.getSymbol();
                symbol = symbol == null ? "" : symbol.trim();

                if (symbol.isEmpty() || symbol.equals(".")) {
                    symbol = "   ";
                } else if (symbol.equals("#") || symbol.equals("X")) {
                    symbol = symbol.repeat(3);
                } else if (symbol.length() == 1) {
                    symbol = " " + symbol + " ";
                }

                System.out.printf("%-3.3s|", symbol);
            }
            System.out.println();
            System.out.println(separator);
        }
    }
}
