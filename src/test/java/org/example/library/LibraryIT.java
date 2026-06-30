package org.example.library;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LibraryIT {

    @Test
    void happyBorrow() {
        LibraryService s = new LibraryService();
        s.doStuff("ADD_BOOK", "B1", "DDD", "Evans", null, null);
        s.doStuff("ADD_USER", "U1", "Ana", "ana@example.com", null, null);
        String r = s.doStuff("BORROW", "B1", "U1", "2024-01-01", null, null);
        assertEquals("OK", r);
    }
}
