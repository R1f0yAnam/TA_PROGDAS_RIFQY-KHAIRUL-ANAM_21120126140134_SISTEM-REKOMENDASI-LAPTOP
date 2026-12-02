package org.example;

import java.util.Locale;

public class BenchmarkSuite {

    public static final String GRUP_PENGGUNAAN = "Kategori Penggunaan";
    public static final String GRUP_CPU        = "CPU & Performa Umum";
    public static final String GRUP_GPU        = "GPU & Grafis (Gaming)";
    public static final String GRUP_STORAGE    = "Storage (SSD & HDD)";
    public static final String GRUP_RAM        = "RAM / Memori";

    public static final String[] DAFTAR_GRUP = {
            GRUP_PENGGUNAAN,
            GRUP_CPU,
            GRUP_GPU,
            GRUP_STORAGE,
            GRUP_RAM
    };

    public static final String[] TOOLS_CPU = {
            "Cinebench R23",
            "Cinebench 2024",
            "Geekbench 6",
            "PassMark PerformanceTest",
            "PCMark 10",
            "CPU-Z",
            "AIDA64 Extreme",
            "Blender Benchmark"
    };

    public static final String[] TOOLS_GPU = {
            "3DMark Time Spy",
            "3DMark Fire Strike",
            "3DMark Port Royal",
            "Unigine Heaven",
            "Unigine Valley",
            "Unigine Superposition",
            "FurMark",
            "MSI Kombustor"
    };

    public static final String[] TOOLS_STORAGE = {
            "CrystalDiskMark",
            "AS SSD Benchmark",
            "ATTO Disk Benchmark"
    };

    public static final String[] TOOLS_RAM = {
            "MemTest86",
            "AIDA64 Cache & Memory",
            "Karhu RAM Test"
    };

    public static String[] getToolsByGrup(String grup) {
        if (GRUP_CPU.equals(grup)) return TOOLS_CPU;
        if (GRUP_GPU.equals(grup)) return TOOLS_GPU;
        if (GRUP_STORAGE.equals(grup)) return TOOLS_STORAGE;
        if (GRUP_RAM.equals(grup)) return TOOLS_RAM;
        return KatalogLaptop.DAFTAR_KATEGORI_LEADERBOARD;
    }

    public static String getSatuanTool(String tool) {
        switch (tool) {
            case "Blender Benchmark":
                return "samples/min";
            case "FurMark":
                return "FPS";
            case "CrystalDiskMark":
            case "ATTO Disk Benchmark":
            case "Karhu RAM Test":
                return "MB/s";
            case "MemTest86":
            case "AIDA64 Cache & Memory":
                return "GB/s";
            default:
                return "pts";
        }
    }

