package com.shop.io;

import com.shop.display.*;
import com.shop.exception.*;
import com.shop.model.*;
import com.shop.item.*;
import com.shop.square.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PuzzleFileReader {

    private static final int MAX_ROWS = 9;
    private static final int MAX_COLUMNS = 10;
    private static final int MAX_ITEMS = 20; // including the starting item

    public DisplayCase readPuzzle(String path) throws InvalidPuzzleFileException {
        List<String> lines = readLines(path);

        DisplayGrid<ICaseObject> grid = null;
        Size gridSize = null;
        ShopItem startItem = null;
        Location start = null;
        List<ShopItem> otherItems = new ArrayList<>();
        char nextId = 'B';

        int index = 0;
        while (index < lines.size()) {
            // Only normalize command lines. Layout rows must retain their exact width.
            String line = lines.get(index++).replace('\t', ' ').trim();

            // Split the line at the first space into its keyword and the rest
            String keyword = line;
            String rest = "";
            int space = line.indexOf(' ');
            if (space != -1) {
                keyword = line.substring(0, space);
                rest = line.substring(space + 1).trim();
            }
            // Keywords are not case-sensitive
            keyword = findKeyword(keyword, line);

            switch (keyword) {
                case "SIZE":
                    require(gridSize == null, "SIZE is given more than once.");
                    gridSize = parseSize(rest);
                    require(gridSize.getHeight() <= MAX_ROWS
                            && gridSize.getWidth() <= MAX_COLUMNS,
                            "The grid cannot be larger than "
                                    + MAX_ROWS + "x" + MAX_COLUMNS + ".");
                    break;

                case "LAYOUT":
                    require(rest.isEmpty(), "LAYOUT must be alone on its line.");
                    require(gridSize != null, "SIZE must come before LAYOUT.");
                    require(grid == null, "LAYOUT is given more than once.");
                    require(index + gridSize.getHeight() <= lines.size(),
                            "LAYOUT has missing rows.");
                    grid = parseLayout(lines, index, gridSize);
                    index += gridSize.getHeight();
                    break;

                case "START":
                    require(startItem == null, "There is more than one START line.");
                    String[] startFields = splitFields(rest, 5, "START");
                    startItem = createItem('A', startFields);
                    start = parseLocation(startFields[4]);
                    break;

                case "ITEM":
                    // One place is always reserved for the starting item
                    require(otherItems.size() < MAX_ITEMS - 1,
                            "There are more than " + MAX_ITEMS + " items.");
                    otherItems.add(createItem(nextId++, splitFields(rest, 4, "ITEM")));
                    break;

            }
        }

        require(gridSize != null, "There is no SIZE line.");
        require(grid != null, "There is no LAYOUT section.");
        require(startItem != null, "There is no START line.");

        // The starting item is the first one, followed by the others in order
        List<ShopItem> items = new ArrayList<>();
        items.add(startItem);
        items.addAll(otherItems);

        try {
            return new DisplayCase(grid, items, start);
        } catch (InvalidPlacementException e) {
            throw invalid("The starting item breaks the placement rules. "
                    + e.getMessage(), e);
        }
    }

    /** Returns the keyword in upper case, whatever way it was written. */
    private String findKeyword(String word, String line)
            throws InvalidPuzzleFileException {
        String[] keywords = {"SIZE", "LAYOUT", "START", "ITEM"};
        for (String keyword : keywords) {
            if (keyword.equalsIgnoreCase(word)) {
                return keyword;
            }
        }
        throw invalid("Unexpected line: \"" + line + "\"", null);
    }

    /**
     * Reads the file, leaving out empty lines and comment lines.
     */
    private List<String> readLines(String path) throws InvalidPuzzleFileException {
        List<String> lines = new ArrayList<>();

        try {
            Scanner scanner = new Scanner(new File(path), "UTF-8");
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (lines.isEmpty() && line.startsWith("\uFEFF")) {
                    line = line.substring(1);
                }
                String trimmed = line.trim();
                if (!trimmed.isEmpty() && !trimmed.startsWith("//")) {
                    lines.add(line);
                }
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            throw invalid("The file \"" + path + "\" cannot be found.", e);
        }

        return lines;
    }

    /**
     * Builds the grid from the layout rows.
     */
    private DisplayGrid<ICaseObject> parseLayout(List<String> lines, int first, Size size)
            throws InvalidPuzzleFileException {
        DisplayGrid<ICaseObject> grid = new DisplayGrid<ICaseObject>(
                size.getHeight(), size.getWidth(), new EmptySquare());

        for (int r = 0; r < size.getHeight(); r++) {
            String row = lines.get(first + r);
            require(row.length() == size.getWidth(),
                    "Layout row " + (r + 1) + " must have exactly "
                            + size.getWidth() + " characters.");

            for (int c = 0; c < row.length(); c++) {
                char symbol = row.charAt(c);
                if (symbol == '#') {
                    grid.set(r, c, new Shelf());
                } else if (symbol == 'X' || symbol == 'x') {
                    grid.set(r, c, new BlockedSquare());
                } else {
                    require(symbol == '.',
                            "Unknown symbol '" + symbol + "' in the layout.");
                }
            }
        }

        return grid;
    }

    /**
     * Splits the comma separated fields of a START or ITEM line.
     */
    private String[] splitFields(String text, int count, String keyword)
            throws InvalidPuzzleFileException {
        String[] fields = text.split(",", -1);
        require(fields.length == count,
                keyword + " line must have " + count + " fields: \"" + text + "\"");

        for (int i = 0; i < fields.length; i++) {
            fields[i] = fields[i].trim();
            require(!fields[i].isEmpty(),
                    keyword + " line has an empty field: \"" + text + "\"");
        }

        return fields;
    }

    /**
     * Creates an item from the fields: name, color, type, size.
     */
    private ShopItem createItem(char id, String[] fields)
            throws InvalidPuzzleFileException {
        String name = fields[0];
        Color color = parseColor(fields[1]);
        Size size = parseSize(fields[3]);

        String type = fields[2];

        if (type.equalsIgnoreCase("TEAPOT")) {
            return new Teapot(id, name, color, size);
        } else if (type.equalsIgnoreCase("CUP")) {
            return new Cup(id, name, color, size);
        } else if (type.equalsIgnoreCase("SAUCER")) {
            return new Saucer(id, name, color, size);
        } else if (type.equalsIgnoreCase("CHINA")) {
            return new China(id, name, color, size);
        } else if (type.equalsIgnoreCase("CLOCK")) {
            return new Clock(id, name, color, size);
        } else if (type.equalsIgnoreCase("BOOK")) {
            return new Book(id, name, color, size);
        } else if (type.equalsIgnoreCase("PAINTING")) {
            return new Painting(id, name, color, size);
        }

        throw invalid("Unknown item type: " + type, null);
    }

    private Color parseColor(String text) throws InvalidPuzzleFileException {
        // equalsIgnoreCase also works correctly on Turkish computers
        for (Color color : Color.values()) {
            if (color.name().equalsIgnoreCase(text)) {
                return color;
            }
        }
        throw invalid("Unknown color: " + text, null);
    }

    /** Parses a positive "rows x columns" value such as "8x5". */
    private Size parseSize(String text) throws InvalidPuzzleFileException {
        // The -1 keeps empty parts, so that "8x5x" is rejected too
        String[] parts = text.replace('X', 'x').split("x", -1);
        require(parts.length == 2, "Invalid size: \"" + text + "\"");

        try {
            int height = Integer.parseInt(parts[0].trim());
            int width = Integer.parseInt(parts[1].trim());
            require(height > 0 && width > 0, "Sizes must be positive: " + text);
            return new Size(height, width);
        } catch (NumberFormatException e) {
            throw invalid("Invalid size: \"" + text + "\"", e);
        }
    }

    private Location parseLocation(String text) throws InvalidPuzzleFileException {
        try {
            return Location.parse(text);
        } catch (IllegalArgumentException e) {
            throw invalid("Invalid location: " + text, e);
        }
    }

    /** Throws an InvalidPuzzleFileException if the condition does not hold. */
    private void require(boolean condition, String message)
            throws InvalidPuzzleFileException {
        if (!condition) {
            throw invalid(message, null);
        }
    }

    private InvalidPuzzleFileException invalid(String message, Throwable cause) {
        return new InvalidPuzzleFileException(message, cause);
    }
}
