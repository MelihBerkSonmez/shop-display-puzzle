import java.util.ArrayList;

/**
 * DisplayGrid
 */
public class DisplayGrid<T extends ICaseObject> {
    private int rows;
    private int cols;
    private ArrayList<ArrayList<GridSquare<T>>> squares;
    
    public DisplayGrid(int rows, int cols, T initial){
        this.rows = rows;
        this.cols = cols;

        squares = new ArrayList<>(rows);
        for(int r=0; r<rows; r++){
            squares.add(r, new ArrayList<>(cols));
            for(int c=0; c<cols; c++){
                GridSquare<T> newSquare = new GridSquare<T>();
                squares.get(r).add(c, newSquare);
                newSquare.set(initial);
            }
        }
    }

    public int getRows(){
        return rows;
    }

    public int getColumns(){
        return cols;
    }

    public boolean contains(int r, int c){
        if(r >= 0 && c >= 0 && r < rows && c < cols){return true;}
        return false;
    }

    public boolean contains(Location location){
        return contains(location.getRow(), location.getColumn());
    }

    public T get(int r, int c){
        if(contains(r, c)){
            return squares.get(r).get(c).get();
        }
        else {throw new IndexOutOfBoundsException();}
    }

    public void set(int r, int c, T value){
        if(contains(r, c)){
            squares.get(r).get(c).set(value);
        }
        else {throw new IndexOutOfBoundsException();}
    }

    public void print(){
        String separator = "    +" + "---+".repeat(cols);

        System.out.print("    ");
        for(int c=0; c<cols; c++){
            System.out.printf(" %-3s", "C" + (c + 1));
        }
        System.out.println();
        System.out.println(separator);

        for(int r=0; r<rows; r++){
            System.out.printf("%-4s|", "R" + (r + 1));
            for(int c=0; c<cols; c++){
                T object = get(r, c);
                String symbol = object == null ? "" : object.getSymbol();
                symbol = symbol == null ? "" : symbol.trim();

                if(symbol.isEmpty() || symbol.equals(".")){
                    symbol = "   ";
                }
                else if(symbol.equals("#") || symbol.equals("X")){
                    symbol = symbol.repeat(3);
                }
                else if(symbol.length() == 1){
                    symbol = " " + symbol + " ";
                }

                System.out.printf("%-3.3s|", symbol);
            }
            System.out.println();
            System.out.println(separator);
        }
    }
}