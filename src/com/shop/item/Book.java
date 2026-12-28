package com.shop.item;

import com.shop.model.Color;
import com.shop.model.Size;

public class Book extends ShopItem{
    public Book(char id, String name, Color color, Size size){
        super(id,name,color,size);
    }

    @Override
    public String getType(){return "BOOK";}//Return the type of the item as "BOOK"

}
