package kishore;

import java.util.Scanner;

public class ConsoleUI {
    private Library library;
    private Scanner scanner;

    public ConsoleUI(Library library) {
        this.library = library;
        this.scanner = new Scanner(System.in);
    }

    public void displayMenu() {
        while (true) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. Add member");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Display All Books");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    addBookFromUserInput();
                    break;
                case 2:
                    addMemberFromUserInput();
                    break;
                case 3:
                    borrowBookFromUserInput();
                    break;
                case 4:
                    returnBookFromUserInput();
                    break;
                case 5:
                    displayAllBooks();
                    break;
                case 6:
                    System.out.println("Thank you for using the library!");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }

    private void addBookFromUserInput() {
        System.out.println("\nEnter the book details:");
        System.out.print("1. Book ID: ");
        int bookID = Integer.parseInt(scanner.nextLine());

        System.out.print("2. Book Name: ");
        String bookName = scanner.nextLine();

        System.out.print("3. Book Author: ");
        String bookAuthor = scanner.nextLine();

        System.out.print("4. Book Genre: ");
        String bookGenre = scanner.nextLine();

        System.out.print("5. Book Price: ");
        double bookPrice = Double.parseDouble(scanner.nextLine());

        System.out.print("6. Book Quantity: ");
        int bookQuantity = Integer.parseInt(scanner.nextLine());

        Books newBook = new Books(bookID, bookName, bookAuthor, bookGenre, bookPrice, bookQuantity);
        library.addBook(newBook);
       
        System.out.println("Book added successfully!");
    }
    private void addMemberFromUserInput() {
        System.out.println("\nEnter the member details:");
        System.out.print("1. Member ID: ");
        int memberID = Integer.parseInt(scanner.nextLine());
        System.out.print("2. Member Name: ");
        String name = scanner.nextLine();
        System.out.print("3. Member Email: ");
        String email = scanner.nextLine();
        System.out.print("4. Member Phone: ");
        String phone = scanner.nextLine();
        System.out.print("5. Member Address: ");
        String address = scanner.nextLine();
        System.out.print("6. Member Password: ");
        String password = scanner.nextLine();
        Member newMember = new Member(memberID, name, email, phone, address, password);
        library.addMember(newMember);
        System.out.println("Member added successfully!");
        System.out.println("Member ID: " + memberID);
        System.out.println("Member Name: " + name);
        System.out.println("Member Email: " + email);
        System.out.println("Member Phone: " + phone);
        System.out.println("Member Address: " + address);
        System.out.println("Member Password: " + password);
    }

    private void borrowBookFromUserInput() {
        System.out.println("\nEnter the borrow book details:");
        System.out.print("1. Member ID: ");
        int memberID = Integer.parseInt(scanner.nextLine());
        System.out.print("2. Book ID: ");
        int bookID = Integer.parseInt(scanner.nextLine());
        library.borrowBook(memberID, bookID);
        System.out.println("Book borrowed successfully!");
    }
    private void returnBookFromUserInput() {
        System.out.println("\nEnter the return book details:");
        System.out.print("1. Member ID: ");
        int memberID = Integer.parseInt(scanner.nextLine());
        System.out.print("2. Book ID: ");
        int bookID = Integer.parseInt(scanner.nextLine());
        library.returnBook(memberID, bookID);
        System.out.println("Book returned successfully!");
    }
    private void displayAllBooks() {
     System.out.println("\n--- All Books in Library ---");
     System.out.println( library.getavailablebooks());
    }


    
}