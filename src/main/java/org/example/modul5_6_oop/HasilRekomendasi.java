package org.example;

public class HasilRekomendasi {
    private final Laptop laptop;
    private final int skor;

    public HasilRekomendasi(Laptop laptop, int skor) {
        this.laptop = laptop;
        this.skor = skor;
    }

    public Laptop getLaptop() {
        return laptop;
    }

    public int getSkor() {
        return skor;
    }
}