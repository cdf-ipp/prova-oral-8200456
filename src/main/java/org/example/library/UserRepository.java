package org.example.library;

import java.util.*;

public class UserRepository {
    public static List<User> users = new ArrayList<>();

    public User findById(String id) {
        for (User u : users) {
            if (u.id.equals(id)) return u;
        }
        return null;
    }

    public void add(User u) { users.add(u); }
}
