class Book {
    int id;
    String title;
    String author;
    boolean isIssued;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    void displayBook() {
        System.out.println("ID: " + id + " | Title: " + title + " | Author: " + author + " | Issued: " + (isIssued ? "Yes" : "No"));
    }
}

class Library {
    Book[] books;
    int count;

    Library(int size) {
        books = new Book[size];
        count = 0;
    }

    void addBook(int id, String title, String author) {
        if (count < books.length) {
            books[count++] = new Book(id, title, author);
            System.out.println("✅ Book added: " + title);
        } else {
            System.out.println("❌ Library is full, cannot add more books.");
        }
    }

    void issueBook(int id) {
        for (int i = 0; i < count; i++) {
            if (books[i].id == id && !books[i].isIssued) {
                books[i].isIssued = true;
                System.out.println("📖 Book issued: " + books[i].title);
                return;
            }
        }
        System.out.println("❌ Book not found or already issued.");
    }

    void returnBook(int id) {
        for (int i = 0; i < count; i++) {
            if (books[i].id == id && books[i].isIssued) {
                books[i].isIssued = false;
                System.out.println("📚 Book returned: " + books[i].title);
                return;
            }
        }
        System.out.println("❌ Book not found or was not issued.");
    }

    void displayBooks() {
        if (count == 0) {
            System.out.println("❌ No books available.");
            return;
        }
        System.out.println("\n📘 Library Books:");
        for (int i = 0; i < count; i++) {
            books[i].displayBook();
        }
        System.out.println("-------------------------");
    }
}

public class LibraryManagement {
    public static void main(String[] args) {
        Library library = new Library(10);

        // Auto demo
        library.addBook(101, "Java Programming", "James Gosling");
        library.addBook(102, "C++ Basics", "Bjarne Stroustrup");
        library.addBook(103, "Python 101", "Guido van Rossum");

        library.displayBooks();

        library.issueBook(102);
        library.displayBooks();

        library.returnBook(102);
        library.displayBooks();
    }
}
