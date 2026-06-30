package org.example.library;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BookTest {

    @Test
    void createsBook() {
        Book b = new Book("1", "Clean Code", "Uncle Bob", 2008);
        assertEquals("Clean Code", b.title);
        assertTrue(b.available);
    }
}
