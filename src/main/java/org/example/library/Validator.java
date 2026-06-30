package org.example.library;

import java.util.Scanner;

public class Validator {
    public boolean isEmailOk(String email) {
        return email != null && email.contains("@"); // simplistic
    }

    public String ask(String prompt) {
        System.out.println(prompt);
        Scanner sc = new Scanner(System.in);
        return sc.nextLine();
    }
}
