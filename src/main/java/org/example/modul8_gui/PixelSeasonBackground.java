package org.example;

import java.time.LocalDate;
import java.util.Random;
import javafx.animation.AnimationTimer;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class PixelSeasonBackground extends Pane {

    public static final String[] OPSI_TEMA = {
            "Tema: Auto (Musim)",
            "Spring (Sakura)",
            "Summer (Pantai)",
            "Autumn (Gugur)",
            "Winter (Salju)",
            "Event Tahun Baru"
    };

    private static final int PIXEL = 6;
    private static final int JUMLAH_PARTIKEL = 65;
    private static final int JUMLAH_AWAN = 7;

    private final Canvas canvas = new Canvas(1280, 800);
    private final Random rand = new Random();

    private final double[] px = new double[JUMLAH_PARTIKEL];
    private final double[] py = new double[JUMLAH_PARTIKEL];
    private final double[] vx = new double[JUMLAH_PARTIKEL];
    private final double[] vy = new double[JUMLAH_PARTIKEL];
    private final int[] pSize = new int[JUMLAH_PARTIKEL];
    private final int[] pColorIdx = new int[JUMLAH_PARTIKEL];

    private final double[] cloudX = new double[JUMLAH_AWAN];
    private final double[] cloudY = new double[JUMLAH_AWAN];
    private final double[] cloudSpeed = new double[JUMLAH_AWAN];
    private final int[] cloudWidth = new int[JUMLAH_AWAN];

    private String temaDipilih = OPSI_TEMA[0];
    private String musimAktif = deteksiMusimOtomatis();
    private long lastUpdateNs = 0;
    private int frameTick = 0;

    public PixelSeasonBackground() {
        setMouseTransparent(true);
        setOpacity(0.88);
        getChildren().add(canvas);

        canvas.widthProperty().bind(widthProperty());
        canvas.heightProperty().bind(heightProperty());

        inisialisasiObjek();

        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (now - lastUpdateNs < 42_000_000L) {
                    return;
                }
                lastUpdateNs = now;
                frameTick++;
                updateAnimasi();
                gambarFrame();
            }
        };
        timer.start();
    }

    public void setTema(String opsi) {
        if (opsi == null) return;
        this.temaDipilih = opsi;
        if (opsi.startsWith("Tema: Auto")) {
            this.musimAktif = deteksiMusimOtomatis();
        } else if (opsi.startsWith("Spring")) {
            this.musimAktif = "SPRING";
        } else if (opsi.startsWith("Summer")) {
            this.musimAktif = "SUMMER";
        } else if (opsi.startsWith("Autumn")) {
            this.musimAktif = "AUTUMN";
        } else if (opsi.startsWith("Winter")) {
            this.musimAktif = "WINTER";
        } else {
            this.musimAktif = "NEWYEAR";
        }
        inisialisasiObjek();
    }

    public String getTemaDipilih() {
        return temaDipilih;
    }

    private String deteksiMusimOtomatis() {
        LocalDate sekarang = LocalDate.now();
        int bulan = sekarang.getMonthValue();
        int tanggal = sekarang.getDayOfMonth();

        if ((bulan == 12 && tanggal >= 27) || (bulan == 1 && tanggal <= 7)) {
            return "NEWYEAR";
        }
        if (bulan == 12 || bulan <= 2) {
            return "WINTER";
        }
        if (bulan >= 3 && bulan <= 5) {
            return "SPRING";
        }
        if (bulan >= 6 && bulan <= 8) {
            return "SUMMER";
        }
        return "AUTUMN";
    }

    private void inisialisasiObjek() {
        double w = Math.max(1280, getWidth());
        double h = Math.max(800, getHeight());

        for (int i = 0; i < JUMLAH_PARTIKEL; i++) {
            px[i] = rand.nextDouble() * w;
            py[i] = rand.nextDouble() * h;
            resetKecepatanPartikel(i);
            pSize[i] = (rand.nextInt(3) == 0) ? PIXEL * 2 : PIXEL;
            pColorIdx[i] = rand.nextInt(4);
        }

        for (int i = 0; i < JUMLAH_AWAN; i++) {
            cloudX[i] = rand.nextDouble() * w;
            cloudY[i] = 55 + rand.nextDouble() * 190;
            cloudSpeed[i] = 0.45 + rand.nextDouble() * 0.75;
            cloudWidth[i] = 8 + rand.nextInt(6);
        }
    }

    private void resetKecepatanPartikel(int i) {
        switch (musimAktif) {
            case "WINTER":
                vx[i] = -0.6 + rand.nextDouble() * 1.2;
                vy[i] = 1.2 + rand.nextDouble() * 1.8;
                break;
            case "SPRING":
                vx[i] = 0.9 + rand.nextDouble() * 1.3;
                vy[i] = 0.9 + rand.nextDouble() * 1.4;
                break;
            case "AUTUMN":
                vx[i] = -1.2 + rand.nextDouble() * 2.4;
                vy[i] = 1.4 + rand.nextDouble() * 1.9;
                break;
            case "SUMMER":
                vx[i] = -0.5 + rand.nextDouble() * 1.0;
                vy[i] = -0.7 - rand.nextDouble() * 0.8;
                break;
            default:
                vx[i] = -1.5 + rand.nextDouble() * 3.0;
                vy[i] = 0.8 + rand.nextDouble() * 2.0;
                break;
        }
    }

    private void updateAnimasi() {
        double w = Math.max(300, canvas.getWidth());
        double h = Math.max(300, canvas.getHeight());

        for (int i = 0; i < JUMLAH_AWAN; i++) {
            cloudX[i] += cloudSpeed[i];
            if (cloudX[i] > w + 140) {
                cloudX[i] = -150;
                cloudY[i] = 55 + rand.nextDouble() * 190;
            }
        }

        for (int i = 0; i < JUMLAH_PARTIKEL; i++) {
            px[i] += vx[i];
            py[i] += vy[i];

            if ("SPRING".equals(musimAktif) || "AUTUMN".equals(musimAktif)) {
                px[i] += Math.sin((frameTick + i * 7) * 0.08) * 0.75;
            }

            if (py[i] > h + 20) {
                py[i] = -12;
                px[i] = rand.nextDouble() * w;
            } else if (py[i] < -20) {
                py[i] = h + 10;
                px[i] = rand.nextDouble() * w;
            }

            if (px[i] > w + 20) px[i] = -12;
            if (px[i] < -20) px[i] = w + 10;
        }
    }

    private void gambarFrame() {
        double w = canvas.getWidth();
        double h = canvas.getHeight();
        if (w < 10 || h < 10) return;

        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setImageSmoothing(false);

        // 1. Langit bergaris blok pixel yang cerah
        Color[] paletLangit = getPaletLangit();
        int jumlahBand = paletLangit.length;
        double tinggiBand = Math.ceil(h / jumlahBand);
        for (int b = 0; b < jumlahBand; b++) {
            gc.setFill(paletLangit[b]);
            gc.fillRect(0, b * tinggiBand, w, tinggiBand + 2);
        }

        // 2. Matahari / Bulan Pixel
        gambarBendaLangit(gc, w);

        // 3. Awan Pixel atau Kembang Api Tahun Baru
        if ("NEWYEAR".equals(musimAktif)) {
            gambarKembangApiPixel(gc, w, h);
        } else {
            for (int i = 0; i < JUMLAH_AWAN; i++) {
                gambarAwanPixel(gc, snap(cloudX[i]), snap(cloudY[i]), cloudWidth[i]);
            }
        }

        // 4. Bukit & Hutan Pohon Besar Sesuai Musim
        gambarLanskapHutan(gc, w, h);

        // 5. Partikel animasi pixel
        Color[] paletPartikel = getPaletPartikel();
        for (int i = 0; i < JUMLAH_PARTIKEL; i++) {
            gc.setFill(paletPartikel[pColorIdx[i] % paletPartikel.length]);
            gc.fillRect(snap(px[i]), snap(py[i]), pSize[i], pSize[i]);
        }
    }

    private void gambarBendaLangit(GraphicsContext gc, double w) {
        double sx = snap(w - 170);
        double sy = snap(92);

        if ("NEWYEAR".equals(musimAktif)) {
            gc.setFill(Color.web("#fef08a"));
            gc.fillRect(sx, sy, PIXEL * 7, PIXEL * 7);
            gc.setFill(getPaletLangit()[0]);
            gc.fillRect(sx + PIXEL * 2, sy - PIXEL, PIXEL * 5, PIXEL * 5);
        } else if ("SUMMER".equals(musimAktif)) {
            boolean besar = (frameTick / 14) % 2 == 0;
            gc.setFill(Color.web("#fef08a", 0.65));
            int pad = besar ? PIXEL * 2 : PIXEL;
            gc.fillRect(sx - pad, sy - pad, PIXEL * 9 + pad * 2, PIXEL * 9 + pad * 2);
            gc.setFill(Color.web("#facc15"));
            gc.fillRect(sx, sy, PIXEL * 9, PIXEL * 9);
        } else {
            gc.setFill(Color.web("#ffffff", 0.65));
            gc.fillRect(sx - PIXEL, sy - PIXEL, PIXEL * 9, PIXEL * 9);
            gc.setFill(Color.web("#fef9c3"));
            gc.fillRect(sx, sy, PIXEL * 7, PIXEL * 7);
        }
    }

    private void gambarAwanPixel(GraphicsContext gc, double x, double y, int lebarBlok) {
        Color warnaAwan = "AUTUMN".equals(musimAktif) ? Color.web("#ffedd5") : Color.WHITE;
        gc.setFill(warnaAwan);
        gc.fillRect(x + PIXEL, y, (lebarBlok - 2) * PIXEL, PIXEL * 2);
        gc.fillRect(x, y + PIXEL, lebarBlok * PIXEL, PIXEL * 2);
        gc.fillRect(x + PIXEL * 2, y - PIXEL, Math.max(2, lebarBlok - 4) * PIXEL, PIXEL);
    }

    private void gambarKembangApiPixel(GraphicsContext gc, double w, double h) {
        Color[] warnaLedak = {
                Color.web("#fde047"), Color.web("#f472b6"), Color.web("#38bdf8"), Color.web("#4ade80")
        };
        for (int f = 0; f < 5; f++) {
            int fase = (frameTick + f * 12) % 38;
            double cx = snap(w * (0.14 + f * 0.18));
            double cy = snap(115 + (f % 2) * 85);
            double radius = fase * 2.8;
            gc.setFill(warnaLedak[f % warnaLedak.length]);
            if (fase < 30) {
                for (int k = 0; k < 12; k++) {
                    double sudut = Math.toRadians(k * 30.0);
                    double bx = snap(cx + Math.cos(sudut) * radius);
                    double by = snap(cy + Math.sin(sudut) * radius);
                    gc.fillRect(bx, by, PIXEL + 2, PIXEL + 2);
                }
            }
        }
    }

    private void gambarLanskapHutan(GraphicsContext gc, double w, double h) {
        Color warnaBukitBelakang;
        Color warnaBukitDepan;

        switch (musimAktif) {
            case "SPRING":
                warnaBukitBelakang = Color.web("#86efac");
                warnaBukitDepan = Color.web("#4ade80");
                break;
            case "SUMMER":
                warnaBukitBelakang = Color.web("#0ea5e9"); // Laut biru cerah
                warnaBukitDepan = Color.web("#fde047");    // Pasir pantai
                break;
            case "AUTUMN":
                warnaBukitBelakang = Color.web("#fb923c");
                warnaBukitDepan = Color.web("#ea580c");
                break;
            case "NEWYEAR":
                warnaBukitBelakang = Color.web("#4338ca");
                warnaBukitDepan = Color.web("#312e81");
                break;
            default: // WINTER
                warnaBukitBelakang = Color.web("#7dd3fc");
                warnaBukitDepan = Color.web("#e0f2fe");
                break;
        }

        // 1. Bukit / Laut Latar Belakang
        gc.setFill(warnaBukitBelakang);
        for (double x = 0; x < w; x += PIXEL * 4) {
            double tinggi = 104 + Math.sin(x * 0.007) * 32;
            gc.fillRect(x, snap(h - tinggi), PIXEL * 4, tinggi + PIXEL);
        }

        // 2. Lapisan Hutan Belakang (rapat, ukuran sedang-besar)
        int idxBack = 0;
        for (double x = 24; x < w + 80; x += 128) {
            double dasarY = snap(h - 66 - Math.sin(x * 0.008) * 18);
            gambarPohonMusim(gc, x, dasarY, idxBack, true);
            idxBack++;
        }

        // 3. Tanah / Bukit Latar Depan
        gc.setFill(warnaBukitDepan);
        for (double x = 0; x < w; x += PIXEL * 4) {
            double tinggi = 46 + Math.cos(x * 0.010) * 16;
            gc.fillRect(x, snap(h - tinggi), PIXEL * 4, tinggi + PIXEL);
        }

        // 4. Lapisan Hutan Depan (Pohon Raksasa Berdetail Tinggi)
        int idxFront = 0;
        for (double x = 75; x < w + 60; x += 215) {
            double dasarY = snap(h - 24 - Math.cos(x * 0.010) * 12);
            gambarPohonMusim(gc, x, dasarY, idxFront, false);
            idxFront++;
        }
    }

    private void gambarPohonMusim(GraphicsContext gc, double cx, double dasarY, int idx, boolean lapisanBelakang) {
        int variasi = (idx * 5 + 3) % 3; // 0, 1, atau 2 (deterministik agar tidak berkedip)

        switch (musimAktif) {
            case "SPRING":
                // Hutan Pohon Sakura Besar
                if (lapisanBelakang) {
                    gambarPohonRindang(gc, cx, dasarY, 13 + variasi * 2, 16 + variasi * 2,
                            Color.web("#78350f"), Color.web("#451a03"),
                            Color.web("#db2777"), Color.web("#f472b6"), Color.web("#fbcfe8"), Color.WHITE);
                } else {
                    gambarPohonRindang(gc, cx, dasarY, 18 + variasi * 3, 22 + variasi * 2,
                            Color.web("#713f12"), Color.web("#422006"),
                            Color.web("#be185d"), Color.web("#f472b6"), Color.web("#f9a8d4"), Color.web("#fff1f2"));
                }
                break;

            case "SUMMER":
                // Hutan Tropis (Pohon Rindang Hijau di belakang + Pohon Palem/Kelapa Tinggi di depan)
                if (lapisanBelakang) {
                    gambarPohonRindang(gc, cx, dasarY, 13 + variasi * 2, 16 + variasi * 2,
                            Color.web("#78350f"), Color.web("#451a03"),
                            Color.web("#166534"), Color.web("#16a34a"), Color.web("#4ade80"), Color.web("#bbf7d0"));
                } else {
                    if (idx % 3 == 1) {
                        gambarPohonRindang(gc, cx, dasarY, 17 + variasi * 2, 22 + variasi * 2,
                                Color.web("#7c2d12"), Color.web("#431407"),
                                Color.web("#14532d"), Color.web("#15803d"), Color.web("#22c55e"), Color.web("#86efac"));
                    } else {
                        boolean miringKanan = (idx % 2 == 0);
                        gambarPohonPalemBesar(gc, cx, dasarY, 26 + variasi * 4, miringKanan, idx);
                    }
                }
                break;

            case "AUTUMN":
                // Hutan Musim Gugur (Variasi Merah Maple, Oranye Terbakar, dan Kuning Keemasan)
                Color gelap, utama, terang, aksen;
                if (idx % 3 == 0) {
                    gelap = Color.web("#991b1b");
                    utama = Color.web("#dc2626");
                    terang = Color.web("#f97316");
                    aksen = Color.web("#fde047");
                } else if (idx % 3 == 1) {
                    gelap = Color.web("#9a3412");
                    utama = Color.web("#ea580c");
                    terang = Color.web("#fb923c");
                    aksen = Color.web("#fef08a");
                } else {
                    gelap = Color.web("#a16207");
                    utama = Color.web("#d97706");
                    terang = Color.web("#facc15");
                    aksen = Color.web("#fef9c3");
                }

                if (lapisanBelakang) {
                    gambarPohonRindang(gc, cx, dasarY, 13 + variasi * 2, 16 + variasi * 2,
                            Color.web("#78350f"), Color.web("#451a03"), gelap, utama, terang, aksen);
                } else {
                    gambarPohonRindang(gc, cx, dasarY, 18 + variasi * 3, 22 + variasi * 2,
                            Color.web("#5c2d0c"), Color.web("#3b1a06"), gelap, utama, terang, aksen);
                }
                break;

            case "NEWYEAR":
                // Hutan Pinus Malam dengan Lampu Festival Tahun Baru
                if (lapisanBelakang) {
                    gambarPohonPinusBesar(gc, cx, dasarY, 5 + variasi, 18 + variasi * 2,
                            Color.web("#312e81"), Color.web("#1e3a8a"), Color.web("#1d4ed8"), Color.web("#3b82f6"),
                            false, false, idx);
                } else {
                    gambarPohonPinusBesar(gc, cx, dasarY, 6 + variasi, 24 + variasi * 2,
                            Color.web("#451a03"), Color.web("#064e3b"), Color.web("#047857"), Color.web("#10b981"),
                            false, true, idx);
                }
                break;

            default:
                // WINTER: Hutan Pinus Raksasa Berselimut Salju Tebal
                if (lapisanBelakang) {
                    gambarPohonPinusBesar(gc, cx, dasarY, 5 + variasi, 18 + variasi * 2,
                            Color.web("#64748b"), Color.web("#0f766e"), Color.web("#0d9488"), Color.web("#14b8a6"),
                            true, false, idx);
                } else {
                    gambarPohonPinusBesar(gc, cx, dasarY, 6 + variasi, 24 + variasi * 2,
                            Color.web("#713f12"), Color.web("#065f46"), Color.web("#15803d"), Color.web("#22c55e"),
                            true, false, idx);
                }
                break;
        }
    }

    // Pohon Hutan Rindang Besar (Sakura, Maple/Autumn, Tropis)
    private void gambarPohonRindang(GraphicsContext gc, double cx, double dasarY,
                                    int tinggiBatang, int lebarTajuk,
                                    Color batangUtama, Color batangBayangan,
                                    Color daunGelap, Color daunUtama, Color daunTerang, Color daunAksen) {
        int p = PIXEL;
        double x = snap(cx);
        double y = snap(dasarY);
        int lebarBatang = (lebarTajuk >= 20) ? 4 : 3;

        // Akar pohon melebar di dasar
        gc.setFill(batangBayangan);
        gc.fillRect(x - (lebarBatang / 2.0 + 2) * p, y - p, (lebarBatang + 4) * p, 2 * p);
        gc.fillRect(x - (lebarBatang / 2.0 + 1) * p, y - 3 * p, (lebarBatang + 2) * p, 2 * p);

        // Batang utama tinggi dan kokoh
        double bx = snap(x - (lebarBatang * p) / 2.0);
        double puncakBatangY = y - tinggiBatang * p;
        gc.setFill(batangUtama);
        gc.fillRect(bx, puncakBatangY, lebarBatang * p, tinggiBatang * p);

        // Bayangan sisi kanan batang
        gc.setFill(batangBayangan);
        gc.fillRect(bx + (lebarBatang - 1) * p, puncakBatangY, p, tinggiBatang * p);

        // Cabang kiri dan kanan menopang tajuk
        gc.setFill(batangUtama);
        gc.fillRect(x - 5 * p, puncakBatangY + 2 * p, 4 * p, 2 * p);
        gc.fillRect(x - 7 * p, puncakBatangY, 3 * p, 2 * p);
        gc.fillRect(x + 1 * p, puncakBatangY + 3 * p, 4 * p, 2 * p);
        gc.fillRect(x + 4 * p, puncakBatangY + p, 3 * p, 2 * p);

        // Tajuk daun berlapis (besar seperti kanopi hutan)
        double cy = puncakBatangY - 4 * p;
        int setengah = lebarTajuk / 2;

        // Lapisan 1: Bayangan bawah tajuk (paling lebar)
        gc.setFill(daunGelap);
        gc.fillRect(x - setengah * p, cy + 1 * p, lebarTajuk * p, 5 * p);
        gc.fillRect(x - (setengah - 2) * p, cy + 5 * p, (lebarTajuk - 4) * p, 2 * p);

        // Lapisan 2: Badan utama tajuk bertingkat
        gc.setFill(daunUtama);
        gc.fillRect(x - (setengah + 1) * p, cy - 3 * p, (lebarTajuk + 2) * p, 5 * p);
        gc.fillRect(x - (setengah - 1) * p, cy - 8 * p, (lebarTajuk - 2) * p, 6 * p);
        gc.fillRect(x - (setengah - 4) * p, cy - 12 * p, (lebarTajuk - 8) * p, 5 * p);

        // Lapisan 3: Highlight bagian atas & kiri tajuk
        gc.setFill(daunTerang);
        gc.fillRect(x - (setengah - 2) * p, cy - 9 * p, (lebarTajuk - 6) * p, 4 * p);
        gc.fillRect(x - (setengah - 5) * p, cy - 13 * p, (lebarTajuk - 11) * p, 3 * p);
        gc.fillRect(x - (setengah) * p, cy - 4 * p, (lebarTajuk / 2) * p, 3 * p);

        // Lapisan 4: Aksen kilau daun / kelopak bunga di beberapa titik
        gc.setFill(daunAksen);
        gc.fillRect(x - (setengah - 4) * p, cy - 11 * p, 2 * p, 2 * p);
        gc.fillRect(x + 2 * p, cy - 8 * p, 2 * p, 2 * p);
        gc.fillRect(x - 6 * p, cy - 4 * p, 2 * p, p);
        gc.fillRect(x + 5 * p, cy - 2 * p, 2 * p, 2 * p);
        gc.fillRect(x - 1 * p, cy - 13 * p, 3 * p, p);
    }

    // Pohon Pinus Raksasa Bertingkat (Winter Bersalju & Tahun Baru Berlampu)
    private void gambarPohonPinusBesar(GraphicsContext gc, double cx, double dasarY,
                                       int jumlahTingkat, int lebarDasar,
                                       Color warnaBatang, Color daunGelap, Color daunUtama, Color daunTerang,
                                       boolean bersalju, boolean lampuFestival, int seed) {
        int p = PIXEL;
        double x = snap(cx);
        double y = snap(dasarY);

        // Batang & akar pinus
        int lebarBatang = (lebarDasar >= 22) ? 4 : 3;
        double bx = snap(x - (lebarBatang * p) / 2.0);
        gc.setFill(warnaBatang);
        gc.fillRect(bx, y - 9 * p, lebarBatang * p, 10 * p);
        gc.fillRect(bx - p, y - p, (lebarBatang + 2) * p, 2 * p);

        // Susun tingkat-tingkat segitiga pinus dari bawah ke puncak
        double curY = y - 8 * p;
        Color[] warnaLampu = {
                Color.web("#fde047"), Color.web("#38bdf8"), Color.web("#f472b6"), Color.web("#4ade80")
        };

        for (int t = 0; t < jumlahTingkat; t++) {
            int lebarTier = Math.max(4, lebarDasar - t * 3);
            int tinggiTier = 5;
            int setengah = lebarTier / 2;

            // Gambar blok bertangga ke atas membentuk siluet pinus tajam
            for (int baris = 0; baris < tinggiTier; baris++) {
                int wBaris = Math.max(2, lebarTier - baris * 2);
                double xBaris = snap(x - (wBaris * p) / 2.0);
                double yBaris = curY - baris * p;

                gc.setFill(baris == 0 ? daunGelap : daunUtama);
                gc.fillRect(xBaris, yBaris, wBaris * p, p);

                // Highlight sisi kiri tiap tingkat
                if (baris > 0 && wBaris >= 4) {
                    gc.setFill(daunTerang);
                    gc.fillRect(xBaris, yBaris, Math.max(2, wBaris / 3) * p, p);
                }
            }

            // Lapisan salju tebal di puncak & tepi cabang untuk Winter
            if (bersalju) {
                int wSalju = Math.max(2, lebarTier - 4);
                gc.setFill(Color.WHITE);
                gc.fillRect(snap(x - (wSalju * p) / 2.0), curY - (tinggiTier - 1) * p, wSalju * p, p);
                gc.fillRect(x - setengah * p, curY - p, 2 * p, p);
                gc.fillRect(x + (setengah - 2) * p, curY - p, 2 * p, p);
                gc.setFill(Color.web("#e0f2fe"));
                gc.fillRect(snap(x - ((wSalju - 2) * p) / 2.0), curY - (tinggiTier - 2) * p, Math.max(2, wSalju - 2) * p, p);
            }

            // Lampu hias berkedip untuk Event Tahun Baru
            if (lampuFestival && lebarTier >= 6) {
                int faseKedip = (frameTick / 10 + seed + t) % warnaLampu.length;
                gc.setFill(warnaLampu[faseKedip]);
                gc.fillRect(x - (setengah - 2) * p, curY - p, p, p);

                gc.setFill(warnaLampu[(faseKedip + 2) % warnaLampu.length]);
                gc.fillRect(x + (setengah - 3) * p, curY - 2 * p, p, p);

                if (t % 2 == 0) {
                    gc.setFill(warnaLampu[(faseKedip + 1) % warnaLampu.length]);
                    gc.fillRect(x, curY - 3 * p, p, p);
                }
            }

            curY -= 4 * p;
        }

        // Ujung puncak pohon pinus
        gc.setFill(bersalju ? Color.WHITE : (lampuFestival ? Color.web("#fde047") : daunTerang));
        gc.fillRect(x - p, curY - p, 2 * p, 2 * p);
    }

    // Pohon Palem / Kelapa Raksasa Bergoyang (Khusus Summer)
    private void gambarPohonPalemBesar(GraphicsContext gc, double cx, double dasarY,
                                       int tinggiUnit, boolean miringKanan, int seed) {
        int p = PIXEL;
        double arah = miringKanan ? 1.0 : -1.0;
        double goyang = Math.sin(frameTick * 0.08 + seed) * 1.5;

        double puncakX = cx;
        double puncakY = dasarY;

        // Batang melengkung beruas-ruas pixel
        for (int s = 0; s < tinggiUnit; s++) {
            double progress = (double) s / tinggiUnit;
            double offsetX = arah * Math.pow(progress, 1.5) * 6.5 * p + progress * goyang * p;
            double segX = snap(cx + offsetX);
            double segY = snap(dasarY - s * p);
            int tebal = (s < 4) ? 4 : (s < tinggiUnit / 2 ? 3 : 2);

            gc.setFill((s % 2 == 0) ? Color.web("#92400e") : Color.web("#78350f"));
            gc.fillRect(segX - (tebal * p) / 2.0, segY, tebal * p, p);

            puncakX = segX;
            puncakY = segY;
        }

        // Pelepah daun palem besar melengkung ke 6 arah
        double[][] arahDaun = {
                {-1.0, -0.35}, {-0.85, 0.25}, {-0.55, -0.85},
                {1.0, -0.35},  {0.85, 0.25},  {0.55, -0.85}
        };

        for (int d = 0; d < arahDaun.length; d++) {
            double dx = arahDaun[d][0];
            double dy = arahDaun[d][1];
            for (int k = 1; k <= 10; k++) {
                double lengkungBawah = (k * k) * 0.045;
                double lx = snap(puncakX + dx * k * p);
                double ly = snap(puncakY + (dy * k + lengkungBawah) * p);

                gc.setFill(k <= 5 ? Color.web("#15803d") : Color.web("#22c55e"));
                gc.fillRect(lx, ly, 2 * p, 2 * p);

                // Helai daun menjuntai di bawah pelepah
                if (k >= 3 && k <= 9) {
                    gc.setFill(Color.web("#4ade80"));
                    gc.fillRect(lx, ly + 2 * p, p, p);
                }
            }
        }

        // Gugusan buah kelapa di bawah tajuk
        gc.setFill(Color.web("#451a03"));
        gc.fillRect(puncakX - 2 * p, puncakY + p, 2 * p, 2 * p);
        gc.fillRect(puncakX + p, puncakY + p, 2 * p, 2 * p);
        gc.fillRect(puncakX - p, puncakY + 2 * p, 2 * p, 2 * p);
    }

    private Color[] getPaletLangit() {
        switch (musimAktif) {
            case "SPRING":
                return new Color[]{Color.web("#7dd3fc"), Color.web("#bae6fd"), Color.web("#fbcfe8"), Color.web("#fdf2f8")};
            case "SUMMER":
                return new Color[]{Color.web("#0ea5e9"), Color.web("#38bdf8"), Color.web("#7dd3fc"), Color.web("#fef08a")};
            case "AUTUMN":
                return new Color[]{Color.web("#f97316"), Color.web("#fb923c"), Color.web("#fdba74"), Color.web("#fef3c7")};
            case "NEWYEAR":
                return new Color[]{Color.web("#312e81"), Color.web("#4338ca"), Color.web("#6366f1"), Color.web("#818cf8")};
            default:
                return new Color[]{Color.web("#38bdf8"), Color.web("#7dd3fc"), Color.web("#bae6fd"), Color.web("#e0f2fe")};
        }
    }

    private Color[] getPaletPartikel() {
        switch (musimAktif) {
            case "SPRING":
                return new Color[]{Color.web("#ec4899"), Color.web("#f472b6"), Color.web("#fbcfe8"), Color.WHITE};
            case "SUMMER":
                return new Color[]{Color.web("#facc15"), Color.web("#fef08a"), Color.web("#38bdf8"), Color.WHITE};
            case "AUTUMN":
                return new Color[]{Color.web("#ea580c"), Color.web("#f97316"), Color.web("#facc15"), Color.web("#ef4444")};
            case "NEWYEAR":
                return new Color[]{Color.web("#fde047"), Color.web("#38bdf8"), Color.web("#f472b6"), Color.web("#4ade80")};
            default:
                return new Color[]{Color.WHITE, Color.web("#f0f9ff"), Color.web("#e0f2fe"), Color.WHITE};
        }
    }

    private double snap(double nilai) {
        return Math.floor(nilai / PIXEL) * PIXEL;
    }
}