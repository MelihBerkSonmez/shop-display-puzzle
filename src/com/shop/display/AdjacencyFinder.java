package com.shop.display;

import java.util.HashSet;
import java.util.Set;

import com.shop.model.*;
import com.shop.item.*;

public class AdjacencyFinder {

    private final DisplayGrid<ICaseObject> grid;

    public AdjacencyFinder(DisplayGrid<ICaseObject> grid) {
        this.grid = grid;
    }

    public Set<ShopItem> findAdjacentItems(ShopItem item, Location p) {
        Set<ShopItem> adjacent = new HashSet<>();

        int top = p.getRow();
        int left = p.getColumn();
        int bottom = top + item.getHeight() - 1;
        int right = left + item.getWidth() - 1;

        // Upwards and downwards from each column of the item
        for (int col = left; col <= right; col++) {
            searchDirection(item, top, col, -1, 0, adjacent);
            searchDirection(item, bottom, col, 1, 0, adjacent);
        }

        // Leftwards and rightwards from each row of the item
        for (int row = top; row <= bottom; row++) {
            searchDirection(item, row, left, 0, -1, adjacent);
            searchDirection(item, row, right, 0, 1, adjacent);
        }

        return adjacent;
    }

    private void searchDirection(ShopItem item, int row, int col, int rowStep,
                                 int colStep, Set<ShopItem> adjacent) {
        int r = row + rowStep;
        int c = col + colStep;

        while (grid.contains(r, c)) {
            ICaseObject found = grid.get(r, c);
            if (found == null) {
                return;
            }

            // Only shelves let the search continue beyond this square.
            if (!found.allowsAdjacencyThrough()) {
                if (found instanceof ShopItem && found != item) {
                    adjacent.add((ShopItem) found);
                }
                return;
            }
            r += rowStep;
            c += colStep;
        }
    }
}
