package edu.course.lab06;

public class Box<T> {
    private T value;

    public Box(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }

    public void set(T value) { //why void here but not in get
        this.value = value;
    }
}