import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books = new ArrayList<Book>();

    public void addBook(Book book) {
//    books.get(i).getIsbn()
//        if (books.contains(book.getIsbn())) {
//            System.out.println("A book with this ISBN already exists.");
//        } else {
//            books.add(book);
//            System.out.println("Book added successfully.");
//        }
        books.add(book);
        System.out.println("Book added");
    }

    public void removeBook(String isbn) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getIsbn().equals(isbn)) {
                books.remove(i);
                System.out.println("Book removed");
                return;
            }
        }
        System.out.println("Book not found");
    }

    public Book searchBook(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    public void listBooks() {
        if (books.size() == 0) {
            System.out.println("No books");
        } else {
            for (Book book : books) {
                System.out.println(book);
            }
        }
    }
}
