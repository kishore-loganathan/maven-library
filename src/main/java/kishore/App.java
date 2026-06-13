package kishore;

import kishore.ConsoleUI;

public class App {
    public static void main(String[] args) {
        Library library = new Library();
        ConsoleUI consoleUI = new ConsoleUI(library);
        consoleUI.displayMenu();
    }
}
