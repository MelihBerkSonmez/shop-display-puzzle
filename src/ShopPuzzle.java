import java.util.Scanner;

public class ShopPuzzle {
    private DisplayCase display;

    public ShopPuzzle() {
        //Supposed to run console menu
    }

    /**
     * Private inner class to be used as a helper in ShopPuzzle.
     * Handles the command line prompts and inputs.
     */
    private class ConsoleMenu {
        private final Scanner input = new Scanner(System.in);

        void run() {

        }

        //Private (Auxiliary) Methods

        /**
         * Outputs the given prompt using {@code System.out}.
         * And then using the {@code Scanner} object returns to the
         * input as a string.
         *
         * @param prompt the prompt to be printed on the command line
         * @return the returned (and trimmed) String by {@code Scanner.nextLine()}
         */
        private String ask(String prompt) {
            System.out.print(prompt);
            return input.nextLine().trim();
        }

        /**
         * Loads the display case object using the {@code PuzzleFileReader} object.
         * File path is gathered by user prompt. Throws an {@code InvalidPuzzleFileException}
         * if the given file does not satisfy the puzzle conditions.
         *
         * @throws InvalidPuzzleFileException if the file contains invalid puzzle
         */
        private void load() {
            //after the implementation of PuzzleFileReader
            //I'll check the .txt extension problem
            PuzzleFileReader reader = new PuzzleFileReader();

            while (display == null) {
                String path = ask("Please enter the name of the puzzle file: ");
                try {
                    display = reader.readPuzzle(path);
                } catch (InvalidPuzzleFileException e) {
                    System.out.println("INCORRECT INPUT: " + e.getMessage());
                }
            }
            System.out.println("The puzzle file has been loaded. The display case (" + display.size() + ") is being prepared.");
            System.out.println("Your goal is to place all items so that the customer buys every single one of them.");
            System.out.println("\nThe initial state of the display case:");
            display.printDisplayCase();
        }

        /**
         * Prompts the menu to the user, and returns the user input.
         *
         * @return the input given by the user, obtained by a {@code Scanner} object.
         */
        private String choice() {
            System.out.println("\n=====> MAIN MENU (Items left to place: " + display.getRemainingItemCount() + ")");
            System.out.println("[1] Show the display case\n[2] Place an item\n[3] Remove an item");
            System.out.println("[4] Open the shop!\n[5] Reset the display case\n[6] Quit");

            String answer = ask("Please enter your choice: ");

            while (!answer.matches("[1-6]")) {
                answer = ask("INCORRECT INPUT: Please enter a choice from 1 to 6: ");
            }

            return answer;
        }

    }
}
