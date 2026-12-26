
/** Fixed StaticSquare features. Subclasses specialize support and visibility by overriding. */
public abstract class StaticSquare implements ICaseObject {

    //Naturally, StaticSquare is not movable, placeable
    //And they do provide support and do not allow adjacency through

    @Override
    public boolean isMoveable() {
        return false;
    }

    @Override
    public boolean isPlaceable() {
        return false;
    }

    @Override
    public boolean provideSupport() {
        return true;
    }

    @Override
    public boolean allowsAdjacencyThrough() {
        return false;
    }
}
