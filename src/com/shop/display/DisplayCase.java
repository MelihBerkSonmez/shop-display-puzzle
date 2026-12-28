package com.shop.display;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.shop.item.*;
import com.shop.model.*;
import com.shop.exception.*;
import com.shop.square.*;

/**
 * Manages the display case, item placements, removals and reset operations.
 */
public class DisplayCase {
    private DisplayGrid<ICaseObject> grid;
    private PlacementValidator validator;
    private AdjacencyFinder adjacency;
    private List<ShopItem> items;
    private Map<ShopItem, Location> positions;

    // Initializes the shared grid and places the fixed starting item A at the given location.
    public DisplayCase(DisplayGrid<ICaseObject> grid, List<ShopItem> items, Location start)
            throws InvalidPlacementException {
        this.grid = grid;
        validator = new PlacementValidator(grid);
        adjacency = new AdjacencyFinder(grid);
        this.items = new ArrayList<>(items);
        positions = new HashMap<>();
        for (ShopItem item : items) {
            if (item.getId() == 'A') {
                placeItem(item, start);
                break;
            }
        }
        if (positions.size() == 0) {
            throw new InvalidPlacementException("Starting item is missing.");
        }
    }

    // Returns an unmodifiable list of all items while preserving their object references.
    public List<ShopItem> getItems() {
        return List.copyOf(items);
    }

    // Counts the items not yet recorded in the positions map.
    public int getRemainingItemCount() {
        return items.size() - positions.size();
    }

    // Checks whether the item has a recorded location.
    public boolean isPlaced(ShopItem item) {
        return positions.containsKey(item);
    }

    // Returns the display dimensions in rows x columns format.
    public String size() {
        return grid.getRows() + "x" + grid.getColumns();
    }

    // Checks the location itself, not the entire area of an item.
    public boolean isInside(Location p) {
        return grid.contains(p);
    }

    // Validates an item from the puzzle before filling its squares and storing a copy of its location.
    public void placeItem(ShopItem item, Location p) throws InvalidPlacementException {
        if (isPlaced(item)) {
            throw new InvalidPlacementException(item.getName() + " (" + item.getId() + ") is already placed.");
        }
        validator.validatePlacement(item, p);

        for (int[] pos : itemTraversal(item, p)) {
            grid.set(pos[0], pos[1], item);
        }
        positions.put(item, new Location(p));
    }

    // Validates removal before clearing the occupied squares and deleting the recorded location.
    public void removeItem(ShopItem item) throws InvalidPlacementException {
        if (!isPlaced(item)) {
            throw new InvalidPlacementException(item.getName() + " (" + item.getId() + ") is not placed.");
        }
        validator.validateRemoval(item, positions);

        for (int[] p : itemTraversal(item, positions.get(item))) {
            grid.set(p[0], p[1], new EmptySquare());
        }
        positions.remove(item);
    }

    // Clears all placed items except A without intermediate support checks, preserving fixed squares.
    public void reset() {
        for (ShopItem item : items) {
            if (item.getId() != 'A' && isPlaced(item)) {
                for (int[] p : itemTraversal(item, positions.get(item))) {
                    grid.set(p[0], p[1], new EmptySquare());
                }
                positions.remove(item);
            }
        }
    }

    // An item has no neighbors before placement or after removal.
    public Set<ShopItem> getAdjacentItems(ShopItem item) {
        Location position = positions.get(item);
        if (position == null) {
            return Set.of();
        }
        return adjacency.findAdjacentItems(item, new Location(position));
    }

    // Returns the valid item area as zero-based [row, column] pairs in row order.
    private int[][] itemTraversal(ShopItem item, Location p) {
        int[][] list = new int[item.getHeight() * item.getWidth()][2];
        int index = 0;
        for (int r = p.getRow(); r < item.getHeight() + p.getRow(); r++) {
            for (int c = p.getColumn(); c < item.getWidth() + p.getColumn(); c++) {
                list[index][0] = r;
                list[index][1] = c;
                index++;
            }
        }
        return list;
    }

    // Prints the grid and all item details, including their placement status.
    public void printDisplayCase() {
        grid.print();
        System.out.println("Items:");

        for (ShopItem item : items) {
            Location p = positions.get(item);
            String location = "NOT PLACED";

            if (p != null) {
                location = "R" + (p.getRow() + 1)
                        + "-C" + (p.getColumn() + 1);
            }
            if (item.getId() == 'A') {
                location += " (STARTING ITEM)";
            }

            System.out.printf("  %c - %-20s %-7s %-9s %dx%d   ---> %s%n",
                    item.getId(),
                    item.getName(),
                    item.getColor(),
                    item.getType().toUpperCase(java.util.Locale.ROOT),
                    item.getHeight(),
                    item.getWidth(),
                    location);
        }
    }
}
