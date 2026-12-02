package org.example;

// MODUL 5: Inheritance (Subclass AI Workstation & AI Supercomputer)
public class LaptopAIWorkstation extends Laptop {

    public LaptopAIWorkstation(String nama, String merk, int harga, int ram, int ssd,
                               String gpu, double bobot, boolean layarOled) {
        super(nama, merk, harga, ram, ssd, gpu, bobot, layarOled);
    }

    @Override
    public String getTipe() {
        return "AI Workstation";
    }

    // MODUL 6: Polymorphism
    @Override
    public int hitungSkor(String kodeKebutuhan, boolean prioritasRingan, boolean butuhOled) {
        int skor = 64;
        if ("ai".equals(kodeKebutuhan)) {
            skor += 34;
        } else if ("coding".equals(kodeKebutuhan) || "editing".equals(kodeKebutuhan)) {
            skor += 28;
        } else if ("gaming".equals(kodeKebutuhan) || "bisnis".equals(kodeKebutuhan)) {
            skor += 18;
        } else {
            skor += 10;
        }

        if (ram >= 64) {
            skor += 8;
        }
        if (butuhOled && layarOled) {
            skor += 6;
        }
        if (prioritasRingan && bobot <= 1.5) {
            skor += 6;
        }
        return Math.min(skor, 100);
    }
}