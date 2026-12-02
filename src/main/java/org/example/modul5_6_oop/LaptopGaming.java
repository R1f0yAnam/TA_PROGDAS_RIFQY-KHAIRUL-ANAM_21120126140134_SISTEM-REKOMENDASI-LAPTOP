package org.example;

public class LaptopGaming extends Laptop {

    public LaptopGaming(String nama, String merk, int harga, int ram, int ssd,
                        String gpu, double bobot, boolean layarOled) {
        super(nama, merk, harga, ram, ssd, gpu, bobot, layarOled);
    }

    @Override
    public String getTipe() {
        return "Gaming";
    }

    @Override
    public int hitungSkor(String kodeKebutuhan, boolean prioritasRingan, boolean butuhOled) {
        int skor = 60;
        if ("gaming".equals(kodeKebutuhan)) {
            skor += 32;
        } else if ("editing".equals(kodeKebutuhan) || "coding".equals(kodeKebutuhan)) {
            skor += 24;
        } else {
            skor += 8;
        }

        if (ram >= 16) {
            skor += 8;
        }
        if (prioritasRingan && bobot > 2.0) {
            skor -= 8;
        }
        return Math.max(0, Math.min(skor, 100));
    }
}