package kishore;
import java.util.ArrayList;
public class Member {
    private int memberID;
    private String name;
    private String email;
    private String phone;
    private String address;
    private String password;
    private ArrayList<Integer> borrowedBooks = new ArrayList<>();
    public Member(int memberID, String name, String email, String phone, String address, String password) {
        this.memberID = memberID;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.password = password;
    }
    public int getMemberID() {
        return memberID;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }   
    public String getPhone() {
        return phone;
    }
    public String getAddress() {
        return address;
    }
    public String getPassword() {
        return password;
    }
    public void borrowBook(int bookId){
        borrowedBooks.add(bookId);
    }
    public ArrayList<Integer> getBorrowedBooks() {
        return borrowedBooks;
    }
    public void returnBook(int bookId){
        if(!borrowedBooks.contains(bookId)){
            System.out.println("Book not found"+bookId);
            return;
        }
        borrowedBooks.remove(Integer.valueOf(bookId));
    }
}
