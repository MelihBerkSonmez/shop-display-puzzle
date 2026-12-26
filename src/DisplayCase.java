import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * DisplayCase
 */
public class DisplayCase {
    private DisplayGrid<ICaseObject> grid;
    private PlacementValidator validator;
    private AdjacencyFinder adjacency;
    private List<ShopItem> items;
    private Map<ShopItem, Location> positions;

    public DisplayCase(DisplayGrid<ICaseObject> grid, List<ShopItem> items, Location start) throws InvalidPlacementException {
        this.grid = grid;
        validator = new PlacementValidator(grid);
        adjacency = new AdjacencyFinder(grid);
        this.items = items;
        positions = new HashMap<>();
        for(ShopItem item: items){
            if(item.getId() == 'A'){
                placeItem(item, start);
                break;
            }
        }
    }

    public List<ShopItem> getItems(){
        return items;
    }

    public int getRemainingItemCount(){
        return items.size() - positions.size();
    }

    public boolean isPlaced(ShopItem item){
        if(positions.containsKey(item)){return true;}
        return false;
    }

    public String size(){
        return grid.getRows() + "x" + grid.getColumns();
    }

    public boolean isInside(Location p){
        return grid.contains(p);
    }

    public void placeItem(ShopItem item, Location p) throws InvalidPlacementException {
        if(isPlaced(item)){throw new InvalidPlacementException("");}
        validator.validatePlacement(item, p);

        for(int r=p.getRow(); r<item.getHeight() + p.getRow(); r++){
            for(int c=p.getColumn(); c<item.getWidth() + p.getColumn(); c++){
                grid.set(r, c, item);
            }
        }
        positions.put(item, p);
    }

    public void removeItem(ShopItem item) throws InvalidPlacementException {
        if(!isPlaced(item)){throw new InvalidPlacementException("");}
        validator.validateRemoval(item, positions);

        Location p = positions.get(item);
        for(int r=p.getRow(); r<item.getHeight() + p.getRow(); r++){
            for(int c=p.getColumn(); c<item.getWidth() + p.getColumn(); c++){
                grid.set(r, c, new EmptySquare());
            }
        }
        positions.remove(item);
    }

    public void reset(){
        for(ShopItem item: items){
            if(item.getId() != 'A' && isPlaced(item)){
                Location p = positions.get(item);
                for(int r=p.getRow(); r<item.getHeight() + p.getRow(); r++){
                    for(int c=p.getColumn(); c<item.getWidth() + p.getColumn(); c++){
                        grid.set(r, c, new EmptySquare());
                    }
                }
                positions.remove(item);
            }
        }
    }

    public Set<ShopItem> getAdjacentItems(ShopItem item){
        return adjacency.findAdjacentItems(item, positions.get(item));
    }

    public void printDisplayCase(){
        grid.print();
        System.out.println("Items:");

        for(ShopItem item: items){
            Location p = positions.get(item);
            String location = "NOT PLACED";

            if(p != null){
                location = "R" + (p.getRow() + 1)
                        + "-C" + (p.getColumn() + 1);
            }
            if(item.getId() == 'A'){
                location += " (STARTING ITEM)";
            }

            System.out.printf("  %c - %-20s %-7s %-9s %dx%d   ---> %s%n",
                item.getId(),
                item.getName(),
                item.getColor(),
                item.getType().toUpperCase(java.util.Locale.ROOT),
                item.getHeight(),
                item.getWidth(),
                location);
        }
    }
}