/**
 * InvalidPlacementException
 */
public class InvalidPlacementException extends Exception {
    // Creates a checked exception with the reason for an invalid placement or removal.
    public InvalidPlacementException(String message){
        super(message);
    }
}