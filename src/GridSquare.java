/**
 * GridSquare
 */
public class GridSquare<T extends ICaseObject> {
    private T occupant;

    public T get(){
        return occupant;
    }

    public void set(T object){
        occupant = object;
    }
    
}