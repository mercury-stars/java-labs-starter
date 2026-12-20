package edu.course.lab06;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public final class Stack<T> {
    private final List<T> storage = new ArrayList<>();

    public void push(T value) {
        if (value == null) {
            throw new IllegalArgumentException("null нельзя");
        }
        storage.add(value);
    }

    public T pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("стэк пустой");
        }
        return storage.remove(storage.size() -1);
    }
    
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("стэк пустой");
        }
        return storage.get(storage.size() -1);
    }

    public int size() {
        return storage.size();
    }

    public boolean isEmpty() {
        return storage.isEmpty();
    }
}
