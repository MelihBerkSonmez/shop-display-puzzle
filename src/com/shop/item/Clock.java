package com.shop.item;

import com.shop.model.Color;
import com.shop.model.Size;

public class Clock extends ShopItem{
    public Clock(char id, String name, Color color, Size size){
        super(id,name,color,size);
    }

    @Override
    public String getType(){return "CLOCK";}//Return the type of the item as "CLOCK"

}
