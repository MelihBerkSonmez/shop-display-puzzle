public class Painting extends ShopItem{
    public Painting(char id,String name,Color color,Size size){
        super(id,name,color,size);
    }

    @Override
    public String getType(){return "PAINTING";}//Return the type of the item as "PAINTING"

}
