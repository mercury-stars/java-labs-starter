package edu.course.lab06;

import org.junit.jupiter.api.Test;
import  static org.junit.jupiter.api.Assertions.*;

public class BoxTest {

    @Test
    void stringBoxStoresAndReturnsString() {
        Box<String> box = new Box<>("hello");
        assertEquals("hello", box.get());
        box.set("world");
        assertEquals("world", box.get());
    }

    @Test
    void integerBoxStoresAndReturnsInteger() {
        Box <Integer> box = new Box<>(42);
        assertEquals(42, box.get());
        box.set(7);
        assertEquals(7, box.get());
    }
    
    // некомпилируемая строка
    // Box<String> wrong = new Box<>(123); int нельзя передать в Box<String>
}
