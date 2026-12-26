//Uses 0-based indexing
public class Location {
    private int row;
    private int column;

    public Location(int row, int column) {
        this.row = row;
        this.column = column;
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
     * @param locationString the string representation of the string
     * @return {@code Location} object representing the location in terms of rows and columns
     * @throws IllegalArgumentException if the locationString is null, or invalid
     */
    public static Location parse(String locationString) {
        if (locationString == null || locationString.isEmpty()) {
            throw new IllegalArgumentException("locationString cannot be null or empty!");
        }

        //Regex to validate the string
        if (!locationString.matches("(?i)(?:\\d+-\\d+|r\\d+-c\\d+)")) {
            throw new IllegalArgumentException("Invalid location format!");
        }

        String[] indices = locationString.replaceAll("(?i)[rc]", "").split("-");

        int row = Integer.parseInt(indices[0]);
        int column = Integer.parseInt(indices[1]);

        return new Location(row, column);
    }
}
