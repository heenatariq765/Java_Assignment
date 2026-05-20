
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        int choice;

        do {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Update Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Search Book by ID");
            System.out.println("6. Search Book by Title");
            System.out.println("7. Issue Book");
            System.out.println("8. Return Book");
            System.out.println("9. Sort Books Alphabetically");
            System.out.println("10. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    library.addBook(new Book(id, title, author));
                    break;

                case 2:
                    library.viewBooks();
                    break;

                case 3:
                    System.out.print("Enter Book ID to Update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Title: ");
                    String newTitle = sc.nextLine();

                    System.out.print("Enter New Author: ");
                    String newAuthor = sc.nextLine();

                    library.updateBook(updateId, newTitle, newAuthor);
                    break;

                case 4:
                    System.out.print("Enter Book ID to Delete: ");
                    int deleteId = sc.nextInt();

                    library.deleteBook(deleteId);
                    break;

                case 5:
                    System.out.print("Enter Book ID to Search: ");
                    int searchId = sc.nextInt();

                    library.searchBookById(searchId);
                    break;

                case 6:
                    sc.nextLine();
                    System.out.print("Enter Book Title to Search: ");
                    String searchTitle = sc.nextLine();

                    library.searchBookByTitle(searchTitle);
                    break;

                case 7:
                    System.out.print("Enter Book ID to Issue: ");
                    int issueId = sc.nextInt();

                    library.issueBook(issueId);
                    break;

                case 8:
                    System.out.print("Enter Book ID to Return: ");
                    int returnId = sc.nextInt();

                    library.returnBook(returnId);
                    break;

                case 9:
                    library.sortBooks();
                    break;

                case 10:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 10);

        sc.close();
    }
}