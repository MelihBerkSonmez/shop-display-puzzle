package com.shop.model;

import java.util.*;

//Represents the size of an item in terms of height and width
public class Size {
    private final int height;
    private final int width;

    //Parameterized constructor
    public Size(int height,int width){
        if(height<=0 ||width<=0){throw new IllegalArgumentException("Height and width must be positive integers.");} //If the given values are not positive integers, throw an exception because size cannot be negative or zero
        this.height =height;
        this.width=width;}

    //Copy constructor
    public Size(Size other){
        if(other==null){throw new IllegalArgumentException("Cannot copy from a null Size object.");} //If the given Size object is null, throw an exception
        this.height=other.height;
        this.width=other.width;}
    
    //Getters
    public int getHeight(){return height;}
    public int getWidth(){return width;}

    //Calculating area as height*width
    public long getArea(){
        return (long) height*width;} // (long) turns area into a long type 
    
    
    @Override
    public int hashCode(){
        return Objects.hash(height,width);}
    
    //Overriding equals method accordingly
    @Override
    public boolean equals(Object obj){
        if(this==obj){
            return true;}
        if(obj==null || this.getClass()!=obj.getClass()){
            return false;}
        Size other =(Size) obj; //Downcasting
        return (this.height==other.height && this.width==other.width);}
    
    //Overriding toString method
    @Override
    public String toString(){
        return (height+ "x"+width);//Returns the size in the format "heightxwidth"
    }
}

