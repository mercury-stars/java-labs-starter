package edu.course.lab06;

import java.util.ArrayList;
import java.util.List;

public final class Stack<T> {
    private final List<T> storage = new ArrayList<>();

    public void push(T value) {
        throw new UnsupportedOperationException("...");
    }

    public T pop() {
        throw new UnsupportedOperationException("...");
    }
    
    public T peek() {
        throw new UnsupportedOperationException("...");
    }

    public int size() {
        return storage.size();
    }

    public boolean isEmpty() {
        return storage.isEmpty();
    }
}
