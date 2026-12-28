package com.shop.display;

import java.util.Map;
import java.util.Set;
import java.util.HashSet;

import com.shop.model.*;
import com.shop.item.*;
import com.shop.exception.*;

/**
 * Validates item placement and removal according to the puzzle rules.
 */
public class PlacementValidator {
    private DisplayGrid<ICaseObject> grid;

    // Keeps the shared grid reference so validation uses the current display state.
    public PlacementValidator(DisplayGrid<ICaseObject> grid) {
        this.grid = grid;
    }

    // Checks bounds, overlap and support without modifying the display.
    public void validatePlacement(ShopItem item, Location p) throws InvalidPlacementException {
        String itemLabel = item.getName() + " (" + item.getId() + ")";
        String location = "R" + ((long) p.getRow() + 1) + "-C" + ((long) p.getColumn() + 1);
        String placementError = itemLabel + " cannot be placed on " + location + " since ";

        if (!grid.contains(p) || item.getHeight() > grid.getRows() || item.getWidth() > grid.getColumns()) {
            throw new InvalidPlacementException(placementError + "it does not fit inside the display case.");
        }

        for (int r = p.getRow(); r < item.getHeight() + p.getRow(); r++) {
            for (int c = p.getColumn(); c < item.getWidth() + p.getColumn(); c++) {
                if (!grid.contains(r, c)) {
                    throw new InvalidPlacementException(placementError + "it does not fit inside the display case.");
                }
                ICaseObject occupant = grid.get(r, c);
                if (occupant != null && !occupant.isPlaceable()) {
                    throw new InvalidPlacementException(placementError + "it overlaps an occupied square.");
                }
            }
        }

        if (!hasSupport(item, p, null)) {
            throw new InvalidPlacementException(placementError + "it would be floating in midair.");
        }
    }

    // Checks movability and alternative support for all directly affected items before removal.
    public void validateRemoval(ShopItem item, Map<ShopItem, Location> positions)
            throws InvalidPlacementException {
        if (!item.isMovable()) {
            throw new InvalidPlacementException(item.getName() + " (" + item.getId()
                    + ") is the starting item. It is fixed and cannot be removed.");
        }

        Set<ShopItem> supportedItems = new HashSet<>();
        Location itemLocation = positions.get(item);

        if (itemLocation.getRow() != 0) {
            for (int c = itemLocation.getColumn(); c < itemLocation.getColumn() + item.getWidth(); c++) {
                ICaseObject supportedItem = grid.get(itemLocation.getRow() - 1, c);

                if (supportedItem instanceof ShopItem) {
                    supportedItems.add((ShopItem) supportedItem);
                }
            }

            for (ShopItem supportedItem : supportedItems) {
                if (!hasSupport(supportedItem, positions.get(supportedItem), item)) {
                    throw new InvalidPlacementException(item.getName() + " (" + item.getId()
                            + ") cannot be removed since " + supportedItem.getName()
                            + " (" + supportedItem.getId() + ") would be floating in midair.");
                }
            }
        }
    }

    // Checks for floor support or at least one supporting square, excluding the item being removed.
    private boolean hasSupport(ShopItem item, Location position, ShopItem ignore) {
        if (position.getRow() + item.getHeight() == grid.getRows()) {
            return true;
        }

        for (int c = position.getColumn(); c < position.getColumn() + item.getWidth(); c++) {
            ICaseObject controlSquare = grid.get(position.getRow() + item.getHeight(), c);
            if (controlSquare != null && controlSquare != ignore && controlSquare.providesSupport()) {
                return true;
            }
        }
        return false;
    }
}
