package org.example;

import java.util.Locale;

public class KatalogLaptop {
    public static final String[] DAFTAR_TIPE = {
            "Semua Tipe",
            "Entry-Level",
            "Ultrabook",
            "Bisnis",
            "2-in-1",
            "Creator",
            "Gaming",
            "AI Workstation"
    };

    public static final String[] DAFTAR_PROSESOR = {
            "Semua Prosesor",
            "Semua ARM (NVIDIA / Qualcomm / Apple / Huawei)",
            "Semua x86 (Intel / AMD)",
            "Intel (x86)",
            "AMD (x86)",
            "NVIDIA (ARM)",
            "Qualcomm Snapdragon (ARM)",
            "Apple Silicon (ARM)",
            "Huawei Kirin (ARM)"
    };

    public static final String[] DAFTAR_KEBUTUHAN = {
            "Kuliah & Office",
            "Programming & IT",
            "AI & Machine Learning",
            "Bisnis & Presentasi",
            "Desain & Editing",
            "Gaming"
    };

    public static final String[] OPSI_RAM_PRESET = {
            "Bebas",
            "8 GB",
            "16 GB",
            "24 GB",
            "32 GB",
            "48 GB",
            "64 GB",
            "96 GB",
            "128 GB"
    };

    public static final String[] DAFTAR_KATEGORI_LEADERBOARD = {
            "Kekuatan Gaming",
            "Editing Video & Foto",
            "Rendering 3D & CAD",
            "AI & Machine Learning",
            "Programming & Multitasking",
            "Portabilitas & Mobilitas",
            "Value for Money",
            "Skor Keseluruhan"
    };

    private final Laptop[] daftarLaptop;

