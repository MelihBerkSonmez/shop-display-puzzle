package com.shop.model;

import com.shop.display.DisplayCase;
import com.shop.exception.CustomerLeftException;
import com.shop.item.ShopItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Customer {

    public int shop(DisplayCase display) throws CustomerLeftException {
        List<ShopItem> items = display.getItems();
        List<ShopItem> bought = new ArrayList<>();

        ShopItem last = findStartingItem(items);
        bought.add(last);
        System.out.println("The customer sees the starting item "
                + last.description() + " and buys it.");

        while (bought.size() < items.size()) {
            ShopItem next = chooseNext(display, last, bought);

            String reason = "type";
            if (next.getColor() == last.getColor()) {
                reason = "color";
            }
            System.out.println("The customer buys " + next.description()
                    + " ---> same " + reason + " as " + label(last) + ".");

            bought.add(next);
            last = next;
        }

        return bought.size();
    }

    private ShopItem findStartingItem(List<ShopItem> items) {
        for (ShopItem item : items) {
            if (!item.isMovable()) {
                return item;
            }
        }
        throw new IllegalStateException("The display case has no starting item.");
    }

    private ShopItem chooseNext(DisplayCase display, ShopItem last,
            List<ShopItem> bought) throws CustomerLeftException {
        Set<ShopItem> adjacent = display.getAdjacentItems(last);
        List<ShopItem> candidates = new ArrayList<>();
        String names = "";

        // Going through all items keeps the candidates in ID order
        for (ShopItem item : display.getItems()) {
            if (adjacent.contains(item) && !bought.contains(item)
                    && last.matches(item)) {
                candidates.add(item);
                names = names + " " + label(item);
            }
        }

        if (candidates.isEmpty()) {
            throw new CustomerLeftException("There is no matching item next to "
                    + label(last) + ".", bought.size());
        }

        if (candidates.size() > 1) {
            throw new CustomerLeftException("The customer cannot decide between:"
                    + names, bought.size());
        }

        return candidates.get(0);
    }

    private String label(ShopItem item) {
        return item.getName() + " (" + item.getId() + ")";
    }
}
