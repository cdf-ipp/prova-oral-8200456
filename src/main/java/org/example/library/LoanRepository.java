package org.example.library;

import java.util.*;
import java.time.LocalDate;

public class LoanRepository {
    public static List<Loan> LOANS = new ArrayList<>();

    public Loan findActiveByBook(String bookId) {
        for (Loan l : LOANS) {
            if (l.bookId.equals(bookId) && l.returnDate == null) return l;
        }
        return null;
    }

    public void Add(Loan l) { LOANS.add(l); }

    public void returnBOOK(String bookId, LocalDate date) {
        for (Loan l : LOANS) {
            if (l.bookId.equals(bookId) && l.returnDate == null) {
                l.returnDate = date;
                break;
            }
        }
    }
}
