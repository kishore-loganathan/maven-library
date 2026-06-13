package kishore;

import java.util.*;

public class Library {
    private HashMap<Integer, Books> books;
    private HashMap<Integer,Member> members;
    public Library() {
        this.books = new HashMap<>();
        this.members = new HashMap<>();
    }

    public void addBook(Books book) {
        this.books.put(book.getBookID(), book);
        System.out.println("Book added successfully");
    }
    public int getNumberOfBooks() {
        return books.size();
    }

    public boolean containsBook(Books book) {
        return this.books.containsKey(book.getBookID());
    }
    public void addMember(Member member) {
        this.members.put(member.getMemberID(), member);
    }
    public int getNumberOfMembers() {
        return members.size();
    }
    public void borrowBook(int memberId,int bookId){
        if(!members.containsKey(memberId)){
            System.out.println("Member not found"+memberId+" "+members);
            return;
        }
        if(!books.containsKey(bookId)){
            System.out.println("Book not found"+bookId+" "+books);
            return;
        }
        Member member = members.get(memberId);
        Books book = books.get(bookId);
        if(book.addBorrower(memberId))
            {
            member.borrowBook(bookId);
            System.out.println("Book borrowed successfully");
        }
    }
    public int getNumberOfBorrowedBooks(int memberId){
        if(!members.containsKey(memberId)){
            System.out.println("Member not found");
            return 0;
        }
        Member member = members.get(memberId);
        return member.getBorrowedBooks().size();
    }
    public void returnBook(int memberId,int bookId){
        if(!members.containsKey(memberId)){
            System.out.println("Member not found"+memberId+" "+members);
            return;
        }
        if(!books.containsKey(bookId)){
            System.out.println("Book not found"+bookId+" "+books);
            return;
        }
        Member member = members.get(memberId);
        Books book = books.get(bookId);
        book.returnBorrower(memberId); 
        member.returnBook(bookId);
            System.out.println("Book returned successfully");
    }
    public ArrayList<String> getavailablebooks()
    {
       ArrayList<String> availablebooks = new ArrayList<>();
        for(Map.Entry<Integer,Books> entry:books.entrySet()){
            if(entry.getValue().getAvailableQuantity()>0)
            {
                availablebooks.add(entry.getValue().getBookName());
            }
        }
        return availablebooks;

    }
}