    public KatalogLaptop() {
        // Format 18 kolom:
        // [0]tipe, [1]nama, [2]merk, [3]harga, [4]ram, [5]ssd, [6]gpu, [7]bobot, [8]oled,
        // [9]prosesor, [10]ramTipe, [11]ramMax, [12]ramSlot, [13]ssdTipe, [14]ssdMax, [15]ssdSlot,
        // [16]merkProsesor, [17]arsitekturCpu
        String[][] dataMentah = {
                // ================= 1. ENTRY-LEVEL / PELAJAR (17 MODEL) =================
                {"harian", "Zyrex L-Book N4020", "Zyrex", "4499000", "8", "128", "Intel UHD Graphics 600", "1.40", "false",
                        "Intel Celeron N4020", "DDR4 Onboard", "8", "Onboard (Tidak Upgradeable)", "eMMC + M.2 SATA", "512", "1x M.2 Tambahan", "Intel", "x86"},
                {"harian", "Chuwi CoreBook X i3", "Chuwi", "4999000", "8", "512", "Intel UHD Graphics", "1.36", "false",
                        "Intel Core i3-1215U", "DDR4 3200MHz", "32", "1x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 3", "1000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"harian", "Zyrex Ultra N100", "Zyrex", "5399000", "8", "256", "Intel UHD Graphics", "1.40", "false",
                        "Intel Processor N100", "DDR4 3200MHz", "16", "1x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 3", "1000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"harian", "Advan Soulmate Plus R5", "Advan", "5699000", "8", "256", "AMD Radeon Graphics", "1.40", "false",
                        "AMD Ryzen 5 3500U", "DDR4 3200MHz", "32", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 3", "1000", "1x M.2 (Ganti SSD)", "AMD", "x86"},
                {"harian", "Zyrex D-Tech Ryzen 5", "Zyrex", "6479000", "16", "256", "AMD Radeon Vega 8", "1.40", "false",
                        "AMD Ryzen 5 3500U", "DDR4 3200MHz", "32", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 3", "1000", "1x M.2 (Ganti SSD)", "AMD", "x86"},
                {"harian", "Advan Workmate R5-3500U", "Advan", "6649000", "8", "256", "AMD Radeon Vega 8", "1.40", "false",
                        "AMD Ryzen 5 3500U", "DDR4 3200MHz", "32", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 3", "1000", "1x M.2 (Ganti SSD)", "AMD", "x86"},
                {"harian", "Axioo Hype 5 AMD X3-1", "Axioo", "6699000", "8", "256", "AMD Radeon Graphics", "1.41", "false",
                        "AMD Ryzen 5 3500U", "DDR4 3200MHz", "64", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 3", "2000", "1x M.2 (Ganti SSD)", "AMD", "x86"},
                {"harian", "Lenovo IdeaPad Slim 3i 14", "Lenovo", "6899000", "8", "512", "Intel UHD Graphics", "1.37", "false",
                        "Intel Core i3-1315U", "LPDDR5 4800MHz", "16", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "1000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"harian", "Acer Aspire Lite 14 AL14", "Acer", "6999000", "8", "512", "Intel UHD Graphics", "1.35", "false",
                        "Intel Core i3-N300", "DDR5 4800MHz", "16", "1x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "1000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"harian", "Infinix XBook 15 Ryzen 5", "Infinix", "7399000", "8", "512", "AMD Radeon Graphics", "1.59", "false",
                        "AMD Ryzen 5 5500U", "DDR4 Onboard", "16", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 3", "1000", "1x M.2 (Ganti SSD)", "AMD", "x86"},
                {"harian", "ASUS Vivobook Go 15 OLED", "ASUS", "7499000", "8", "512", "AMD Radeon Graphics", "1.63", "true",
                        "AMD Ryzen 3 7320U", "LPDDR5 Onboard", "8", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 3", "1000", "1x M.2 (Ganti SSD)", "AMD", "x86"},
                {"harian", "HP 14-em0014AU Ryzen 5", "HP", "7799000", "8", "512", "AMD Radeon Graphics", "1.40", "false",
                        "AMD Ryzen 5 7520U", "LPDDR5 5500MHz", "16", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "1000", "1x M.2 (Ganti SSD)", "AMD", "x86"},
                {"harian", "Axioo Hype AI 3 G3", "Axioo", "8199000", "16", "512", "Intel Graphics NPU", "1.45", "false",
                        "Intel Core 3 100U", "DDR5 4800MHz", "32", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "2000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"harian", "Tecno Megabook K15S", "Tecno", "8809000", "8", "512", "AMD Radeon Graphics", "1.75", "false",
                        "AMD Ryzen 5 7430U", "DDR4 3200MHz", "32", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 3", "2000", "1x M.2 (Ganti SSD)", "AMD", "x86"},
                {"harian", "Dell Inspiron 15 3530", "Dell", "9499000", "16", "512", "Intel Iris Xe Graphics", "1.62", "false",
                        "Intel Core i5-1334U", "DDR4 3200MHz", "32", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"harian", "Xiaomi RedmiBook 15 Pro", "Xiaomi", "9699000", "16", "512", "Intel Iris Xe Graphics", "1.70", "false",
                        "Intel Core i5-13500H", "LPDDR5 5200MHz", "16", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"harian", "ASUS Vivobook 14 M1407KA", "ASUS", "10400000", "16", "512", "AMD Radeon Graphics", "1.46", "false",
                        "AMD Ryzen AI 5 340", "DDR5 5600MHz", "32", "1x Onboard + 1x SO-DIMM", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "AMD", "x86"},

                // ================= 2. ULTRABOOK / TIPIS & AI (30 MODEL) =================
                {"ultrabook", "Zyrex Blaze i5-12450H", "Zyrex", "8199000", "16", "512", "Intel UHD Graphics", "1.45", "false",
                        "Intel Core i5-12450H", "DDR4 3200MHz", "32", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"ultrabook", "Advan Workplus AIR", "Advan", "9190000", "16", "512", "AMD Radeon 660M", "1.30", "false",
                        "AMD Ryzen 5 6600H", "LPDDR5 Onboard", "16", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "2x M.2 (1 Slot Kosong)", "AMD", "x86"},
                {"ultrabook", "Tecno Megabook T1 14 R5", "Tecno", "9499000", "16", "512", "AMD Radeon Graphics", "1.39", "false",
                        "AMD Ryzen 5 7430U", "LPDDR4X Onboard", "16", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 3", "2000", "1x M.2 (Ganti SSD)", "AMD", "x86"},
                {"ultrabook", "Honor MagicBook X14", "Honor", "9799000", "16", "512", "Intel Iris Xe Graphics", "1.40", "false",
                        "Intel Core i5-13420H", "LPDDR4X Onboard", "16", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"ultrabook", "Infinix Inbook Air Pro+ OLED", "Infinix", "9999000", "16", "512", "Intel Iris Xe Graphics", "1.00", "true",
                        "Intel Core i5-1334U", "LPDDR4X Onboard", "16", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "1000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"ultrabook", "Huawei MateBook D14 i5", "Huawei", "10799000", "16", "512", "Intel UHD Graphics", "1.39", "false",
                        "Intel Core i5-13420H", "LPDDR4X Onboard", "16", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "1000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"ultrabook", "MSI Modern 14 C13M", "MSI", "10999000", "8", "512", "Intel Iris Xe", "1.30", "false",
                        "Intel Core i5-1335U", "DDR4 3200MHz", "16", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"ultrabook", "Tecno Megabook T1 14 i9", "Tecno", "12109000", "16", "512", "Intel Iris Xe Graphics", "1.48", "false",
                        "Intel Core i9-13900HK", "LPDDR4X Onboard", "16", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 3", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"ultrabook", "Tecno Megabook S14 OLED", "Tecno", "14129000", "16", "1000", "Intel Arc Graphics", "0.90", "true",
                        "Intel Core Ultra 5 125H", "LPDDR5X Onboard", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"ultrabook", "Acer Swift Air 14", "Acer", "14949000", "16", "512", "Intel Arc Graphics", "1.25", "false",
                        "Intel Core Ultra 5 225U", "LPDDR5X 6400MHz", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"ultrabook", "Apple MacBook Air M4 13", "Apple", "15999000", "16", "256", "Apple 8-Core GPU", "1.24", "false",
                        "Apple M4 (10-Core ARM)", "Unified Memory", "32", "Onboard (Tidak Upgradeable)", "Apple NVMe PCIe", "2000", "Soldered (Tidak Upgradeable)", "Apple", "ARM"},
                {"ultrabook", "HP OmniBook X 14 Snapdragon", "HP", "16149000", "16", "512", "Qualcomm Adreno (45 TOPS)", "1.34", "false",
                        "Qualcomm Snapdragon X Plus X1P-42-100", "LPDDR5X Onboard", "16", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Qualcomm", "ARM"},
                {"ultrabook", "Acer Swift Go 14 AI", "Acer", "18000000", "16", "1000", "Intel Arc Graphics", "1.32", "true",
                        "Intel Core Ultra 5 225H", "LPDDR5X 7467MHz", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"ultrabook", "ASUS Zenbook A14 UX3407QA", "ASUS", "18999000", "16", "1000", "Qualcomm Adreno (45 TOPS)", "0.98", "false",
                        "Qualcomm Snapdragon X X1-26-100", "LPDDR5X Onboard", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Qualcomm", "ARM"},
                {"ultrabook", "ASUS Zenbook 14 OLED UM3406", "ASUS", "19700000", "16", "1000", "AMD Radeon Graphics", "1.20", "true",
                        "AMD Ryzen AI 7 445", "LPDDR5X Onboard", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "AMD", "x86"},
                {"ultrabook", "Tecno Megabook T14 Air", "Tecno", "19839000", "16", "512", "Intel Iris Xe Graphics", "0.99", "false",
                        "Intel Core i5-1334U", "LPDDR5 Onboard", "16", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"ultrabook", "Microsoft Surface Laptop 7 13.8", "Microsoft", "21184000", "16", "1000", "Qualcomm Adreno (45 TOPS)", "1.34", "false",
                        "Qualcomm Snapdragon X Elite X1E-80-100", "LPDDR5X Onboard", "64", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 2230 (Ganti SSD)", "Qualcomm", "ARM"},
                {"ultrabook", "Samsung Galaxy Book4 Edge 14", "Samsung", "21999000", "16", "512", "Qualcomm Adreno (45 TOPS)", "1.16", "true",
                        "Qualcomm Snapdragon X Elite X1E-80-100", "LPDDR5X Onboard", "16", "Onboard (Tidak Upgradeable)", "eUFS / NVMe Internal", "1000", "Soldered (Tidak Upgradeable)", "Qualcomm", "ARM"},
                {"ultrabook", "ASUS Zenbook 14 OLED UX3405CA", "ASUS", "23999000", "16", "1000", "Intel Arc Graphics", "1.20", "true",
                        "Intel Core Ultra 5 225H", "LPDDR5X Onboard", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"ultrabook", "Honor MagicBook Art 14 OLED", "Honor", "24500000", "32", "1000", "Intel Arc Graphics", "1.03", "true",
                        "Intel Core Ultra 7 155H", "LPDDR5X 7467MHz", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"ultrabook", "Framework Laptop 13 Ryzen AI", "Framework", "24900000", "32", "1000", "AMD Radeon 880M", "1.30", "false",
                        "AMD Ryzen AI 7 350", "DDR5 5600MHz", "96", "2x SO-DIMM (Modular Upgrade)", "NVMe PCIe Gen 4", "4000", "1x M.2 (Modular)", "AMD", "x86"},
                {"ultrabook", "LG Gram 14 SuperSlim OLED", "LG", "25999000", "16", "1000", "Intel Arc Graphics", "0.99", "true",
                        "Intel Core Ultra 7 255H", "LPDDR5X 7467MHz", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"ultrabook", "Huawei MateBook X Pro Ultra 9", "Huawei", "29999000", "32", "2000", "Intel Arc Graphics", "0.98", "true",
                        "Intel Core Ultra 9 185H", "LPDDR5X Onboard", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"ultrabook", "Apple MacBook Air M5 15", "Apple", "30186000", "16", "512", "Apple M5 GPU", "1.51", "false",
                        "Apple M5 (10-Core ARM)", "Unified Memory", "32", "Onboard (Tidak Upgradeable)", "Apple NVMe PCIe", "2000", "Soldered (Tidak Upgradeable)", "Apple", "ARM"},
                {"ultrabook", "ASUS Zenbook S14 OLED", "ASUS", "34999000", "32", "1000", "Intel Arc 140V", "1.20", "true",
                        "Intel Core Ultra 7 258V", "LPDDR5X 8533MHz", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"ultrabook", "Dell XPS 14 OLED DA14250", "Dell", "38900000", "32", "1000", "Intel Arc 140T", "1.68", "true",
                        "Intel Core Ultra 7 255H", "LPDDR5X 6400MHz", "64", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "4000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"ultrabook", "Samsung Galaxy Book5 Pro 14", "Samsung", "40946000", "16", "512", "Intel Arc 140V", "1.23", "true",
                        "Intel Core Ultra 7 256V", "LPDDR5X 8533MHz", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"ultrabook", "ASUS Zenbook A16 (X2 Extreme)", "ASUS", "40991000", "48", "1000", "Qualcomm Adreno X2 (80 TOPS)", "1.20", "true",
                        "Qualcomm Snapdragon X2 Elite Extreme X2E-94-100", "LPDDR5X 228GB/s", "48", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Qualcomm", "ARM"},
                {"ultrabook", "LG Gram Pro 16 16Z90U", "LG", "45498000", "32", "512", "Intel Arc Graphics", "1.24", "false",
                        "Intel Core Ultra 7 355", "LPDDR5X 8533MHz", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "4000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"ultrabook", "Microsoft Surface Laptop Ultra 2026", "Microsoft", "52000000", "64", "2000", "NVIDIA RTX Spark N1X (6144 CUDA)", "1.55", "true",
                        "NVIDIA RTX Spark N1X (20-Core ARM)", "LPDDR5X Unified", "64", "Onboard Unified (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "NVIDIA", "ARM"},

                // ================= 3. BISNIS / PROFESIONAL (13 MODEL) =================
                {"bisnis", "Lenovo ThinkPad T14", "Lenovo", "5300000", "16", "512", "Intel UHD Graphics", "1.46", "false",
                        "Intel Core i5-10310U", "DDR4 2666MHz", "48", "1x Onboard + 1x SO-DIMM", "NVMe PCIe Gen 3", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"bisnis", "Lenovo ThinkBook 14 G7", "Lenovo", "13499000", "16", "512", "Intel Arc Graphics", "1.38", "false",
                        "Intel Core Ultra 5 125U", "DDR5 5600MHz", "64", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "4000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"bisnis", "ASUS ExpertBook P1 P1403", "ASUS", "13999000", "16", "512", "Intel UHD Graphics", "1.41", "false",
                        "Intel Core i7-13620H", "DDR5 5200MHz", "64", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "2000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"bisnis", "Acer TravelMate P4 14", "Acer", "16499000", "16", "512", "Intel Arc Graphics", "1.39", "false",
                        "Intel Core Ultra 5 125H", "DDR5 5600MHz", "64", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"bisnis", "Dell Latitude 5450 Ultra 5", "Dell", "18999000", "16", "512", "Intel Graphics", "1.40", "false",
                        "Intel Core Ultra 5 135U vPro", "DDR5 5600MHz", "64", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"bisnis", "HP EliteBook 845 G11", "HP", "23143000", "16", "512", "AMD Radeon 780M", "1.41", "false",
                        "AMD Ryzen 7 PRO 8840U", "DDR5 5600MHz", "64", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "AMD", "x86"},
                {"bisnis", "Dynabook Portege X40L-K", "Dynabook", "24500000", "16", "512", "Intel Iris Xe Graphics", "1.05", "false",
                        "Intel Core i7-1360P vPro", "LPDDR5 4800MHz", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"bisnis", "HP OmniBook Ultra 14", "HP", "25500000", "32", "1000", "AMD Radeon 890M", "1.35", "false",
                        "AMD Ryzen AI 9 HX 375", "LPDDR5X 7500MHz", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "AMD", "x86"},
                {"bisnis", "MSI Prestige 14 AI Evo", "MSI", "26999000", "32", "1000", "Intel Arc Graphics", "1.70", "false",
                        "Intel Core Ultra 7 155H", "DDR5 5600MHz", "64", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"bisnis", "Lenovo ThinkPad X1 Carbon Gen 14", "Lenovo", "34000000", "32", "1000", "Intel Arc Graphics", "1.09", "true",
                        "Intel Core Ultra 7 258V", "LPDDR5X 8533MHz", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 5", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"bisnis", "Lenovo ThinkPad X9-15p Gen 1", "Lenovo", "36500000", "32", "1000", "Intel Arc Graphics", "1.45", "true",
                        "Intel Core Ultra 7 258V", "LPDDR5X 8533MHz", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"bisnis", "HP OmniBook Ultra 16 (RTX Spark)", "HP", "45000000", "32", "1000", "NVIDIA RTX Spark N1X (6144 CUDA)", "1.65", "true",
                        "NVIDIA RTX Spark N1X (20-Core ARM)", "LPDDR5X Unified", "64", "Onboard Unified (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "NVIDIA", "ARM"},
                {"bisnis", "Microsoft Surface Laptop 7 64GB", "Microsoft", "59071000", "64", "1000", "Qualcomm Adreno (45 TOPS)", "1.34", "false",
                        "Qualcomm Snapdragon X Elite 12-Core", "LPDDR5X Onboard", "64", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 2230 (Ganti SSD)", "Qualcomm", "ARM"},

                // ================= 4. 2-IN-1 / CONVERTIBLE (11 MODEL) =================
                {"convertible", "Chuwi MiniBook X N100 2-in-1", "Chuwi", "5499000", "12", "512", "Intel UHD Graphics", "0.92", "false",
                        "Intel Processor N100", "LPDDR5 Onboard", "12", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 3", "1000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"convertible", "Lenovo IdeaPad Flex 5i 14", "Lenovo", "10410000", "16", "512", "Intel Iris Xe Graphics", "1.50", "false",
                        "Intel Core i5-1335U", "LPDDR4X Onboard", "16", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "1000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"convertible", "Lenovo Yoga 6 13ABR8", "Lenovo", "13999000", "16", "512", "AMD Radeon Graphics", "1.39", "false",
                        "AMD Ryzen 7 7730U", "LPDDR4X Onboard", "16", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "1000", "1x M.2 (Ganti SSD)", "AMD", "x86"},
                {"convertible", "HP OmniBook X Flip", "HP", "18500000", "16", "512", "Intel Arc Graphics", "1.38", "true",
                        "Intel Core Ultra 5 226V", "LPDDR5X 8533MHz", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"convertible", "Microsoft Surface Pro 12 Copilot+", "Microsoft", "19500000", "16", "512", "Qualcomm Adreno (45 TOPS)", "0.89", "false",
                        "Qualcomm Snapdragon X Plus 8-Core", "LPDDR5X Onboard", "16", "Onboard (Tidak Upgradeable)", "UFS / NVMe Internal", "1000", "1x M.2 2230 (Ganti SSD)", "Qualcomm", "ARM"},
                {"convertible", "MSI Summit E13 AI Evo Flip", "MSI", "26499000", "32", "1000", "Intel Arc Graphics", "1.39", "false",
                        "Intel Core Ultra 7 155H", "LPDDR5 Onboard", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"convertible", "Lenovo Yoga 9i 2-in-1 Gen 11", "Lenovo", "29500000", "32", "1000", "Intel Arc Graphics", "1.35", "true",
                        "Intel Core Ultra 7 258V", "LPDDR5X 8533MHz", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"convertible", "Samsung Galaxy Book5 Pro 360", "Samsung", "33999000", "16", "1000", "Intel Arc 140V", "1.69", "true",
                        "Intel Core Ultra 7 256V", "LPDDR5X 8533MHz", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"convertible", "ASUS ProArt PZ14 (X2 Elite)", "ASUS", "34500000", "32", "1000", "Qualcomm Adreno X2 (80 TOPS)", "0.79", "true",
                        "Qualcomm Snapdragon X2 Elite X2E-88-100", "LPDDR5X Onboard", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Qualcomm", "ARM"},
                {"convertible", "ASUS Zenbook DUO UX8407", "ASUS", "54000000", "32", "1000", "Intel Arc Graphics", "1.65", "true",
                        "Intel Core Ultra 9 285H", "LPDDR5X Onboard", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"convertible", "Huawei MateBook Fold 2026 OLED", "Huawei", "87909000", "24", "512", "Huawei Maleoon Integrated", "1.16", "true",
                        "Huawei Kirin X90 Plus (ARM)", "LPDDR5X Onboard", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "Soldered (Tidak Upgradeable)", "Huawei", "ARM"},

                // ================= 5. CREATOR / MULTIMEDIA (13 MODEL) =================
                {"kreatif", "ASUS Vivobook 16X K3605ZF", "ASUS", "10000000", "16", "512", "RTX 2050 4GB", "1.80", "false",
                        "Intel Core i5-12500H", "DDR4 3200MHz", "24", "1x Onboard + 1x SO-DIMM", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"kreatif", "Xiaomi Book Pro 16 OLED", "Xiaomi", "19999000", "16", "1000", "RTX 4050 6GB", "1.80", "true",
                        "Intel Core Ultra 7 155H", "LPDDR5X Onboard", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"kreatif", "Honor MagicBook Pro 16 RTX", "Honor", "22999000", "32", "1000", "RTX 4060 8GB", "1.86", "false",
                        "Intel Core Ultra 7 155H", "LPDDR5X Onboard", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"kreatif", "Gigabyte Aero 16 OLED Creator", "Gigabyte", "27999000", "32", "1000", "RTX 4070 8GB", "2.10", "true",
                        "Intel Core i9-13900H", "DDR5 5200MHz", "64", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "4000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"kreatif", "Apple MacBook Pro M4 14", "Apple", "28799000", "16", "512", "Apple M4 10-Core", "1.55", "false",
                        "Apple M4 (10-Core ARM)", "Unified Memory", "32", "Onboard (Tidak Upgradeable)", "Apple NVMe PCIe", "2000", "Soldered (Tidak Upgradeable)", "Apple", "ARM"},
                {"kreatif", "Framework Laptop 16 Modular", "Framework", "32500000", "32", "1000", "AMD Radeon RX 7700S 8GB", "2.40", "false",
                        "AMD Ryzen 9 7940HS", "DDR5 5600MHz", "96", "2x SO-DIMM (Modular Upgrade)", "NVMe PCIe Gen 4", "4000", "2x M.2 (Modular)", "AMD", "x86"},
                {"kreatif", "MSI Creator Z16 HX Studio", "MSI", "37999000", "32", "2000", "RTX 4070 8GB", "2.35", "false",
                        "Intel Core i9-14900HX", "DDR5 5600MHz", "96", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "4000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"kreatif", "Lenovo Yoga Pro 9 Gen 11", "Lenovo", "39500000", "32", "1000", "RTX 5070 8GB", "1.93", "true",
                        "Intel Core Ultra 9 285H", "LPDDR5X 7467MHz", "64", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "4000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"kreatif", "ASUS ProArt P14 H7407 (RTX Spark)", "ASUS", "42000000", "32", "1000", "NVIDIA RTX Spark N1X (6144 CUDA)", "1.48", "true",
                        "NVIDIA RTX Spark N1X (20-Core ARM)", "LPDDR5X Unified", "64", "Onboard Unified (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "NVIDIA", "ARM"},
                {"kreatif", "Dell XPS 16 9640 OLED RTX", "Dell", "46500000", "32", "1000", "RTX 4070 8GB", "2.18", "true",
                        "Intel Core Ultra 9 185H", "LPDDR5X 7467MHz", "64", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "4000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"kreatif", "Apple MacBook Pro 14 M4 Max", "Apple", "56679000", "36", "1000", "Apple M4 Max 32-Core GPU", "1.62", "false",
                        "Apple M4 Max (14-Core ARM)", "Unified Memory 410GB/s", "128", "Onboard (Tidak Upgradeable)", "Apple NVMe PCIe", "8000", "Soldered (Tidak Upgradeable)", "Apple", "ARM"},
                {"kreatif", "ASUS ProArt P16 H7606 Flagship", "ASUS", "68999000", "64", "2000", "RTX 5070 12GB", "1.85", "true",
                        "AMD Ryzen AI 9 HX 370", "LPDDR5X 7500MHz", "64", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "4000", "2x M.2 (1 Slot Kosong)", "AMD", "x86"},
                {"kreatif", "Apple MacBook Pro 16 M4 Max", "Apple", "118999000", "128", "4000", "Apple M4 Max 40-Core GPU", "2.15", "false",
                        "Apple M4 Max (16-Core ARM)", "Unified Memory 546GB/s", "128", "Onboard (Full 128GB)", "Apple NVMe PCIe", "8000", "Soldered (Tidak Upgradeable)", "Apple", "ARM"},

                // ================= 6. AI WORKSTATION & SUPERCOMPUTER (8 MODEL) =================
                {"ai_workstation", "ASUS ProArt P16 H7607 (RTX Spark 128GB)", "ASUS", "65000000", "128", "2000", "NVIDIA RTX Spark N1X (6144 CUDA)", "1.77", "true",
                        "NVIDIA RTX Spark N1X (20-Core ARM)", "LPDDR5X Unified", "128", "Onboard Unified (Full 128GB)", "NVMe PCIe Gen 4", "4000", "2x M.2 (1 Slot Kosong)", "NVIDIA", "ARM"},
                {"ai_workstation", "HP ZBook Fury 16 G11 Workstation", "HP", "78500000", "64", "2000", "NVIDIA RTX 4000 Ada 12GB", "2.40", "false",
                        "Intel Core i9-14900HX vPro", "DDR5 ECC 5600MHz", "128", "4x SO-DIMM (Upgrade s/d 128GB)", "NVMe PCIe Gen 4", "8000", "4x M.2 (3 Slot Kosong)", "Intel", "x86"},
                {"ai_workstation", "Dell Precision 7680 Workstation", "Dell", "82000000", "64", "2000", "NVIDIA RTX 5000 Ada 16GB", "2.60", "true",
                        "Intel Core i9-13950HX vPro", "CAMM DDR5 5600MHz", "128", "CAMM Modular (Upgrade s/d 128GB)", "NVMe PCIe Gen 4", "8000", "3x M.2 (2 Slot Kosong)", "Intel", "x86"},
                {"ai_workstation", "NVIDIA DGX Spark 64GB (OEM Edition)", "NVIDIA", "85000000", "64", "2000", "NVIDIA Blackwell (1 PFLOP FP4)", "1.20", "false",
                        "NVIDIA GB10 Grace Blackwell (20-Core ARM)", "LPDDR5X Unified 273GB/s", "64", "Unified (Sync Cluster 2x -> 128GB)", "NVMe PCIe Gen 4", "4000", "1x M.2 Self-Encrypting", "NVIDIA", "ARM"},
                {"ai_workstation", "Lenovo ThinkPad P16 Gen 3 Workstation", "Lenovo", "94500000", "64", "2000", "NVIDIA RTX 5000 Ada 16GB", "2.95", "true",
                        "Intel Core Ultra 9 285HX vPro", "DDR5 ECC 5600MHz", "128", "4x SO-DIMM (Upgrade s/d 128GB)", "NVMe PCIe Gen 5", "8000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"ai_workstation", "Zyrex Apex AI Workstation 128GB", "Zyrex", "120000000", "128", "1000", "AMD Radeon 8060S (Unified AI)", "1.50", "false",
                        "AMD Ryzen AI Max+ 395 (16-Core)", "LPDDR5X Unified 256GB/s", "128", "Onboard Unified (Full 128GB)", "NVMe PCIe Gen 4", "4000", "2x M.2 (1 Slot Kosong)", "AMD", "x86"},
                {"ai_workstation", "Lenovo ThinkPad P16 Max Edition", "Lenovo", "134900000", "128", "4000", "NVIDIA RTX Pro 5000 24GB", "2.95", "true",
                        "Intel Core Ultra 9 285HX vPro", "DDR5 ECC 5600MHz", "128", "4x SO-DIMM (Full 128GB)", "NVMe PCIe Gen 5", "8000", "2x M.2 (Upgrade s/d 8TB)", "Intel", "x86"},
                {"ai_workstation", "NVIDIA DGX Spark Founders Edition", "NVIDIA", "145000000", "128", "4000", "NVIDIA Blackwell (1 PFLOP FP4)", "1.20", "false",
                        "NVIDIA GB10 Grace Blackwell (20-Core ARM)", "LPDDR5X Unified 273GB/s", "128", "Unified (Sync Cluster 2x -> 256GB)", "NVMe PCIe Gen 4", "4000", "1x M.2 Self-Encrypting (4TB)", "NVIDIA", "ARM"},

                // ================= 7. GAMING & ULTRA-FLAGSHIP (34 MODEL) =================
                {"gaming", "Axioo Pongo 725", "Axioo", "9999000", "16", "512", "RTX 2050 4GB", "1.99", "false",
                        "Intel Core i7-12650H", "DDR4 3200MHz", "64", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "2000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"gaming", "ASUS Gaming K16 K3605", "ASUS", "10099000", "16", "512", "RTX 2050 4GB", "1.80", "false",
                        "Intel Core i5-13420H", "DDR4 3200MHz", "24", "1x Onboard + 1x SO-DIMM", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"gaming", "ASUS TUF Gaming A15 FA506NF", "ASUS", "10500000", "8", "512", "RTX 2050 4GB", "2.30", "false",
                        "AMD Ryzen 5 7535HS", "DDR5 4800MHz", "64", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "2000", "2x M.2 (1 Slot Kosong)", "AMD", "x86"},
                {"gaming", "Advan Pixelwar RX 6500M", "Advan", "10999000", "16", "512", "AMD Radeon RX 6500M 4GB", "2.15", "false",
                        "AMD Ryzen 5 6600H", "LPDDR5 Onboard", "16", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "2x M.2 (1 Slot Kosong)", "AMD", "x86"},
                {"gaming", "Infinix GT Book RTX 3050", "Infinix", "12999000", "16", "512", "RTX 3050 6GB", "1.99", "false",
                        "Intel Core i5-12450H", "LPDDR5X Onboard", "16", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "Intel", "x86"},
                {"gaming", "MSI Thin A15 B7UC", "MSI", "13900000", "16", "512", "RTX 3050 4GB", "1.86", "false",
                        "AMD Ryzen 5 7535HS", "DDR5 4800MHz", "64", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "AMD", "x86"},
                {"gaming", "Colorful Evol P15 RTX 4060", "Colorful", "14499000", "16", "512", "RTX 4060 8GB", "2.35", "false",
                        "Intel Core i7-13620H", "DDR5 4800MHz", "64", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "2000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"gaming", "Gigabyte G6 KF RTX 4060", "Gigabyte", "15999000", "16", "512", "RTX 4060 8GB", "2.30", "false",
                        "Intel Core i7-13620H", "DDR5 4800MHz", "64", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "4000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"gaming", "Acer Nitro V 16 AI Intel", "Acer", "15999000", "16", "512", "RTX 4050 6GB", "2.50", "false",
                        "Intel Core 5 210H", "DDR5 5200MHz", "64", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "2000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"gaming", "Axioo Pongo 760 V2 RTX 4060", "Axioo", "16499000", "16", "512", "RTX 4060 8GB", "2.05", "false",
                        "Intel Core i7-13620H", "DDR4 3200MHz", "64", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "4000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"gaming", "Lenovo LOQ 15ARP10E", "Lenovo", "17200000", "16", "512", "RTX 3050 6GB", "2.38", "false",
                        "AMD Ryzen 7 7435HS", "DDR5 4800MHz", "64", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "2000", "2x M.2 (1 Slot Kosong)", "AMD", "x86"},
                {"gaming", "HP Victus 15-fb3150AX", "HP", "18500000", "16", "512", "RTX 5050 8GB", "2.29", "false",
                        "AMD Ryzen 7 8845HS", "DDR5 5600MHz", "64", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "2000", "1x M.2 (Ganti SSD)", "AMD", "x86"},
                {"gaming", "Lenovo LOQ 15IRX11 RTX 5050", "Lenovo", "19895000", "16", "512", "RTX 5050 8GB", "2.38", "false",
                        "Intel Core i7-14700HX", "DDR5 5600MHz", "64", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "2000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"gaming", "Acer Nitro V 15 AI RTX 5050", "Acer", "21699000", "16", "512", "RTX 5050 8GB", "2.11", "false",
                        "Intel Core 5 210H", "DDR5 5200MHz", "64", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "2000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"gaming", "MSI Katana 15 HX RTX 5060", "MSI", "23499000", "16", "1000", "RTX 5060 8GB", "2.25", "false",
                        "Intel Core i7-14650HX", "DDR5 5600MHz", "96", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "4000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"gaming", "HP Omen 16 AP0776AX RTX 5060", "HP", "24759000", "16", "1000", "RTX 5060 8GB", "2.35", "false",
                        "AMD Ryzen AI 7 350", "DDR5 5600MHz", "64", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "4000", "2x M.2 (1 Slot Kosong)", "AMD", "x86"},
                {"gaming", "Dell Alienware 16 Aurora", "Alienware", "26298000", "32", "2000", "RTX 5060 8GB", "2.55", "false",
                        "Intel Core 7 240H", "DDR5 5600MHz", "64", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "4000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"gaming", "Dell Alienware 15 Ryzen 7", "Alienware", "27309000", "32", "1000", "RTX 5060 8GB", "2.45", "false",
                        "AMD Ryzen 7 260", "DDR5 5600MHz", "64", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "4000", "2x M.2 (1 Slot Kosong)", "AMD", "x86"},
                {"gaming", "Acer Predator Helios Neo 16S AI", "Acer", "32000000", "16", "1000", "RTX 5060 8GB", "2.30", "true",
                        "Intel Core Ultra 7 255HX", "DDR5 6400MHz", "128", "2x SO-DIMM (Upgrade s/d 128GB)", "NVMe PCIe Gen 4", "4000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"gaming", "Razer Blade 14 OLED 2026", "Razer", "36999000", "32", "1000", "RTX 5070 8GB", "1.84", "true",
                        "AMD Ryzen AI 9 365", "LPDDR5X 7500MHz", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "4000", "1x M.2 (Ganti SSD)", "AMD", "x86"},
                {"gaming", "HP Omen 16 AH0779TX RTX 5070 Ti", "HP", "40599000", "32", "1000", "RTX 5070 Ti 12GB", "2.42", "false",
                        "Intel Core Ultra 9 275HX", "DDR5 5600MHz", "96", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 5", "4000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"gaming", "ASUS ROG Zephyrus G14 GA403", "ASUS", "41000000", "32", "1000", "RTX 5060 8GB", "1.50", "true",
                        "AMD Ryzen AI 9 HX 370", "LPDDR5X 7500MHz", "32", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "4000", "1x M.2 (Ganti SSD)", "AMD", "x86"},
                {"gaming", "Gigabyte AORUS 16X ASG", "Gigabyte", "41410000", "32", "1000", "RTX 4070 8GB", "2.30", "false",
                        "Intel Core i9-14900HX", "DDR5 5600MHz", "64", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "4000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"gaming", "HP Omen Max 16 RTX 5080", "HP", "45079000", "32", "2000", "RTX 5080 16GB", "2.68", "true",
                        "Intel Core Ultra 9 275HX", "DDR5 6400MHz", "128", "2x SO-DIMM (Upgrade s/d 128GB)", "NVMe PCIe Gen 5", "4000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"gaming", "MSI Stealth 16 AI Studio", "MSI", "48500000", "32", "2000", "RTX 5070 Ti 12GB", "1.99", "true",
                        "Intel Core Ultra 9 285H", "DDR5 5600MHz", "96", "2x SO-DIMM (Upgradeable)", "NVMe PCIe Gen 4", "4000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"gaming", "Lenovo Legion Pro 7i RTX 5070 Ti", "Lenovo", "59444000", "32", "1000", "RTX 5070 Ti 12GB", "2.65", "true",
                        "Intel Core Ultra 9 275HX", "DDR5 6400MHz", "128", "2x SO-DIMM (Upgrade s/d 128GB)", "NVMe PCIe Gen 5", "4000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"gaming", "ASUS ROG Zephyrus G16 2026", "ASUS", "72999000", "64", "1000", "RTX 5070 12GB", "1.85", "true",
                        "Intel Core Ultra 9 386H", "LPDDR5X 7467MHz", "64", "Onboard (Tidak Upgradeable)", "NVMe PCIe Gen 4", "4000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"gaming", "MSI Raider 18 HX AI A2XW", "MSI", "88999000", "64", "2000", "RTX 5080 16GB", "3.60", "false",
                        "Intel Core Ultra 9 285HX", "DDR5 6400MHz", "128", "2x SO-DIMM (Upgrade s/d 128GB)", "NVMe PCIe Gen 5", "4000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"gaming", "ASUS ROG Strix SCAR 18 2026", "ASUS", "96000000", "64", "2000", "RTX 5090 24GB", "3.10", "false",
                        "Intel Core Ultra 9 275HX", "DDR5 5600MHz", "128", "2x SO-DIMM (Upgrade s/d 128GB)", "NVMe PCIe Gen 5", "4000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"gaming", "Lenovo Legion Pro 7i RTX 5090", "Lenovo", "96673000", "32", "1000", "RTX 5090 24GB", "2.68", "true",
                        "Intel Core Ultra 9 290HX Plus", "DDR5 6400MHz", "128", "2x SO-DIMM (Upgrade s/d 128GB)", "NVMe PCIe Gen 5", "4000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"gaming", "Dell Alienware 18 Area-51 RTX 5090", "Alienware", "104402000", "64", "2000", "RTX 5090 24GB", "3.85", "false",
                        "Intel Core Ultra 9 275HX", "DDR5 6400MHz", "128", "2x SO-DIMM (Upgrade s/d 128GB)", "NVMe PCIe Gen 5", "8000", "3x M.2 (2 Slot Kosong)", "Intel", "x86"},
                {"gaming", "Gigabyte AORUS Master 18", "Gigabyte", "108999000", "64", "2000", "RTX 5090 24GB", "3.50", "false",
                        "Intel Core Ultra 9 275HX", "DDR5 6400MHz", "128", "4x SO-DIMM (Upgrade s/d 128GB)", "NVMe PCIe Gen 5", "8000", "2x M.2 (1 Slot Kosong)", "Intel", "x86"},
                {"gaming", "MSI Titan 18 HX AI A2XW", "MSI", "124999000", "64", "4000", "RTX 5090 24GB", "3.60", "false",
                        "Intel Core Ultra 9 285HX", "DDR5 6400MHz", "128", "4x SO-DIMM (Upgrade s/d 128GB)", "NVMe PCIe Gen 5", "8000", "3x M.2 (1x Gen 5 + 2x Gen 4)", "Intel", "x86"},
                {"gaming", "Razer Blade 18 Ultimate 2026", "Razer", "129500000", "64", "4000", "RTX 5090 24GB", "3.10", "false",
                        "Intel Core Ultra 9 285HX", "DDR5 5600MHz", "128", "2x SO-DIMM (Upgrade s/d 128GB)", "NVMe PCIe Gen 5", "8000", "2x M.2 (Upgrade s/d 8TB)", "Intel", "x86"}
        };

        daftarLaptop = new Laptop[dataMentah.length];

        for (int i = 0; i < dataMentah.length; i++) {
            String tipe   = dataMentah[i][0];
            String nama   = dataMentah[i][1];
            String merk   = dataMentah[i][2];
            int harga     = Integer.parseInt(dataMentah[i][3]);
            int ram       = Integer.parseInt(dataMentah[i][4]);
            int ssd       = Integer.parseInt(dataMentah[i][5]);
            String gpu    = dataMentah[i][6];
            double bobot  = Double.parseDouble(dataMentah[i][7]);
            boolean oled  = Boolean.parseBoolean(dataMentah[i][8]);

            Laptop lp;
            switch (tipe) {
                case "harian":
                    lp = new LaptopHarian(nama, merk, harga, ram, ssd, gpu, bobot, oled);
                    break;
                case "ultrabook":
                    lp = new LaptopUltrabook(nama, merk, harga, ram, ssd, gpu, bobot, oled);
                    break;
                case "bisnis":
                    lp = new LaptopBisnis(nama, merk, harga, ram, ssd, gpu, bobot, oled);
                    break;
                case "convertible":
                    lp = new LaptopConvertible(nama, merk, harga, ram, ssd, gpu, bobot, oled);
                    break;
                case "ai_workstation":
                    lp = new LaptopAIWorkstation(nama, merk, harga, ram, ssd, gpu, bobot, oled);
                    break;
                case "gaming":
                    lp = new LaptopGaming(nama, merk, harga, ram, ssd, gpu, bobot, oled);
                    break;
                default:
                    lp = new LaptopKreatif(nama, merk, harga, ram, ssd, gpu, bobot, oled);
                    break;
            }

            lp.setSpesifikasiDetail(
                    dataMentah[i][9],
                    dataMentah[i][16],
                    dataMentah[i][17],
                    dataMentah[i][10],
                    Integer.parseInt(dataMentah[i][11]),
                    dataMentah[i][12],
                    dataMentah[i][13],
                    Integer.parseInt(dataMentah[i][14]),
                    dataMentah[i][15]
            );

            daftarLaptop[i] = lp;
        }
    }

    public int getTotalKatalog() {
        return daftarLaptop.length;
    }

    public static String formatRupiah(int angka) {
        return String.format(Locale.US, "Rp %,d", angka).replace(',', '.');
    }

    public static String formatKapasitas(int gb) {
        if (gb >= 1000 && gb % 1000 == 0) {
            return (gb / 1000) + " TB";
        }
        return gb + " GB";
    }

    public static String klasifikasiHarga(int harga) {
        if (harga < 9000000) {
            return "Entry-Level";
        } else if (harga <= 18000000) {
            return "Mid-Range";
        } else if (harga <= 35000000) {
            return "High-End";
        } else if (harga <= 80000000) {
            return "Flagship";
        } else {
            return "Ultra-Flagship";
        }
    }

    public static String kodeKebutuhan(String label) {
        if (label == null) return "umum";
        switch (label) {
            case "Kuliah & Office": return "kuliah";
            case "Programming & IT": return "coding";
            case "AI & Machine Learning": return "ai";
            case "Bisnis & Presentasi": return "bisnis";
            case "Desain & Editing": return "editing";
            case "Gaming": return "gaming";
            default: return "umum";
        }
    }

    public static String getDeskripsiKategoriLeaderboard(String kategori) {
        if (kategori == null) return "";
        switch (kategori) {
            case "Kekuatan Gaming":
                return "Peringkat berdasarkan kekuatan GPU diskrit (FPS & Ray Tracing), kecepatan prosesor, dan performa memori gaming.";
            case "Editing Video & Foto":
                return "Peringkat berdasarkan performa encoding prosesor, kapasitas RAM, kecepatan SSD, GPU akselerasi, serta kualitas layar.";
            case "Rendering 3D & CAD":
                return "Peringkat berdasarkan kekuatan komputasi GPU/VRAM (Blender, Maya, AutoCAD), multi-core CPU, dan kapasitas RAM besar.";
            case "AI & Machine Learning":
                return "Peringkat berdasarkan kapasitas Unified Memory / VRAM hingga 128 GB, performa Tensor/CUDA/NPU TOPS, dan bandwidth memori.";
            case "Programming & Multitasking":
                return "Peringkat berdasarkan kecepatan kompilasi CPU, kapasitas & potensi upgrade RAM (Docker/VM), SSD cepat, dan kenyamanan kerja.";
            case "Portabilitas & Mobilitas":
                return "Peringkat berdasarkan bobot paling ringan, efisiensi arsitektur ARM/ultrabook, serta keseimbangan performa harian.";
            case "Value for Money":
                return "Peringkat rasio performa spesifikasi terbaik dibandingkan harga jualnya di kelas masing-masing.";
            default:
                return "Peringkat rata-rata gabungan seluruh 6 aspek (Prosesor, Memori, Penyimpanan, Grafis, Portabilitas, dan Fitur).";
        }
    }

    public static void cetakLog(String pesan) {
        System.out.println("[LOG SISTEM] " + pesan);
    }

    private boolean cocokFilterProsesor(Laptop lp, String filterProsesor) {
        if (filterProsesor == null || "Semua Prosesor".equals(filterProsesor)) {
            return true;
        }
        if (filterProsesor.startsWith("Semua ARM")) {
            return lp.isArm();
        }
        if (filterProsesor.startsWith("Semua x86")) {
            return !lp.isArm();
        }
        switch (filterProsesor) {
            case "Intel (x86)":
                return "Intel".equalsIgnoreCase(lp.getMerkProsesor());
            case "AMD (x86)":
                return "AMD".equalsIgnoreCase(lp.getMerkProsesor());
            case "NVIDIA (ARM)":
                return "NVIDIA".equalsIgnoreCase(lp.getMerkProsesor());
            case "Qualcomm Snapdragon (ARM)":
                return "Qualcomm".equalsIgnoreCase(lp.getMerkProsesor());
            case "Apple Silicon (ARM)":
                return "Apple".equalsIgnoreCase(lp.getMerkProsesor());
            case "Huawei Kirin (ARM)":
                return "Huawei".equalsIgnoreCase(lp.getMerkProsesor());
            default:
                return true;
        }
    }

    public static int hitungSkorLeaderboard(Laptop lp, String kategori) {
        String gpuLower = lp.getGpu().toLowerCase(Locale.ROOT);
        String cpuLower = lp.getProsesor().toLowerCase(Locale.ROOT);
        double nilai;

        switch (kategori) {
            case "Kekuatan Gaming":
                nilai = lp.getSkorGrafis() * 0.48
                        + lp.getSkorProsesor() * 0.24
                        + lp.getSkorMemori() * 0.16
                        + lp.getSkorPenyimpanan() * 0.12;
                if ("Gaming".equals(lp.getTipe())) nilai += 7;
                if (gpuLower.contains("rtx 50")) nilai += 4;
                if (cpuLower.contains("gb10")) nilai -= 22;
                else if (lp.isArm() && !gpuLower.contains("rtx spark")) nilai -= 10;
                break;

            case "Editing Video & Foto":
                nilai = lp.getSkorProsesor() * 0.28
                        + lp.getSkorMemori() * 0.25
                        + lp.getSkorGrafis() * 0.22
                        + lp.getSkorPenyimpanan() * 0.15
                        + lp.getSkorFitur() * 0.10;
                if (lp.isLayarOled()) nilai += 5;
                if ("Creator".equals(lp.getTipe())) nilai += 6;
                if (cpuLower.contains("m4 max")) nilai += 7;
                if (cpuLower.contains("gb10")) nilai -= 10;
                break;

            case "Rendering 3D & CAD":
                nilai = lp.getSkorGrafis() * 0.42
                        + lp.getSkorProsesor() * 0.25
                        + lp.getSkorMemori() * 0.21
                        + lp.getSkorPenyimpanan() * 0.12;
                if (gpuLower.contains("pro 5000") || gpuLower.contains("5000 ada") || gpuLower.contains("5090") || gpuLower.contains("1 pflop")) {
                    nilai += 7;
                }
                if (lp.getRam() >= 64) nilai += 4;
                break;

            case "AI & Machine Learning":
                nilai = lp.getSkorMemori() * 0.32
                        + lp.getSkorGrafis() * 0.30
                        + lp.getSkorProsesor() * 0.23
                        + lp.getSkorPenyimpanan() * 0.15;
                if (cpuLower.contains("gb10") || cpuLower.contains("ai max+")) nilai += 12;
                else if (gpuLower.contains("rtx spark") || gpuLower.contains("pro 5000") || gpuLower.contains("5090") || cpuLower.contains("m4 max")) {
                    nilai += 7;
                }
                if (lp.getRam() >= 128) nilai += 5;
                if (gpuLower.contains("80 tops")) nilai += 4;
                break;

            case "Programming & Multitasking":
                nilai = lp.getSkorProsesor() * 0.30
                        + lp.getSkorMemori() * 0.30
                        + lp.getSkorPenyimpanan() * 0.18
                        + lp.getSkorPortabilitas() * 0.12
                        + lp.getSkorFitur() * 0.10;
                if (lp.getRam() >= 32) nilai += 4;
                if (lp.isRamUpgradeable()) nilai += 3;
                break;

            case "Portabilitas & Mobilitas":
                nilai = lp.getSkorPortabilitas() * 0.56
                        + lp.getSkorFitur() * 0.18
                        + lp.getSkorProsesor() * 0.14
                        + lp.getSkorMemori() * 0.12;
                if (lp.isArm()) nilai += 6;
                if (lp.getBobot() <= 1.25) nilai += 5;
                if (cpuLower.contains("gb10") || cpuLower.contains("ai max+")) nilai -= 20;
                break;

            case "Value for Money":
                double perfRata = (lp.getSkorProsesor() + lp.getSkorMemori()
                        + lp.getSkorPenyimpanan() + lp.getSkorGrafis() + lp.getSkorFitur()) / 5.0;
                double hargaJuta = lp.getHarga() / 1_000_000.0;
                nilai = (perfRata / Math.pow(hargaJuta + 4.0, 0.35)) * 3.4;
                break;

            default:
                nilai = lp.getSkorTotalStatistik();
                break;
        }

        return (int) Math.max(10, Math.min(100, Math.round(nilai)));
    }

    public HasilRekomendasi[] getLeaderboardUmum(boolean modeBenchmark, String kategoriAtauTool,
                                                 String filterTipe, String filterProsesor) {
        HasilRekomendasi[] temp = new HasilRekomendasi[daftarLaptop.length];
        int jumlah = 0;

        for (int i = 0; i < daftarLaptop.length; i++) {
            Laptop lp = daftarLaptop[i];
            boolean cocokTipe = (filterTipe == null || "Semua Tipe".equals(filterTipe) || lp.getTipe().equals(filterTipe));
            if (cocokTipe && cocokFilterProsesor(lp, filterProsesor)) {
                int skor = modeBenchmark
                        ? BenchmarkSuite.hitungSkorTool(lp, kategoriAtauTool)
                        : hitungSkorLeaderboard(lp, kategoriAtauTool);
                temp[jumlah++] = new HasilRekomendasi(lp, skor);
            }
        }

        HasilRekomendasi[] hasil = new HasilRekomendasi[jumlah];
        for (int i = 0; i < jumlah; i++) {
            hasil[i] = temp[i];
        }

        urutkanDescending(hasil);
        return hasil;
    }

    public HasilRekomendasi[] getJuaraPerTipe(boolean modeBenchmark, String kategoriAtauTool, String filterProsesor) {
        HasilRekomendasi[] temp = new HasilRekomendasi[DAFTAR_TIPE.length];
        int jumlah = 0;

        for (int i = 1; i < DAFTAR_TIPE.length; i++) {
            String tipe = DAFTAR_TIPE[i];
            HasilRekomendasi[] daftarTipe = getLeaderboardUmum(modeBenchmark, kategoriAtauTool, tipe, filterProsesor);
            if (daftarTipe.length > 0) {
                temp[jumlah++] = daftarTipe[0];
            }
        }

        HasilRekomendasi[] hasil = new HasilRekomendasi[jumlah];
        for (int i = 0; i < jumlah; i++) {
            hasil[i] = temp[i];
        }

        urutkanDescending(hasil);
        return hasil;
    }

    private void urutkanDescending(HasilRekomendasi[] hasil) {
        for (int i = 0; i < hasil.length - 1; i++) {
            for (int j = 0; j < hasil.length - i - 1; j++) {
                HasilRekomendasi a = hasil[j];
                HasilRekomendasi b = hasil[j + 1];
                boolean harusTukar = false;

                if (a.getSkor() < b.getSkor()) {
                    harusTukar = true;
                } else if (a.getSkor() == b.getSkor()) {
                    int totalA = a.getLaptop().getSkorTotalStatistik();
                    int totalB = b.getLaptop().getSkorTotalStatistik();
                    if (totalA < totalB) {
                        harusTukar = true;
                    } else if (totalA == totalB && a.getLaptop().getHarga() > b.getLaptop().getHarga()) {
                        harusTukar = true;
                    }
                }

                if (harusTukar) {
                    hasil[j] = b;
                    hasil[j + 1] = a;
                }
            }
        }
    }

    public HasilRekomendasi[] cariRekomendasi(int budgetMax, String filterTipe, String filterProsesor,
                                              String labelKebutuhan, int ramMin, boolean hitungMaxRam,
                                              boolean prioritasRingan, boolean butuhOled) {
        String kode = kodeKebutuhan(labelKebutuhan);
        HasilRekomendasi[] temp = new HasilRekomendasi[daftarLaptop.length];
        int jumlahCocok = 0;

        for (int i = 0; i < daftarLaptop.length; i++) {
            Laptop lp = daftarLaptop[i];
            boolean cocokTipe = "Semua Tipe".equals(filterTipe) || lp.getTipe().equals(filterTipe);
            boolean cocokCpu = cocokFilterProsesor(lp, filterProsesor);
            int kapasitasRamAcuan = hitungMaxRam ? lp.getRamMax() : lp.getRam();

            if (cocokTipe && cocokCpu) {
                if (lp.getHarga() <= budgetMax) {
                    if (kapasitasRamAcuan >= ramMin) {
                        int skor = lp.hitungSkor(kode, prioritasRingan, butuhOled);
                        temp[jumlahCocok++] = new HasilRekomendasi(lp, skor);
                    }
                }
            }
        }

        HasilRekomendasi[] hasil = new HasilRekomendasi[jumlahCocok];
        for (int i = 0; i < jumlahCocok; i++) {
            hasil[i] = temp[i];
        }

        urutkanDescending(hasil);
        return hasil;
    }

    public Laptop cariByNama(String nama) {
        int i = 0;
        while (i < daftarLaptop.length) {
            if (daftarLaptop[i].getNama().equalsIgnoreCase(nama)) {
                return daftarLaptop[i];
            }
            i++;
        }
        return null;
    }
}