    public static String getDeskripsiTool(String tool) {
        switch (tool) {
            case "Cinebench R23":
                return "Benchmark rendering CPU Multi-Core berbasis mesin Cinema 4D (standar perbandingan performa multi-thread).";
            case "Cinebench 2024":
                return "Benchmark generasi terbaru berbasis Redshift untuk menguji CPU modern x86 dan ARM secara konsisten.";
            case "Geekbench 6":
                return "Pengujian performa CPU lintas platform (Windows, macOS, Linux/ARM) untuk beban kerja harian & komputasi.";
            case "PassMark PerformanceTest":
                return "Skor CPU Mark menyeluruh yang mengukur operasi integer, floating-point, enkripsi, dan kompresi.";
            case "PCMark 10":
                return "Benchmark performa sistem keseluruhan untuk produktivitas kantor, browsing, konferensi video, dan konten digital.";
            case "CPU-Z":
                return "Pengujian cepat performa Multi-Thread prosesor untuk membandingkan efisiensi antar-arsitektur CPU.";
            case "AIDA64 Extreme":
                return "Skor CPU Queen yang menguji prediksi cabang (branch prediction) dan kemampuan kalkulasi integer CPU.";
            case "Blender Benchmark":
                return "Kecepatan rendering 3D (samples/menit) memanfaatkan akselerasi GPU (CUDA/OptiX/Metal) dan CPU.";
            case "3DMark Time Spy":
                return "Standar industri benchmark grafis DirectX 12 (1440p) untuk mengukur kekuatan gaming modern.";
            case "3DMark Fire Strike":
                return "Benchmark grafis DirectX 11 (1080p) untuk menguji frame rate tinggi pada game kompetitif.";
            case "3DMark Port Royal":
                return "Pengujian khusus kemampuan real-time Ray Tracing (RT Core) pada kartu grafis.";
            case "Unigine Heaven":
                return "Stress test & benchmark GPU klasik berbasis DirectX 11 dengan tessellation berat.";
            case "Unigine Valley":
                return "Benchmark GPU berfokus pada rendering lingkungan alam terbuka dengan pencahayaan dinamis.";
            case "Unigine Superposition":
                return "Benchmark GPU modern (1080p Extreme) untuk menguji pencahayaan SSRTGI dan stabilitas termal.";
            case "FurMark":
                return "Stress test GPU OpenGL/Vulkan intensitas maksimum untuk mengukur FPS puncak dan ketahanan termal.";
            case "MSI Kombustor":
                return "Benchmark stres GPU berbasis mesin FurMark untuk pengujian stabilitas shader dan clock boost.";
            case "CrystalDiskMark":
                return "Pengukuran kecepatan baca sekuensial (Sequential Read MB/s) penyimpanan NVMe SSD.";
            case "AS SSD Benchmark":
                return "Skor gabungan kecepatan baca/tulis 4K random dan waktu akses (access time) pada SSD.";
            case "ATTO Disk Benchmark":
                return "Pengukuran throughput transfer data puncak (MB/s) di berbagai ukuran blok file.";
            case "MemTest86":
                return "Uji stabilitas dan throughput memori RAM (GB/s) untuk memastikan keandalan bebas error.";
            case "AIDA64 Cache & Memory":
                return "Pengukuran bandwidth baca memori (GB/s) termasuk keunggulan Unified Memory dan DDR5/LPDDR5X.";
            case "Karhu RAM Test":
                return "Stress test stabilitas & kecepatan cakupan pengujian RAM (MB/s) pada beban multitasking tinggi.";
            default:
                return KatalogLaptop.getDeskripsiKategoriLeaderboard(tool);
        }
    }

    private static double getIndeksCpu(Laptop lp) {
        String p = lp.getProsesor().toLowerCase(Locale.ROOT);
        if (p.contains("290hx")) return 1.00;
        if (p.contains("285hx")) return 0.98;
        if (p.contains("ai max+ 395")) return 0.97;
        if (p.contains("275hx")) return 0.94;
        if (p.contains("m4 max")) return 0.92;
        if (p.contains("14900hx")) return 0.90;
        if (p.contains("gb10")) return 0.89;
        if (p.contains("386h")) return 0.88;
        if (p.contains("13950hx")) return 0.87;
        if (p.contains("rtx spark n1x")) return 0.85;
        if (p.contains("x2 elite extreme")) return 0.84;
        if (p.contains("14700hx")) return 0.83;
        if (p.contains("285h")) return 0.81;
        if (p.contains("hx 375") || p.contains("hx 370")) return 0.79;
        if (p.contains("255hx") || p.contains("14650hx")) return 0.77;
        if (p.contains("x2 elite") || p.contains("13900hk") || p.contains("13900h")) return 0.74;
        if (p.contains("185h") || p.contains("ai 9 365") || p.contains("7940hs")) return 0.72;
        if (p.contains("255h") || p.contains("355")) return 0.70;
        if (p.contains("258v") || p.contains("256v") || p.contains("155h") || p.contains("ai 7 350")) return 0.67;
        if (p.contains("m5")) return 0.66;
        if (p.contains("ai 7 445") || p.contains("8845hs") || p.contains("8840u")) return 0.64;
        if (p.contains("x elite") || p.contains("240h") || p.contains("ryzen 7 260") || p.contains("kirin x90")) return 0.61;
        if (p.contains("225h") || p.contains("13620h") || p.contains("m4")) return 0.59;
        if (p.contains("125h") || p.contains("7435hs") || p.contains("1360p") || p.contains("13500h")) return 0.56;
        if (p.contains("12650h") || p.contains("7730u")) return 0.53;
        if (p.contains("210h") || p.contains("13420h")) return 0.51;
        if (p.contains("226v") || p.contains("225u") || p.contains("135u") || p.contains("125u")) return 0.49;
        if (p.contains("ai 5 340") || p.contains("12500h") || p.contains("12450h")) return 0.47;
        if (p.contains("7535hs") || p.contains("6600h") || p.contains("7430u")) return 0.45;
        if (p.contains("x plus") || p.contains("5500u")) return 0.42;
        if (p.contains("snapdragon x") || p.contains("1335u") || p.contains("1334u")) return 0.38;
        if (p.contains("7520u") || p.contains("1315u") || p.contains("100u") || p.contains("1215u")) return 0.31;
        if (p.contains("10310u") || p.contains("7320u") || p.contains("3500u")) return 0.25;
        if (p.contains("n300") || p.contains("n100")) return 0.20;
        if (p.contains("n4020")) return 0.12;
        return lp.getSkorProsesor() / 100.0;
    }

