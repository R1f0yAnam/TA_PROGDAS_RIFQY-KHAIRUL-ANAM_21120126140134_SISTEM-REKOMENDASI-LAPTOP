package org.example;

public class LaptopBisnis extends Laptop {

    public LaptopBisnis(String nama, String merk, int harga, int ram, int ssd,
                        String gpu, double bobot, boolean layarOled) {
        super(nama, merk, harga, ram, ssd, gpu, bobot, layarOled);
    }

    @Override
    public String getTipe() {
        return "Bisnis";
    }

    @Override
    public int hitungSkor(String kodeKebutuhan, boolean prioritasRingan, boolean butuhOled) {
        int skor = 60;
        if ("bisnis".equals(kodeKebutuhan)) {
            skor += 32;
        } else if ("coding".equals(kodeKebutuhan)) {
            skor += 26;
        } else if ("kuliah".equals(kodeKebutuhan)) {
            skor += 24;
        } else {
            skor += 10;
        }

        if (prioritasRingan && bobot <= 1.4) {
            skor += 8;
        }
        if (ram >= 16) {
            skor += 6;
        }
        if (butuhOled && layarOled) {
            skor += 6;
        }
        return Math.min(skor, 100);
    }
}