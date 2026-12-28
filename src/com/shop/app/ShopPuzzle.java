package com.shop.app;

import java.util.NoSuchElementException;
import java.util.Scanner;

import com.shop.display.*;
import com.shop.model.*;
import com.shop.exception.*;
import com.shop.item.*;
import com.shop.io.PuzzleFileReader;

public class ShopPuzzle {
    private DisplayCase display;

    public ShopPuzzle() {
        ConsoleMenu menu = new ConsoleMenu();

        try {
            menu.run();
        } catch (NoSuchElementException e) {
            // if no line was found - Scanner
            System.out.println("Input ended.");
        }
    }

    /**
     * Private inner class to be used as a helper in ShopPuzzle.
     * Handles the command line prompts and inputs.
     */
    private class ConsoleMenu {
        private final Scanner input = new Scanner(System.in);

        /**
         * Loads the puzzle and prompts the main menu until the user
         * solves the puzzle or chooses to quit.
         */
        void run() {
            System.out.println("Welcome to Shop Display Puzzle App.");
            load();

            while (true) {
                String answer = choice();

                try {
                    switch (answer) {
                        case "1":
                            display.printDisplayCase();
                            break;
                        case "2":
                            change(true);
                            break;
                        case "3":
                            change(false);
                            break;
                        case "4":
                            if (open()) {
                                return;
                            }
                            break;
                        case "5":
                            display.reset();
                            System.out.println("The display case has been reset.");
                            display.printDisplayCase();
                            break;
                        case "6":
                            return;
                    }
                } catch (InvalidPlacementException e) {
                    System.out.println("ERROR (InvalidPlacementException): " + e.getMessage());
                }
            }
        }

        // Private (Auxiliary) Methods

        /**
         * Outputs the given prompt using {@code System.out}.
         * Then reads a line using the {@code Scanner} object.
         *
         * @param prompt the prompt to be printed on the command line
         * @return the trimmed string returned by {@code Scanner.nextLine()}
         */
        private String ask(String prompt) {
            System.out.print(prompt);
            return input.nextLine().trim();
        }

        /**
         * Loads the display case object using the {@code PuzzleFileReader} object.
         * If the file cannot be loaded, asks the user for the file path again.
         */
        private void load() {
            PuzzleFileReader reader = new PuzzleFileReader();

            while (display == null) {
                String path = ask("Please enter the name of the puzzle file: ");
                try {
                    display = reader.readPuzzle(path);
                } catch (InvalidPuzzleFileException e) {
                    System.out.println("INCORRECT INPUT: " + e.getMessage());
                }
            }
            System.out.println("The puzzle file has been loaded. The display case (" + display.size()
                    + ") is being prepared.");
            System.out.println("Your goal is to place all items so that the customer buys "
                    + "every single one of them.");
            System.out.println("\nThe initial state of the display case:");
            display.printDisplayCase();
        }

        /**
         * Prompts the menu to the user, and returns the user input.
         *
         * @return the input given by the user, obtained by a {@code Scanner} object.
         */
        private String choice() {
            System.out.println("\n=====> MAIN MENU (Items left to place: "
                    + display.getRemainingItemCount() + ")");
            System.out.println("[1] Show the display case\n[2] Place an item\n[3] Remove an item");
            System.out.println("[4] Open the shop!\n[5] Reset the display case\n[6] Quit");

            String answer = ask("Please enter your choice: ");

            while (!answer.matches("[1-6]")) {
                answer = ask("INCORRECT INPUT: Please enter a choice from 1 to 6: ");
            }

            return answer;
        }

        /**
         * Asks the user for an item ID. If the given ID is invalid or the
         * item is already in the requested state, asks for another ID.
         *
         * @param placing true for placement, false for removal
         * @return the selected item in the display case's item list
         */
        private ShopItem select(boolean placing) {
            String action = "remove";
            if (placing) {
                action = "place";
            }

            while (true) {
                String id = ask("Please enter the ID of the item you want to " + action + ": ");

                for (ShopItem item : display.getItems()) {
                    if (id.equalsIgnoreCase(String.valueOf(item.getId()))) {
                        boolean placed = display.isPlaced(item);

                        if ((placing && !placed) || (!placing && placed)) {
                            return item;
                        }
                        break;
                    }
                }

                if (placing) {
                    System.out.println("INCORRECT INPUT: Please enter the ID of an unplaced item.");
                } else {
                    System.out.println("INCORRECT INPUT: Please enter the ID of a placed item.");
                }
            }
        }

        /**
         * Asks for the location of the top-left square of the given item.
         * Whether the whole item fits is checked later by {@code DisplayCase}.
         *
         * @param item the item to be placed
         * @return a valid location inside the display case
         */
        private Location location(ShopItem item) {
            String answer = ask("Please enter the location of the top-left square for "
                    + item.getName() + " (" + item.getId() + ") (" + item.getSize() + "): ");

            while (true) {
                try {
                    Location location = Location.parse(answer);

                    if (display.isInside(location)) {
                        return location;
                    }
                } catch (IllegalArgumentException e) {
                    // An invalid format and an out-of-bounds location use the same prompt.
                }

                answer = ask("INCORRECT INPUT: The location is not valid. Please reenter the location: ");
            }
        }

        /**
         * Places or removes an item according to the user's choice.
         * Prints the new state of the display case if the operation succeeds.
         *
         * @param placing true for placement, false for removal
         * @throws InvalidPlacementException if the placement or removal breaks a puzzle rule
         */
        private void change(boolean placing) throws InvalidPlacementException {
            int remaining = display.getRemainingItemCount();

            if (placing && remaining == 0) {
                System.out.println("There are no items left to place.");
                return;
            }

            // If the starting item is the only item on display, there is nothing to remove.
            if (!placing && display.getItems().size() - remaining == 1) {
                System.out.println("There are no movable items to remove.");
                return;
            }

            ShopItem item = select(placing);
            String name = item.getName() + " (" + item.getId() + ")";

            if (placing) {
                Location position = location(item);
                display.placeItem(item, position);

                // Location uses 0-based indexing internally.
                String address = "R" + (position.getRow() + 1) + "-C" + (position.getColumn() + 1);
                System.out.println(name + " has been placed on " + address + ".");
            } else {
                display.removeItem(item);
                System.out.println(name + " has been removed.");
            }

            System.out.println("The new state of the display case:");
            display.printDisplayCase();
        }

        /**
         * Opens the shop if all items are placed. If the customer leaves
         * without buying all of them, the user can try again with the same display.
         *
         * @return true if the customer bought all the items, false otherwise
         */
        private boolean open() {
            if (display.getRemainingItemCount() > 0) {
                System.out.println("Please place all items before opening the shop.");
                return false;
            }

            System.out.println("---> THE SHOP IS OPEN! A customer walks in...");

            Customer customer = new Customer();
            int total = display.getItems().size();

            try {
                int sold = customer.shop(display);
                System.out.println("Sold items: " + sold + "/" + total);
                System.out.println("******** ALL ITEMS ARE SOLD! ********");
                System.out.println("The puzzle has been SUCCESSFULLY solved!");
                return true;
            } catch (CustomerLeftException e) {
                System.out.println("FAILURE (CustomerLeftException): " + e.getMessage());
                System.out.println("Sold items: " + e.sold + "/" + total);
                System.out.println("All items are back on display. Try again!");
                return false;
            }
        }
    }
}
