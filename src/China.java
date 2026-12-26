public class China extends ShopItem{
    public China(char id ,String name,Color color, Size size){
        super(id,name,color,size);
    }

    @Override
    public String getType(){return "CHINA";}//Return the type of the item as "CHINA"
}
