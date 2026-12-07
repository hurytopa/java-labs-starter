package edu.course.lab04;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import org.junit.jupiter.api.Test;

class BookTest {

    @Test
    void equalBooksCanBeUsedToFindValueInHashMap() {
        Book firstBook = new Book("978-0134685991", "Effective Java");
        Book secondBook = new Book("978-0134685991", "Another title");

        Map<Book, String> books = new HashMap<>();
        books.put(firstBook, "book value");

        assertEquals("book value", books.get(secondBook));
    }

    @Test
    void booksWithDifferentIsbnAreNotEqual() {
        Book firstBook = new Book("978-0134685991", "Effective Java");
        Book secondBook = new Book("978-0134685992", "Effective Java");

        assertNotEquals(firstBook, secondBook);
    }

    @Test
    void equalBooksHaveEqualHashCodes() {
        Book firstBook = new Book("978-0134685991", "Effective Java");
        Book secondBook = new Book("978-0134685991", "Different title");

        assertEquals(firstBook, secondBook);
        assertEquals(firstBook.hashCode(), secondBook.hashCode());
    }

    @Test
    void bookIsNotEqualToNullOrObjectOfAnotherType() {
        Book book = new Book("978-0134685991", "Effective Java");

        assertFalse(book.equals(null));
        assertFalse(book.equals("not a book"));
    }
}