package org.example;

public class LaptopKreatif extends Laptop {

    public LaptopKreatif(String nama, String merk, int harga, int ram, int ssd,
                         String gpu, double bobot, boolean layarOled) {
        super(nama, merk, harga, ram, ssd, gpu, bobot, layarOled);
    }

    @Override
    public String getTipe() {
        return "Creator";
    }

    @Override
    public int hitungSkor(String kodeKebutuhan, boolean prioritasRingan, boolean butuhOled) {
        int skor = 62;
        if ("editing".equals(kodeKebutuhan)) {
            skor += 28;
        } else if ("coding".equals(kodeKebutuhan)) {
            skor += 24;
        } else {
            skor += 15;
        }

        if (butuhOled && layarOled) {
            skor += 10;
        }
        if (prioritasRingan && bobot <= 1.6) {
            skor += 5;
        }
        return Math.min(skor, 100);
    }
}