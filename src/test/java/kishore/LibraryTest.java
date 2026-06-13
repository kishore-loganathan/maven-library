package kishore;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;

public class LibraryTest {
    Library library = new Library();
    @Test
    void testAddBook_successfullyAddsNewBook() {

        Books book = new Books(1, "The Hitchhiker's Guide to the Galaxy", "Douglas Adams", "Sci-Fi", 12.99, 5);

        library.addBook(book);

        assertEquals(1, library.getNumberOfBooks());
     
    }
    @Test
    void testAddMember_successfullyAddsNewMember() {
        Member member = new Member(1, "John Doe", "john.doe@example.com", "1234567890", "123 Main St", "123456");
        library.addMember(member);
        assertEquals(1, library.getNumberOfMembers());
     
    }
    @Test
    void testborrowBook_successfullyBorrowBook() {
        Books book = new Books(1, "The Hitchhiker's Guide to the Galaxy", "Douglas Adams", "Sci-Fi", 12.99, 5);
        library.addBook(book);
        Member member = new Member(1, "John Doe", "john.doe@example.com", "1234567890", "123 Main St", "123456");
        library.addMember(member);
        library.borrowBook(1, 1);
        assertEquals(1, library.getNumberOfBorrowedBooks(1));
    }
    @Test
    void testreturnBook_successfullyReturnBook() {
        Books book = new Books(1, "The Hitchhiker's Guide to the Galaxy", "Douglas Adams", "Sci-Fi", 12.99, 5);
        library.addBook(book);
        Member member = new Member(1, "John Doe", "john.doe@example.com", "1234567890", "123 Main St", "123456");
        library.addMember(member);
        library.borrowBook(1, 1);
        library.returnBook(1, 1);
        assertEquals(0, library.getNumberOfBorrowedBooks(1));
    }
    @Test
     void testavailablebook_sucessfullyavailbleBook()
     {
        Books book = new Books(1, "The Hitchhiker's Guide to the Galaxy", "Douglas Adams", "Sci-Fi", 12.99, 5);
        library.addBook(book);
        assertEquals(List.of("The Hitchhiker's Guide to the Galaxy"), library.getavailablebooks());
}
}

 