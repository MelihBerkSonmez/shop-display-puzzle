import java.util.Map;
import java.util.Set;
import java.util.HashSet;

/**
 * PlacementValidator
 */
public class PlacementValidator {
    private DisplayGrid<ICaseObject> grid;

    public PlacementValidator(DisplayGrid<ICaseObject> grid){
        this.grid = grid;
    }

    public void validatePlacement(ShopItem item, Location p) throws InvalidPlacementException {
        for(int r=p.getRow(); r<item.getHeight() + p.getRow(); r++){
            for(int c=p.getColumn(); c<item.getWidth() + p.getColumn(); c++){
                if(!grid.contains(r, c)){throw new InvalidPlacementException("The item does not fit inside the display case.");}
                if(!grid.get(r, c).isPlaceable()){throw new InvalidPlacementException("The item overlaps an occupied square.");}
            }
        }

        if(!hasSupport(item, p, null)){throw new InvalidPlacementException("The item would be floating in midair.");}
    }

    public void validateRemoval(ShopItem item, Map<ShopItem, Location> positions) throws InvalidPlacementException {
        if(!item.isMovable()){throw new InvalidPlacementException("The starting item is fixed and cannot be removed.");}

        Set<ShopItem> supportedItems = new HashSet<>();
        Location itemLocation = positions.get(item);

        if(itemLocation.getRow() != 0){
            for(int c=itemLocation.getColumn(); c<itemLocation.getColumn() + item.getWidth(); c++){
                ICaseObject supportedItem = grid.get(itemLocation.getRow() - 1, c);

                if(supportedItem instanceof ShopItem){
                    supportedItems.add((ShopItem) supportedItem);
                }
            }
            
            for(ShopItem supportedItem: supportedItems){
                if(!hasSupport(supportedItem, positions.get(supportedItem), item)){
                    throw new InvalidPlacementException("Removing this item would leave another item floating in midair");
                }
            }
        }
    }

    private boolean hasSupport(ShopItem item, Location position, ShopItem ignore){
        if(position.getRow() + item.getHeight() == grid.getRows()){return true;}

        for(int c=position.getColumn(); c<position.getColumn() + item.getWidth(); c++){
            ICaseObject controlSquare = grid.get(position.getRow() + item.getHeight(), c);
            if(controlSquare.providesSupport() && controlSquare != ignore){
                return true;
            }
        }
        return false;
    }
}