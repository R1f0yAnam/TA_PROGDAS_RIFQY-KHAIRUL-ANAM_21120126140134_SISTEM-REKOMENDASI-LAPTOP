package org.example;

// MODUL 7: Struktur Data QUEUE (FIFO Circular Array Dinamis) untuk Perbandingan Tanpa Batas
public class BandingkanQueue {
    private Laptop[] data;
    private int front;
    private int rear;
    private int count;
    private int capacity;

    public BandingkanQueue(int initialSize) {
        this.capacity = Math.max(4, initialSize);
        this.data = new Laptop[this.capacity];
        this.front = 0;
        this.rear = -1;
        this.count = 0;
    }

    public boolean isFull() {
        return count >= capacity;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean contains(String namaLaptop) {
        for (int i = 0; i < count; i++) {
            int index = (front + i) % capacity;
            if (data[index] != null && data[index].getNama().equals(namaLaptop)) {
                return true;
            }
        }
        return false;
    }

    // Perbesar kapasitas array secara otomatis jika antrean penuh
    private void perbesarKapasitas() {
        int kapasitasBaru = capacity * 2;
        Laptop[] arrayBaru = new Laptop[kapasitasBaru];
        for (int i = 0; i < count; i++) {
            arrayBaru[i] = data[(front + i) % capacity];
        }
        this.data = arrayBaru;
        this.front = 0;
        this.rear = count - 1;
        this.capacity = kapasitasBaru;
    }

    public boolean enqueue(Laptop value) {
        if (value == null || contains(value.getNama())) {
            return false;
        }
        if (isFull()) {
            perbesarKapasitas();
        }
        rear = (rear + 1) % capacity;
        data[rear] = value;
        count++;
        return true;
    }

    public Laptop dequeue() {
        if (isEmpty()) {
            return null;
        }
        Laptop value = data[front];
        data[front] = null;
        count--;
        front = (front + 1) % capacity;
        if (count == 0) {
            front = 0;
            rear = -1;
        }
        return value;
    }

    public int getCount() {
        return count;
    }

    public Laptop[] getAllFrontToRear() {
        Laptop[] hasil = new Laptop[count];
        for (int i = 0; i < count; i++) {
            int index = (front + i) % capacity;
            hasil[i] = data[index];
        }
        return hasil;
    }

    public void clear() {
        for (int i = 0; i < capacity; i++) {
            data[i] = null;
        }
        front = 0;
        rear = -1;
        count = 0;
    }
}