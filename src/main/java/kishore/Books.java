package kishore;

import java.util.ArrayList;

public class Books {
    private int bookID;
    private String bookName;
    private String bookAuthor;
    private String bookGenre;
    private double bookPrice;
    private int bookQuantity;
    private int availableQuantity;
    private ArrayList<Integer> borrowers = new ArrayList<>();

    public Books(int bookID, String bookName, String bookAuthor, String bookGenre, double bookPrice, int bookQuantity) {
        this.bookID = bookID;
        this.bookName = bookName;
        this.bookAuthor = bookAuthor;
        this.bookGenre = bookGenre;
        this.bookPrice = bookPrice;
        this.bookQuantity = bookQuantity;
        this.availableQuantity = bookQuantity;
    }

    // Getters for all fields (useful for testing and other parts of the app)
    public int getBookID() {
        return bookID;
    }

    public String getBookName() {
        return bookName;
    }

    public String getBookAuthor() {
        return bookAuthor;
    }

    public String getBookGenre() {
        return bookGenre;
    }

    public double getBookPrice() {
        return bookPrice;
    }

    public int getBookQuantity() {
        return bookQuantity;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    public ArrayList<Integer> getBorrowers() {
        return borrowers;
    }

    public boolean addBorrower(int borrowerId) {
        if (availableQuantity <= 0) {
            System.out.println("Book is not available" + availableQuantity);
            return false;
        }
        borrowers.add(borrowerId);
        availableQuantity--;
        return true;
    }

    public boolean returnBorrower(int borrowerId) {
        if (!borrowers.contains(borrowerId)) {
            System.out.println("Borrower not found" + borrowerId);
            return false;
        }
        borrowers.remove(Integer.valueOf(borrowerId));
        availableQuantity++;
        return true;
    }
}
