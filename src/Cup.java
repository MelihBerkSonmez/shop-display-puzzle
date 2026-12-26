public class Cup extends ShopItem{
    //Constructor
    public Cup(char id,String name,Color color,Size size){
        super(id,name,color,size);
    }

    @Override
    public String getType(){return "CUP";}//Return the type of the item as "CUP"

}
