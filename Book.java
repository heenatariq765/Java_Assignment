class Book {
    int bookId;
    String title;
    String author;
    boolean issued;

    // constructor of Book class
    Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.issued = false;
    }

    // Display Book Details
    void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Issued: " + issued);
        System.out.println("---------------------------");
    }
}