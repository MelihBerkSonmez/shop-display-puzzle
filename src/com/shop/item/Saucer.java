package com.shop.item;

import com.shop.model.Color;
import com.shop.model.Size;

public class Saucer extends ShopItem{
    public Saucer(char id, String name, Color color, Size size){
        super(id,name,color,size);
    }

    @Override
    public String getType(){return "SAUCER";}//Return the type of the item as "SAUCER"

}
