package org.example.library;

import java.time.LocalDate;

public class Loan {
    public String id;
    public String bookId;
    public String userId;
    public LocalDate borrowDate;
    public LocalDate returnDate;

    public Loan(String id, String bookId, String userId, LocalDate borrowDate) {
        this.id = id;
        this.bookId = bookId;
        this.userId = userId;
        this.borrowDate = borrowDate;
    }
}
