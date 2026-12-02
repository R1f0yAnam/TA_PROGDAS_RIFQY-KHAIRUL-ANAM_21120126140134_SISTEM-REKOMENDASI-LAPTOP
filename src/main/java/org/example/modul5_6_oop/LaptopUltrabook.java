package org.example;

public class LaptopUltrabook extends Laptop {

    public LaptopUltrabook(String nama, String merk, int harga, int ram, int ssd,
                           String gpu, double bobot, boolean layarOled) {
        super(nama, merk, harga, ram, ssd, gpu, bobot, layarOled);
    }

    @Override
    public String getTipe() {
        return "Ultrabook";
    }

    @Override
    public int hitungSkor(String kodeKebutuhan, boolean prioritasRingan, boolean butuhOled) {
        int skor = 60;
        if ("kuliah".equals(kodeKebutuhan)) {
            skor += 30;
        } else if ("coding".equals(kodeKebutuhan)) {
            skor += 25;
        } else {
            skor += 10;
        }

        if (prioritasRingan && bobot <= 1.4) {
            skor += 10;
        }
        if (butuhOled && layarOled) {
            skor += 8;
        }
        return Math.min(skor, 100);
    }
}