    private static double getIndeksGpu(Laptop lp) {
        String g = lp.getGpu().toLowerCase(Locale.ROOT);
        if (g.contains("5090")) return 1.00;
        if (g.contains("1 pflop")) return 0.96;
        if (g.contains("pro 5000")) return 0.94;
        if (g.contains("5080")) return 0.89;
        if (g.contains("5000 ada")) return 0.85;
        if (g.contains("5070 ti")) return 0.82;
        if (g.contains("40-core")) return 0.80;
        if (g.contains("6144 cuda") || g.contains("rtx spark")) return 0.78;
        if (g.contains("5070 12gb") || g.contains("4000 ada")) return 0.75;
        if (g.contains("5070 8gb") || g.contains("32-core")) return 0.71;
        if (g.contains("5060") || g.contains("4070")) return 0.63;
        if (g.contains("8060s")) return 0.60;
        if (g.contains("4060") || g.contains("7700s")) return 0.56;
        if (g.contains("5050")) return 0.52;
        if (g.contains("4050")) return 0.45;
        if (g.contains("m5")) return 0.40;
        if (g.contains("3050 6gb")) return 0.39;
        if (g.contains("3050 4gb") || g.contains("6500m")) return 0.34;
        if (g.contains("adreno x2")) return 0.33;
        if (g.contains("m4 10-core")) return 0.31;
        if (g.contains("2050")) return 0.28;
        if (g.contains("890m") || g.contains("880m") || g.contains("140v") || g.contains("140t")) return 0.26;
        if (g.contains("arc") || g.contains("780m")) return 0.23;
        if (g.contains("8-core gpu")) return 0.22;
        if (g.contains("660m") || g.contains("maleoon")) return 0.19;
        if (g.contains("adreno")) return 0.17;
        if (g.contains("iris") || g.contains("radeon graphics")) return 0.14;
        if (g.contains("vega 8")) return 0.11;
        if (g.contains("uhd graphics 600")) return 0.05;
        return 0.08;
    }

    private static int getBandwidthStorageMBs(Laptop lp) {
        String s = lp.getSsdTipe().toLowerCase(Locale.ROOT);
        int cap = lp.getSsd();
        if (s.contains("gen 5")) {
            return (cap >= 4000) ? 14500 : (cap >= 2000 ? 13900 : 12800);
        }
        if (s.contains("apple")) {
            return (cap >= 4000) ? 7200 : (cap >= 512 ? 5400 : 3300);
        }
        if (s.contains("gen 4")) {
            return (cap >= 4000) ? 7400 : (cap >= 2000 ? 7100 : (cap >= 1000 ? 6600 : 5300));
        }
        if (s.contains("ufs")) {
            return 3900;
        }
        if (s.contains("emmc")) {
            return 450;
        }
        return (cap >= 512) ? 3450 : 3100;
    }

