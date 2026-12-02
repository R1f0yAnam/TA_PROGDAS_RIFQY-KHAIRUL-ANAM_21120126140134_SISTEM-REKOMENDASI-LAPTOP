package org.example;

public class LaptopHarian extends Laptop {

    public LaptopHarian(String nama, String merk, int harga, int ram, int ssd,
                        String gpu, double bobot, boolean layarOled) {
        super(nama, merk, harga, ram, ssd, gpu, bobot, layarOled);
    }

    @Override
    public String getTipe() {
        return "Entry-Level";
    }

    @Override
    public int hitungSkor(String kodeKebutuhan, boolean prioritasRingan, boolean butuhOled) {
        int skor = 60;
        if ("kuliah".equals(kodeKebutuhan)) {
            skor += 32;
        } else if ("bisnis".equals(kodeKebutuhan)) {
            skor += 18;
        } else if ("coding".equals(kodeKebutuhan)) {
            skor += 15;
        } else {
            skor += 5;
        }

        if (prioritasRingan && bobot <= 1.5) {
            skor += 8;
        }
        if (butuhOled && layarOled) {
            skor += 8;
        }
        return Math.min(skor, 100);
    }
}