package in.rahul;

public class Transaction {
	private int bookId;
    private int userId;
    private String issueDate;
    private String returnDate;

    public Transaction(int bookId, int userId, String issueDate, String returnDate) {
        this.bookId = bookId;
        this.userId = userId;
        this.issueDate = issueDate;
        this.returnDate = returnDate;
    }

    public int getBookId() { return bookId; }
    public int getUserId() { return userId; }
    public String getIssueDate() { return issueDate; }
    public String getReturnDate() { return returnDate; }
    public void setReturnDate(String returnDate) { this.returnDate = returnDate; }

    @Override
    public String toString() {
        return bookId + "," + userId + "," + issueDate + "," + returnDate;
    }
}



