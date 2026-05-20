import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Library {

    ArrayList<Book> books = new ArrayList<>();

    // Add Book
    void addBook(Book book) {
        books.add(book);
        System.out.println("Book Added Successfully!");
    }

    // View Books
    void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No Books Available.");
        } else {
            for (Book b : books) {
                b.displayBook();
            }
        }
    }

    // Update Book
    void updateBook(int id, String newTitle, String newAuthor) {
        for (Book b : books) {
            if (b.bookId == id) {
                b.title = newTitle;
                b.author = newAuthor;
                System.out.println("Book Updated Successfully!");
                return;
            }
        }
        System.out.println("Book Not Found.");
    }

    // Delete Book
    void deleteBook(int id) {
        for (Book b : books) {
            if (b.bookId == id) {
                books.remove(b);
                System.out.println("Book Deleted Successfully!");
                return;
            }
        }
        System.out.println("Book Not Found.");
    }

    // Search Book by ID
    void searchBookById(int id) {
        for (Book b : books) {
            if (b.bookId == id) {
                b.displayBook();
                return;
            }
        }
        System.out.println("Book Not Found.");
    }

    // Search Book by Title
    void searchBookByTitle(String title) {
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(title)) {
                b.displayBook();
                return;
            }
        }
        System.out.println("Book Not Found.");
    }

    // Issue Book
    void issueBook(int id) {
        for (Book b : books) {
            if (b.bookId == id) {
                if (!b.issued) {
                    b.issued = true;
                    System.out.println("Book Issued Successfully!");
                } else {
                    System.out.println("Book Already Issued.");
                }
                return;
            }
        }
        System.out.println("Book Not Found.");
    }

    // Return Book
    void returnBook(int id) {
        for (Book b : books) {
            if (b.bookId == id) {
                if (b.issued) {
                    b.issued = false;
                    System.out.println("Book Returned Successfully!");
                } else {
                    System.out.println("Book Was Not Issued.");
                }
                return;
            }
        }
        System.out.println("Book Not Found.");
    }

    // Sort Books Alphabetically
    void sortBooks() {
        Collections.sort(books, Comparator.comparing(b -> b.title));
        System.out.println("Books Sorted Alphabetically!");
    }
}