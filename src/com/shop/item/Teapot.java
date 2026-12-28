package com.shop.item;

import com.shop.model.Color;
import com.shop.model.Size;

public class Teapot extends ShopItem {
    //Constructor
    public Teapot(char id, String name, Color color, Size size){
        super(id,name,color,size); //Call the constructor of the superclass ShopItem
    }

    @Override
    public String getType(){return "TEAPOT";}//Return the type of the item as "TEAPOT"
}