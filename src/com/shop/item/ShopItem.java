package com.shop.item;

import com.shop.model.*;

public abstract class ShopItem implements ICaseObject {
    private final char id;
    private final String name;
    private final Color color;
    private final Size size;

    protected ShopItem(char id, String name, Color color, Size size) {
        this.id = Character.toUpperCase(id);
        this.name = name;
        this.color = color;
        this.size = new Size(size);
    }

    public char getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Color getColor() {
        return color;
    }

    public Size getSize() {
        return new Size(size);
    }

    public int getHeight() {
        return size.getHeight();
    }

    public int getWidth() {
        return size.getWidth();
    }

    public abstract String getType();

    // The customer accepts a match on either color or type.
    public boolean matches(ShopItem other) {
        if (other == null) {
            return false;
        }
        return color == other.color || getType().equalsIgnoreCase(other.getType());
    }

    @Override
    public String getSymbol() {
        return String.valueOf(id);
    }

    @Override
    public boolean isMovable() {
        // The starting item is always fixed.
        return id != 'A';
    }

    @Override
    public boolean isPlaceable() {
        return false;
    }

    @Override
    public boolean providesSupport() {
        return true;
    }

    @Override
    public boolean allowsAdjacencyThrough() {
        return false;
    }

    // The shopping trip shows the item details without its size.
    public String description() {
        return name + " (" + id + ") [" + color + " " + getType() + "]";
    }

    @Override
    public String toString() {
        return description() + " " + size;
    }
}
