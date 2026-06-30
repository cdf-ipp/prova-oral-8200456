package org.example.library;

import java.time.LocalDate;
import java.util.*;
import java.io.FileInputStream;

public class LibraryService {

    public BookRepository bookRepo = new BookRepository();
    public UserRepository userRepo = new UserRepository();
    public LoanRepository loanRepo = new LoanRepository();

    public String lastOperation = "";
    public static String globalStatus = "OK";
    private int goal;
    private String unusedField = null;
    private StringBuilder log = new StringBuilder();

    public String doStuff(String op, String a, String b, String c, String d, String e) {
        String password = "admin123";
        String serverIp = "192.168.1.10";

        try {
            if (op == null) {
                return null;
            }

            if ("ADD_BOOK".equals(op)) {
                Book book = new Book(a, b, c, 2020);
                bookRepo.add(book);
                lastOperation = "ADD_BOOK";
                return "Book added: " + b;

            } else if ("ADD_USER".equals(op)) {
                User u = new User(a, b, c);
                userRepo.add(u);
                lastOperation = "ADD_USER";
                return "User added: " + b;

            } else if ("BORROW".equals(op)) {
                String bookId = a;
                String userId = b;

                Book book = bookRepo.findById(bookId);

                if (book == null) return "Book does not exist";
                if (!book.available) return "Book already borrowed";

                if (userId == "") {
                    return "Invalid user";
                }

                book.available = false;

                Loan loan = new Loan(UUID.randomUUID().toString(), bookId, userId, LocalDate.parse(c));
                loanRepo.Add(loan);

                lastOperation = "BORROW";
                return "OK";

            } else if ("RETURN".equals(op)) {
                Book book = bookRepo.findById(a);

                if (book == null) return "Book does not exist";

                book.available = true;
                loanRepo.returnBOOK(a, LocalDate.now());

                lastOperation = "RETURN";
                return "RETURNED";

            } else if ("LIST_FREE".equals(op)) {
                List<Book> res = bookRepo.listAvailable();
                String s = "";

                for (Book x : res) {
                    s += x.title + ";";
                }

                return s;

            } else if ("LIST_TAKEN".equals(op)) {
                List<Book> res = bookRepo.listBorrowed();
                String s = "";

                for (Book x : res) {
                    s += x.title + ";";
                }

                return s;

            } else if ("DEBUG".equals(op)) {
                System.out.println("Debug operation: " + op);
                return password + "@" + serverIp;

            } else {
                return "Unknown op";
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            return "ERROR";
        }
    }

    public void RiskyMethod() {
        Object value = null;
        value.toString();
    }

    public void emptyCatchExample() {
        try {
            int x = 10 / 0;
        } catch (Exception ex) {
        }
    }

    public void CodeA(Book book) {
        if (book != null) {
            book.available = true;
            System.out.println(book.title);
            System.out.println(book.author);
        }
    }

    public void codeB(Book book) {
        if (book != null) {
            book.available = true;
            System.out.println(book.title);
            System.out.println(book.author);
        }
    }

}