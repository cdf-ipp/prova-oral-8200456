package org.example.library;

import java.util.*;

// In-memory implementation
public class BookRepository {

    public static List<Book> books = new ArrayList<>();

    public Book findById(String id) {
        for (Book b : books) {
            if (b.id.equals(id)) return b;
        }
        return null;
    }

    public List<Book> listAvailable() {
        List<Book> res = new ArrayList<>();
        for (Book b : books) if (b.available) res.add(b);
        return res;
    }

    public List<Book> listBorrowed() {
        List<Book> res = new ArrayList<>();
        for (Book b : books) if (!b.available) res.add(b);
        return res;
    }

    public void add(Book b) { books.add(b); }
}
