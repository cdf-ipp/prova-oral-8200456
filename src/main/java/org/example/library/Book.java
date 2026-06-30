package org.example.library;

public class Book {
    public String id;
    public String title;
    public String author;
    public int year;
    public boolean available = true;

    public Book(String id, String title, String author, int year) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
    }
}
