import java.util.*;

public class LibraryManager {
    private Library library = new Library();
    private Scanner scanner = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("Library Menu:");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Search Book");
            System.out.println("4. List Books");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 : addBookMenu();break;
                case 2 : removeBookMenu();break;
                case 3 : searchBookMenu();break;
                case 4 : library.listBooks();break;

                default : System.out.println("Invalid choice.");
            }
        }
    }

    private void addBookMenu() {
        System.out.print("Enter book type (book/ebook): ");
        String type = scanner.nextLine();

        System.out.print("Enter title: ");
        String title = scanner.nextLine();

        System.out.print("Enter author: ");
        String author = scanner.nextLine();

        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();

        System.out.print("Is available (true/false): ");
        boolean available = scanner.nextBoolean();

        scanner.nextLine();

        if (type.equalsIgnoreCase("ebook")) {
            System.out.print("Enter file size (MB): ");
            int fileSize = scanner.nextInt();
            scanner.nextLine(); // consume newline
            EBook ebook = new EBook(title, author, isbn, available, fileSize);
            library.addBook(ebook);
        } else {
            Book book = new Book(title, author, isbn, available);
            library.addBook(book);
        }
    }

    private void removeBookMenu() {
        System.out.print("Enter ISBN to remove: ");
        String isbn = scanner.nextLine();
        library.removeBook(isbn);
    }

    private void searchBookMenu() {
        System.out.print("Enter title to search: ");
        String title = scanner.nextLine();
        Book book = library.searchBook(title);
        if (book != null) {
            System.out.println("Found: " + book);
        } else {
            System.out.println("Book not found.");
        }
    }
}
