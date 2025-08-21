package in.rahul;

import java.util.*;

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookService bookService = new BookService();
        TransactionService transactionService = new TransactionService();

        while (true) {
            System.out.println("\nLibrary Management System");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Delete Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. View Issued Books");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    bookService.addBook(new Book(id, title, author, true));
                    break;
                case 2:
                    bookService.viewBooks();
                    break;
                case 3:
                    System.out.print("Enter Book ID to delete: ");
                    int deleteId = sc.nextInt();
                    bookService.deleteBook(deleteId);
                    break;
                case 4:
                    System.out.print("Enter Book ID: ");
                    int bookId = sc.nextInt();
                    System.out.print("Enter User ID: ");
                    int userId = sc.nextInt();
                    transactionService.issueBook(bookId, userId, bookService);
                    break;
                case 5:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = sc.nextInt();
                    transactionService.returnBook(returnId, bookService);
                    break;
                case 6:
                    transactionService.viewIssuedBooks();
                    break;
                case 7:
                    bookService.saveBooks();
                    transactionService.saveTransactions();
                    System.out.println("Data saved. Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
