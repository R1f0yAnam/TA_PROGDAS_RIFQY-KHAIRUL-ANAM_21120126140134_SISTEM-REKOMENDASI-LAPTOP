package org.example;

public class LaptopConvertible extends Laptop {

    public LaptopConvertible(String nama, String merk, int harga, int ram, int ssd,
                             String gpu, double bobot, boolean layarOled) {
        super(nama, merk, harga, ram, ssd, gpu, bobot, layarOled);
    }

    @Override
    public String getTipe() {
        return "2-in-1";
    }

    @Override
    public int hitungSkor(String kodeKebutuhan, boolean prioritasRingan, boolean butuhOled) {
        int skor = 60;
        if ("bisnis".equals(kodeKebutuhan)) {
            skor += 30;
        } else if ("editing".equals(kodeKebutuhan)) {
            skor += 26;
        } else if ("kuliah".equals(kodeKebutuhan)) {
            skor += 25;
        } else if ("coding".equals(kodeKebutuhan)) {
            skor += 20;
        } else {
            skor += 10;
        }

        if (prioritasRingan && bobot <= 1.5) {
            skor += 8;
        }
        if (butuhOled && layarOled) {
            skor += 10;
        }
        return Math.min(skor, 100);
    }
}