import java.util.ArrayList;

public class Library {
    ArrayList<Book> books = new ArrayList<>();

    void addBook(Book b) {
        books.add(b);
        System.out.println("Book added.");
    }

    void showBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        for (Book b : books)
            System.out.println(b);
    }

    void issueBook(int id) {
        for (Book b : books) {
            if (b.id == id) {
                if (b.issued)
                    System.out.println("Already issued.");
                else {
                    b.issued = true;
                    System.out.println("Book issued.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }

    void returnBook(int id) {
        for (Book b : books) {
            if (b.id == id) {
                if (!b.issued)
                    System.out.println("Book was not issued.");
                else {
                    b.issued = false;
                    System.out.println("Book returned.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }

    void search(String keyword) {
        boolean found = false;
        for (Book b : books) {
            if (b.title.toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found)
            System.out.println("No match found.");
    }
}