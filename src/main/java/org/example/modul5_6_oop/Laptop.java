package org.example;

import java.util.Locale;

public abstract class Laptop {
    private String nama;
    private String merk;
    private int harga;
    protected int ram;
    protected int ssd;
    protected String gpu;
    protected double bobot;
    protected boolean layarOled;

    private String prosesor = "-";
    private String merkProsesor = "Intel";
    private String arsitekturCpu = "x86";
    private String ramTipe = "DDR4";
    private int ramMax = 16;
    private String ramSlot = "1x SO-DIMM";
    private String ssdTipe = "NVMe PCIe Gen 4";
    private int ssdMax = 1000;
    private String ssdSlot = "1x M.2 NVMe";

    public Laptop(String nama, String merk, int harga, int ram, int ssd,
                  String gpu, double bobot, boolean layarOled) {
        this.nama = nama;
        this.merk = merk;
        this.harga = harga;
        this.ram = ram;
        this.ssd = ssd;
        this.gpu = gpu;
        this.bobot = bobot;
        this.layarOled = layarOled;
        this.ramMax = ram;
        this.ssdMax = ssd;
    }

    public void setSpesifikasiDetail(String prosesor, String merkProsesor, String arsitekturCpu,
                                     String ramTipe, int ramMax, String ramSlot,
                                     String ssdTipe, int ssdMax, String ssdSlot) {
        this.prosesor = prosesor;
        this.merkProsesor = merkProsesor;
        this.arsitekturCpu = arsitekturCpu;
        this.ramTipe = ramTipe;
        this.ramMax = ramMax;
        this.ramSlot = ramSlot;
        this.ssdTipe = ssdTipe;
        this.ssdMax = ssdMax;
        this.ssdSlot = ssdSlot;
    }

    public String getNama() { return nama; }
    public String getMerk() { return merk; }
    public int getHarga() { return harga; }
    public int getRam() { return ram; }
    public int getSsd() { return ssd; }
    public String getGpu() { return gpu; }
    public double getBobot() { return bobot; }
    public boolean isLayarOled() { return layarOled; }

    public String getProsesor() { return prosesor; }
    public String getMerkProsesor() { return merkProsesor; }
    public String getArsitekturCpu() { return arsitekturCpu; }
    public boolean isArm() { return "ARM".equalsIgnoreCase(arsitekturCpu); }

    public String getRamTipe() { return ramTipe; }
    public int getRamMax() { return ramMax; }
    public String getRamSlot() { return ramSlot; }
    public String getSsdTipe() { return ssdTipe; }
    public int getSsdMax() { return ssdMax; }
    public String getSsdSlot() { return ssdSlot; }

    public boolean isRamUpgradeable() {
        return ramMax > ram;
    }

    public void setHarga(int hargaBaru) {
        if (hargaBaru > 0) {
            this.harga = hargaBaru;
        }
    }

    // === SKOR 6 DIMENSI UNTUK RADAR CHART (0 - 100) ===
    public int getSkorProsesor() {
        String p = prosesor.toLowerCase(Locale.ROOT);
        if (p.contains("290hx") || p.contains("285hx") || p.contains("275hx") || p.contains("gb10")
                || p.contains("ai max+ 395") || p.contains("386h") || p.contains("m4 max")) return 100;
        if (p.contains("rtx spark n1x") || p.contains("x2 elite extreme") || p.contains("ultra 9")
                || p.contains("i9-14") || p.contains("i9-13") || p.contains("ryzen ai 9")
                || p.contains("ryzen 9") || p.contains("m5")) return 94;
        if (p.contains("x2 elite") || p.contains("ultra 7") || p.contains("ryzen ai 7")
                || p.contains("ryzen 7") || p.contains("i7-14") || p.contains("i7-13")
                || p.contains("core 7") || p.contains("kirin x90")) return 85;
        if (p.contains("x elite") || p.contains("m4") || p.contains("ultra 5") || p.contains("ryzen ai 5")
                || p.contains("ryzen 5 7") || p.contains("i7-12") || p.contains("i5-13")
                || p.contains("i5-12") || p.contains("core 5")) return 76;
        if (p.contains("x plus") || p.contains("snapdragon x") || p.contains("ryzen 5") || p.contains("i5")) return 66;
        if (p.contains("i3-13") || p.contains("i3-12") || p.contains("core 3") || p.contains("ryzen 3")) return 54;
        if (p.contains("n300") || p.contains("n100")) return 44;
        return 34;
    }

