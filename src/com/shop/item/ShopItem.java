package com.shop.item;

import com.shop.model.*;

public abstract class ShopItem implements ICaseObject {
    private final char id;
    private final String name;
    private final Color color;
    private final Size size;

    //Protected constructor to be called by subclasses
    protected ShopItem(char id, String name, Color color, Size size){
        this.id= Character.toUpperCase(id); //Ensure the id is always stored as an uppercase character example:'A','B'...
        this.name= name;
        this.color= color;
        this.size= new Size(size);//Even though size is immutable, it is better to be safe and create a new Size object to avoid any potential issues
    }

    //Getters
    public char getId(){return id;}
    public String getName(){return name;}
    public Color getColor(){return color;}
    public Size getSize(){return new Size(size);} //Return a new Size object to ensure that the original size cannot be modified from outside the class
    public int getHeight(){return size.getHeight();}
    public int getWidth(){return size.getWidth();}
    public abstract String getType(); //Abstract method to be implemented by subclasses to return the type of the item
    
    //Comparing ıtems by their color and type
    public boolean matches(ShopItem other){
        if(other==null){return false;}//If the other item is null, return false
        return (this.color==other.color || this.getType().equalsIgnoreCase(other.getType()));//Return true only if they are the same color OR the same type (Ignore case for type comparison)
    }

    //Implementing ICaseObject interface methods
    @Override
    public String getSymbol(){return String.valueOf(id);}//Return the id as a string to be used as the symbol for the item
    
    @Override
    public boolean isMovable(){
        if(id=='A'){return false;}//Starting items is NOT movable
        else{return true;}//All other items are movable
    }
    
    @Override
    public boolean isPlaceable(){return false;}//Items cannot overlap with other items
    
    @Override
    public boolean providesSupport(){return true;}//All items provide support for objects above them
    
    @Override
    public boolean allowsAdjacencyThrough(){return false;}//All items do NOT allow adjacency through them
    
    public String description(){
        return name + " (" + id + ") [" + color + " " + getType() + "]";//Return a string representation of the item in the format "name (id) [color type]"
    }

    @Override
    public String toString(){
        return description()+" "+size;//Return a string representation of the item including its size in the format "name (id) [color type] heightxwidth"
    }
    

}
