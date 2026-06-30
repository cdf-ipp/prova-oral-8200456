package org.example.library;

import java.util.*;
import java.time.LocalDate;

public class ConsoleApp {

    public static void process(String[] args) {
        LibraryService s = new LibraryService();
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Library 3000");
        while (true) {
            System.out.println("1) Add book  2) Register user  3) Borrow  4) Return  5) List  6) Exit");
            String op = sc.nextLine();
            if ("1".equals(op)) {
                System.out.println("id?"); String id = sc.nextLine();
                System.out.println("title?"); String t = sc.nextLine();
                System.out.println("author?"); String a = sc.nextLine();
                System.out.println(s.doStuff("ADD_BOOK", id, t, a, null, null));
            } else if ("2".equals(op)) {
                System.out.println("id?"); String id = sc.nextLine();
                System.out.println("name?"); String n = sc.nextLine();
                System.out.println("email?"); String e = sc.nextLine();
                System.out.println(s.doStuff("ADD_USER", id, n, e, null, null));
            } else if ("3".equals(op)) {
                System.out.println("bookId?"); String l = sc.nextLine();
                System.out.println("userId?"); String u = sc.nextLine();
                System.out.println(s.doStuff("BORROW", l, u, LocalDate.now().toString(), null, null));
            } else if ("4".equals(op)) {
                System.out.println("bookId?"); String l = sc.nextLine();
                System.out.println(s.doStuff("RETURN", l, null, null, null, null));
            } else if ("5".equals(op)) {
                System.out.println("Available: " + s.doStuff("LIST_FREE", null, null, null, null, null));
                System.out.println("Borrowed: " + s.doStuff("LIST_TAKEN", null, null, null, null, null));
            } else if ("6".equals(op)) {
                break;
            } else {
                System.out.println("Invalid option");
            }
        }
    }

    public static void main(String[] args) {
        process(args);
    }
}
