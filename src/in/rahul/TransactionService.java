package in.rahul;

import java.util.*;
import java.io.*;

public class TransactionService {
    private List<Transaction> transactions;
    private static final String TRANSACTION_FILE = "transactions.csv";

    public TransactionService() {
        transactions = new ArrayList<>();
        loadTransactions();
    }

    public void issueBook(int bookId, int userId, BookService bookService) {
        Book book = bookService.findBookById(bookId);
        if (book != null && book.isAvailable()) {
            book.setAvailable(false);
            String issueDate = new Date().toString();
            transactions.add(new Transaction(bookId, userId, issueDate, "Not Returned"));
            System.out.println("Book issued successfully!");
        } else {
            System.out.println("Book not available!");
        }
    }

    public void returnBook(int bookId, BookService bookService) {
        Book book = bookService.findBookById(bookId);
        if (book != null) {
            book.setAvailable(true);
            for (Transaction t : transactions) {
                if (t.getBookId() == bookId && t.getReturnDate().equals("Not Returned")) {
                    t.setReturnDate(new Date().toString());
                    System.out.println("Book returned successfully!");
                    return;
                }
            }
        }
        System.out.println("Invalid Book ID!");
    }

    public void viewIssuedBooks() {
        System.out.println("\n--- Issued Books ---");
        for (Transaction t : transactions) {
            System.out.println("Book ID: " + t.getBookId() + " | User ID: " + t.getUserId() +
                               " | Issued On: " + t.getIssueDate() + " | Returned: " + t.getReturnDate());
        }
    }

    public void saveTransactions() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(TRANSACTION_FILE))) {
            for (Transaction t : transactions) pw.println(t);
        } catch (IOException e) {
            System.out.println("Error saving transactions: " + e.getMessage());
        }
    }

    private void loadTransactions() {
        File file = new File(TRANSACTION_FILE);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    int bookId = Integer.parseInt(parts[0]);
                    int userId = Integer.parseInt(parts[1]);
                    String issueDate = parts[2];
                    String returnDate = parts[3];
                    transactions.add(new Transaction(bookId, userId, issueDate, returnDate));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading transactions: " + e.getMessage());
        }
    }
}