    private static int getBandwidthRamGBs(Laptop lp) {
        String r = lp.getRamTipe().toLowerCase(Locale.ROOT);
        String p = lp.getProsesor().toLowerCase(Locale.ROOT);
        if (r.contains("546gb/s")) return 546;
        if (r.contains("410gb/s")) return 410;
        if (r.contains("273gb/s")) return 273;
        if (r.contains("256gb/s")) return 256;
        if (r.contains("228gb/s")) return 228;
        if (r.contains("lpddr5x unified")) return 192;
        if (r.contains("unified") && p.contains("m5")) return 153;
        if (r.contains("unified")) return 120;
        if (r.contains("8533")) return 118;
        if (r.contains("7500") || r.contains("7467")) return 106;
        if (r.contains("lpddr5x")) return 98;
        if (r.contains("6400")) return 96;
        if (r.contains("5600") || r.contains("5500")) return 86;
        if (r.contains("5200")) return 79;
        if (r.contains("4800")) return 72;
        if (r.contains("lpddr5")) return 68;
        if (r.contains("lpddr4x")) return 54;
        if (r.contains("3200")) return 47;
        return 38;
    }

    public static int hitungSkorTool(Laptop lp, String tool) {
        double cpu = getIndeksCpu(lp);
        double gpu = getIndeksGpu(lp);
        int ssdRead = getBandwidthStorageMBs(lp);
        int ramBw = getBandwidthRamGBs(lp);
        boolean isDgx = lp.getProsesor().toLowerCase(Locale.ROOT).contains("gb10");

        switch (tool) {
            case "Cinebench R23":
                return (int) Math.round(1800 + cpu * 40200);
            case "Cinebench 2024":
                return (int) Math.round(110 + cpu * 2290);
            case "Geekbench 6":
                return (int) Math.round(1400 + cpu * 25800 + (lp.isArm() ? 900 : 0));
            case "PassMark PerformanceTest":
                return (int) Math.round(2200 + cpu * 60800);
            case "PCMark 10":
                return (int) Math.round(2400 + cpu * 5200 + gpu * 1900 + (ssdRead / 14500.0) * 900);
            case "CPU-Z":
                return (int) Math.round(800 + cpu * 17800);
            case "AIDA64 Extreme":
                return (int) Math.round(12000 + cpu * 158000);
            case "Blender Benchmark":
                return (int) Math.round(90 + gpu * 10850 + cpu * 1250);

            case "3DMark Time Spy":
                return (int) Math.round(450 + gpu * 29450 - (isDgx ? 4200 : 0));
            case "3DMark Fire Strike":
                return (int) Math.round(1100 + gpu * 61900 - (isDgx ? 9500 : 0));
            case "3DMark Port Royal":
                return (int) Math.round(150 + gpu * 20600 - (isDgx ? 2800 : 0));
            case "Unigine Heaven":
                return (int) Math.round(250 + gpu * 9750 - (isDgx ? 1400 : 0));
            case "Unigine Valley":
                return (int) Math.round(300 + gpu * 10300 - (isDgx ? 1400 : 0));
            case "Unigine Superposition":
                return (int) Math.round(350 + gpu * 16150 - (isDgx ? 2200 : 0));
            case "FurMark":
                return (int) Math.round(8 + gpu * 312 - (isDgx ? 40 : 0));
            case "MSI Kombustor":
                return (int) Math.round(350 + gpu * 18350 - (isDgx ? 2600 : 0));

            case "CrystalDiskMark":
                return ssdRead;
            case "AS SSD Benchmark":
                return (int) Math.round(ssdRead * 0.89 + (lp.getSsdSlot().toLowerCase(Locale.ROOT).contains("2x") ? 350 : 0));
            case "ATTO Disk Benchmark":
                return (int) Math.round(ssdRead * 0.96);

            case "MemTest86":
                return (int) Math.round(ramBw * 0.42 + (lp.getRam() >= 64 ? 12 : 4));
            case "AIDA64 Cache & Memory":
                return ramBw;
            case "Karhu RAM Test":
                return (int) Math.round(ramBw * 235 + cpu * 24000);

            default:
                return KatalogLaptop.hitungSkorLeaderboard(lp, tool);
        }
    }

    public static String formatSkorTool(int nilai, String tool) {
        String angka = String.format(Locale.US, "%,d", nilai).replace(',', '.');
        return angka + " " + getSatuanTool(tool);
    }
}