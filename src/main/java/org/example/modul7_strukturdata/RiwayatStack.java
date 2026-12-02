package org.example;

public class RiwayatStack {
    private final String[] data;
    private int top;
    private final int capacity;

    public RiwayatStack(int size) {
        this.capacity = size;
        this.data = new String[size];
        this.top = -1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == capacity - 1;
    }

    public boolean push(String value) {
        if (isFull()) {
            return false;
        }
        data[++top] = value;
        return true;
    }

    public String pop() {
        if (isEmpty()) {
            return null;
        }
        String value = data[top];
        data[top--] = null;
        return value;
    }

    public String peek() {
        if (isEmpty()) {
            return null;
        }
        return data[top];
    }

    public int currentSize() {
        return top + 1;
    }

    public String[] getAllTopToBottom() {
        String[] hasil = new String[currentSize()];
        int idx = 0;
        for (int i = top; i >= 0; i--) {
            hasil[idx++] = data[i];
        }
        return hasil;
    }

    public void clear() {
        for (int i = 0; i <= top; i++) {
            data[i] = null;
        }
        top = -1;
    }
}