    public int getSkorMemori() {
        int skor;
        if (ram >= 128) skor = 100;
        else if (ram >= 64) skor = 90;
        else if (ram >= 48) skor = 84;
        else if (ram >= 36) skor = 81;
        else if (ram >= 32) skor = 78;
        else if (ram >= 24) skor = 72;
        else if (ram >= 16) skor = 64;
        else if (ram >= 12) skor = 55;
        else skor = 46;

        if (ramMax >= 128 && ram < 128) skor += 8;
        else if (ramMax > ram) skor += 5;

        String tipeLower = ramTipe.toLowerCase(Locale.ROOT);
        if (tipeLower.contains("ddr5") || tipeLower.contains("unified")) {
            skor += 5;
        }
        return Math.min(skor, 100);
    }

    public int getSkorPenyimpanan() {
        int skor;
        if (ssd >= 4000) skor = 100;
        else if (ssd >= 2000) skor = 92;
        else if (ssd >= 1000) skor = 78;
        else if (ssd >= 512) skor = 64;
        else if (ssd >= 256) skor = 50;
        else skor = 38;

        String slotLower = ssdSlot.toLowerCase(Locale.ROOT);
        if (slotLower.contains("4x") || slotLower.contains("3x")) skor += 8;
        else if (slotLower.contains("2x")) skor += 6;
        else if (!slotLower.contains("tidak")) skor += 3;
        return Math.min(skor, 100);
    }

    public int getSkorGrafis() {
        String g = gpu.toLowerCase(Locale.ROOT);
        if (g.contains("1 pflop") || g.contains("5090") || g.contains("pro 5000")) return 100;
        if (g.contains("5080") || g.contains("40-core") || g.contains("5000 ada")) return 95;
        if (g.contains("5070 ti") || g.contains("6144 cuda") || g.contains("rtx spark") || g.contains("32-core")) return 92;
        if (g.contains("5070") || g.contains("4000 ada")) return 89;
        if (g.contains("5060") || g.contains("4070")) return 84;
        if (g.contains("8060s") || g.contains("5050") || g.contains("4060") || g.contains("7700s")) return 78;
        if (g.contains("4050") || g.contains("m5")) return 72;
        if (g.contains("adreno x2") || g.contains("3050") || g.contains("m4") || g.contains("6500m")) return 65;
        if (g.contains("2050")) return 58;
        if (g.contains("890m") || g.contains("880m") || g.contains("140v") || g.contains("140t") || g.contains("arc") || g.contains("780m")) return 55;
        if (g.contains("660m") || g.contains("adreno") || g.contains("maleoon")) return 49;
        if (g.contains("iris") || g.contains("radeon")) return 42;
        return 30;
    }

    public int getSkorPortabilitas() {
        if (bobot <= 1.15) return 98;
        if (bobot <= 1.35) return 92;
        if (bobot <= 1.55) return 82;
        if (bobot <= 1.85) return 68;
        if (bobot <= 2.40) return 46;
        if (bobot <= 3.10) return 32;
        return 24;
    }

    public int getSkorFitur() {
        int skor = 56;
        if (layarOled) skor += 18;
        if (isArm()) skor += 8;
        if ("AI Workstation".equals(getTipe()) || "2-in-1".equals(getTipe())
                || "Bisnis".equals(getTipe()) || "Creator".equals(getTipe())) {
            skor += 12;
        }
        if (ramMax >= 128) skor += 8;
        else if (ramSlot.toLowerCase(Locale.ROOT).contains("upgrade") || ssdSlot.toLowerCase(Locale.ROOT).contains("2x")) skor += 6;
        if (ssdTipe.toLowerCase(Locale.ROOT).contains("gen 5")) skor += 4;
        return Math.min(skor, 100);
    }

    public int getSkorTotalStatistik() {
        return (getSkorProsesor() + getSkorMemori() + getSkorPenyimpanan()
                + getSkorGrafis() + getSkorPortabilitas() + getSkorFitur()) / 6;
    }

    public abstract String getTipe();
    public abstract int hitungSkor(String kodeKebutuhan, boolean prioritasRingan, boolean butuhOled);
}