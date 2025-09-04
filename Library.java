// File: Library.java
import java.util.*;

public class Library {
    private List<Book> books;
    private List<User> users;

    public Library() {
        books = new ArrayList<>();
        users = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully.");
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void registerUser(User user) {
        users.add(user);
        System.out.println("User registered successfully.");
    }

    public void borrowBook(int userId, int bookId) {
        User user = findUser(userId);
        Book book = findBook(bookId);

        if (user == null || book == null) {
            System.out.println("Invalid User ID or Book ID.");
            return;
        }
        if (book.isBorrowed()) {
            System.out.println("Book is already borrowed.");
            return;
        }

        book.borrow();
        user.borrowBook(book);
        System.out.println(user.getName() + " borrowed " + book.getTitle());
    }

    public void returnBook(int userId, int bookId) {
        User user = findUser(userId);
        Book book = findBook(bookId);

        if (user == null || book == null) {
            System.out.println("Invalid User ID or Book ID.");
            return;
        }
        if (!book.isBorrowed()) {
            System.out.println("Book was not borrowed.");
            return;
        }

        book.returned();
        user.returnBook(book);
        System.out.println(user.getName() + " returned " + book.getTitle());
    }

    private User findUser(int id) {
        for (User user : users) {
            if (user.getId() == id) return user;
        }
        return null;
    }

    private Book findBook(int id) {
        for (Book book : books) {
            if (book.getId() == id) return book;
        }
        return null;
    }
}
