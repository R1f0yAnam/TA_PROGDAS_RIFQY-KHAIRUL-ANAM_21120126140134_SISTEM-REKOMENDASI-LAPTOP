package org.example;

import java.util.Locale;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class Main extends Application {

    private static final String STYLE_INPUT =
            "-fx-background-color: rgba(255,255,255,0.92); -fx-border-color: #cbd5e1; "
                    + "-fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 6 10; -fx-font-size: 12.2;";

    private static final String STYLE_GLASS_PANEL =
            "-fx-background-color: rgba(255,255,255,0.78); -fx-background-radius: 14; "
                    + "-fx-border-color: rgba(255,255,255,0.85); -fx-border-width: 1.2; -fx-border-radius: 14;";

    private static final String[] TAB_STATISTIK = {
            "Ringkasan",
            "CPU (8)",
            "GPU (8)",
            "Storage (3)",
            "RAM (3)"
    };

    private final KatalogLaptop katalog = new KatalogLaptop();
    private final RiwayatStack stackRiwayat = new RiwayatStack(5);
    private final BandingkanQueue queueBandingkan = new BandingkanQueue(8);

    private VBox containerHasil;
    private Label labelStatusHasil;
    private HBox boxPreviewTipe;

    // Pop-up Filter & Urutkan di pojok kanan atas Hasil Rekomendasi
    private FilterHasilPopup filterPopup;
    private Button btnFilterHasil;
    private boolean sudahPernahCari = false;
    private String lastNamaUser = "";
    private int lastBudget = 150000000;
    private String lastTipeDipilih = "Semua Tipe";
    private String lastKebutuhan = "AI & Machine Learning";

    // Background Animasi Pixel Musiman
    private PixelSeasonBackground pixelBg;

    // Menu Pojok Kiri Atas (Leaderboard)
    private Button btnLeaderboard;
    private SplitPane splitKiriTengah;
    private LeaderboardView leaderboardView;
    private boolean modeLeaderboard = false;

    // Panel Kanan (Bandingkan / Riwayat)
    private Button btnTabRiwayat;
    private Button btnTabBandingkan;
    private VBox panelKanan;
    private Label lblJudulPanelKanan;
    private VBox containerPanelKanan;
    private Button btnAksiPanelKanan;
    private String tabAktif = "bandingkan";

    // Panel Bawah (Statistik & Hasil Benchmark — Ukuran Ringkas)
    private RadarChartView radarChart;
    private VBox containerTabelBeda;
    private ScrollPane scrollTabelBeda;
    private String tabStatistikAktif = "Ringkasan";

    @Override
    public void start(Stage stage) {
        // === HEADER MODERN ===
        btnLeaderboard = new Button("Leaderboard");

        Label lblKatalogPill = new Label(katalog.getTotalKatalog() + " MODEL • 22 BENCHMARK");
        lblKatalogPill.setFont(Font.font("Segoe UI", FontWeight.BOLD, 10));
        lblKatalogPill.setTextFill(Color.web("#7dd3fc"));
        lblKatalogPill.setPadding(new Insets(2, 9, 2, 9));
        lblKatalogPill.setStyle("-fx-background-color: rgba(56,189,248,0.18); -fx-background-radius: 999; -fx-border-color: rgba(125,211,252,0.45); -fx-border-radius: 999;");

        Label judul = new Label("SISTEM REKOMENDASI LAPTOP");
        judul.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 20));
        judul.setTextFill(Color.WHITE);

        HBox barisJudul = new HBox(10, judul, lblKatalogPill);
        barisJudul.setAlignment(Pos.CENTER_LEFT);

        Label subJudul = new Label("Intel, AMD, Apple Silicon, Qualcomm Snapdragon X/X2, NVIDIA RTX Spark N1X & DGX Spark");
        subJudul.setFont(Font.font("Segoe UI", 11.5));
        subJudul.setTextFill(Color.web("#cbd5e1"));

        VBox boxJudul = new VBox(2, barisJudul, subJudul);

        Region spacerHeader = new Region();
        HBox.setHgrow(spacerHeader, Priority.ALWAYS);

        pixelBg = new PixelSeasonBackground();
        ComboBox<String> comboTema = new ComboBox<>();
        comboTema.getItems().addAll(PixelSeasonBackground.OPSI_TEMA);
        comboTema.getSelectionModel().select(0);
        comboTema.setStyle("-fx-background-color: rgba(255,255,255,0.95); -fx-background-radius: 999; "
                + "-fx-border-color: rgba(255,255,255,0.5); -fx-border-radius: 999; -fx-font-size: 11.5;");
        comboTema.setOnAction(e -> pixelBg.setTema(comboTema.getValue()));

        btnTabRiwayat = new Button("Riwayat (0)");
        btnTabBandingkan = new Button("Bandingkan (0)");
        updateGayaTombolHeader();

        HBox boxTombolKananAtas = new HBox(10, comboTema, btnTabRiwayat, btnTabBandingkan);
        boxTombolKananAtas.setAlignment(Pos.CENTER_RIGHT);

        HBox headerBox = new HBox(16, btnLeaderboard, boxJudul, spacerHeader, boxTombolKananAtas);
        headerBox.setAlignment(Pos.CENTER_LEFT);
        headerBox.setPadding(new Insets(12, 22, 12, 22));
        headerBox.setStyle("-fx-background-color: linear-gradient(to right, rgba(15,23,42,0.88), rgba(30,27,75,0.88), rgba(29,78,216,0.88));");

        // === KIRI ATAS: KEBUTUHAN (HANYA 4 INPUT UTAMA) ===
        Label lblForm = buatJudulSection("Kebutuhan");

        TextField inputNama = new TextField();
        inputNama.setPromptText("Masukkan nama Anda...");
        inputNama.setStyle(STYLE_INPUT);

        // Budget Maksimal: ketik manual + format koma otomatis (contoh: 150,000,000)
        TextField inputBudget = new TextField("150,000,000");
        inputBudget.setPromptText("Ketik manual (contoh: 25,000,000)");
        inputBudget.setStyle(STYLE_INPUT);
        pasangFormatKomaAngka(inputBudget);

        ComboBox<String> comboTipe = new ComboBox<>();
        comboTipe.getItems().addAll(KatalogLaptop.DAFTAR_TIPE);
        comboTipe.getSelectionModel().select(0);
        comboTipe.setMaxWidth(Double.MAX_VALUE);
        comboTipe.setStyle(STYLE_INPUT);

        boxPreviewTipe = new HBox(10);
        boxPreviewTipe.setAlignment(Pos.CENTER_LEFT);
        boxPreviewTipe.setPadding(new Insets(6, 8, 6, 8));
        boxPreviewTipe.setStyle("-fx-background-color: rgba(248,250,252,0.9); -fx-border-color: #cbd5e1; -fx-border-radius: 10; -fx-background-radius: 10;");
        updatePreviewTipe("Semua Tipe");
        comboTipe.setOnAction(e -> updatePreviewTipe(comboTipe.getValue()));

        ComboBox<String> comboKebutuhan = new ComboBox<>();
        comboKebutuhan.getItems().addAll(KatalogLaptop.DAFTAR_KEBUTUHAN);
        comboKebutuhan.getSelectionModel().select(2);
        comboKebutuhan.setMaxWidth(Double.MAX_VALUE);
        comboKebutuhan.setStyle(STYLE_INPUT);

        Button btnCari = new Button("Cari Rekomendasi");
        btnCari.setMaxWidth(Double.MAX_VALUE);
        btnCari.setStyle("-fx-background-color: linear-gradient(to right, #2563eb, #4f46e5); -fx-text-fill: white; "
                + "-fx-font-weight: bold; -fx-font-size: 13; -fx-padding: 9; -fx-background-radius: 9; -fx-cursor: hand;");

        Button btnReset = new Button("Reset Filter & Data");
        btnReset.setMaxWidth(Double.MAX_VALUE);
        btnReset.setStyle("-fx-background-color: rgba(241,245,249,0.92); -fx-text-fill: #334155; -fx-font-weight: bold; "
                + "-fx-padding: 7; -fx-background-radius: 9; -fx-border-color: #cbd5e1; -fx-border-radius: 9; -fx-cursor: hand;");

        VBox isiForm = new VBox(8,
                lblForm,
                buatLabelField("Nama Pengguna"), inputNama,
                buatLabelField("Budget Maksimal (Rp)"), inputBudget,
                buatLabelField("Tipe Perangkat"), comboTipe, boxPreviewTipe,
                buatLabelField("Kebutuhan Utama"), comboKebutuhan,
                new Separator(),
                btnCari, btnReset
        );
        isiForm.setPadding(new Insets(14));
        isiForm.setStyle("-fx-background-color: transparent;");

        ScrollPane scrollFilter = new ScrollPane(isiForm);
        scrollFilter.setFitToWidth(true);
        scrollFilter.setPrefWidth(295);
        scrollFilter.setMinWidth(295);
        scrollFilter.setStyle("-fx-background: transparent; " + STYLE_GLASS_PANEL);
        scrollFilter.setEffect(buatBayanganHalus());

        // === TENGAH ATAS: HASIL REKOMENDASI + TOMBOL POP-UP FILTER KANAN ===
        Label lblHasil = buatJudulSection("Hasil Rekomendasi");
        labelStatusHasil = new Label("Isi menu Kebutuhan di kiri lalu klik Cari Rekomendasi. Gunakan tombol Filter & Urutkan di kanan atas untuk filter Prosesor, RAM, Harga, Performa, dan Preferensi.");
        labelStatusHasil.setTextFill(Color.web("#334155"));
        labelStatusHasil.setFont(Font.font("Segoe UI", 12));
        labelStatusHasil.setWrapText(true);

        VBox boxJudulHasil = new VBox(2, lblHasil, labelStatusHasil);
        HBox.setHgrow(boxJudulHasil, Priority.ALWAYS);

        btnFilterHasil = new Button("Filter & Urutkan");
        filterPopup = new FilterHasilPopup(() -> {
            updateGayaTombolFilterHasil();
            jalankanPencarianDanFilter();
        });
        updateGayaTombolFilterHasil();
        btnFilterHasil.setOnAction(e -> filterPopup.toggle(btnFilterHasil));

        HBox headerHasil = new HBox(12, boxJudulHasil, btnFilterHasil);
        headerHasil.setAlignment(Pos.CENTER_LEFT);

        containerHasil = new VBox(11);
        containerHasil.setPadding(new Insets(4, 6, 4, 2));
        containerHasil.setStyle("-fx-background-color: transparent;");

        ScrollPane scrollHasil = new ScrollPane(containerHasil);
        scrollHasil.setFitToWidth(true);
        scrollHasil.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        VBox.setVgrow(scrollHasil, Priority.ALWAYS);

        VBox panelTengah = new VBox(8, headerHasil, scrollHasil);
        panelTengah.setPadding(new Insets(15));
        panelTengah.setStyle(STYLE_GLASS_PANEL);
        panelTengah.setEffect(buatBayanganHalus());
        HBox.setHgrow(panelTengah, Priority.ALWAYS);

        HBox barisAtas = new HBox(14, scrollFilter, panelTengah);
        barisAtas.setPadding(new Insets(0, 0, 5, 0));
        barisAtas.setStyle("-fx-background-color: transparent;");

        // === BAWAH: STATISTIK & HASIL PERBANDINGAN (UKURAN DIPERKECIL) ===
        radarChart = new RadarChartView();

        containerTabelBeda = new VBox(7);
        containerTabelBeda.setPadding(new Insets(10, 12, 10, 12));
        containerTabelBeda.setStyle("-fx-background-color: rgba(255,255,255,0.88); -fx-border-color: rgba(203,213,225,0.9); "
                + "-fx-border-radius: 10; -fx-background-radius: 10;");
        HBox.setHgrow(containerTabelBeda, Priority.ALWAYS);

        scrollTabelBeda = new ScrollPane(containerTabelBeda);
        scrollTabelBeda.setFitToWidth(true);
        scrollTabelBeda.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        HBox.setHgrow(scrollTabelBeda, Priority.ALWAYS);

        HBox panelStatistik = new HBox(12, radarChart, scrollTabelBeda);
        panelStatistik.setMinHeight(205);
        panelStatistik.setPrefHeight(238);
        panelStatistik.setPadding(new Insets(10));
        panelStatistik.setAlignment(Pos.CENTER_LEFT);
        panelStatistik.setStyle(STYLE_GLASS_PANEL);
        panelStatistik.setEffect(buatBayanganHalus());

        splitKiriTengah = new SplitPane(barisAtas, panelStatistik);
        splitKiriTengah.setOrientation(Orientation.VERTICAL);
        splitKiriTengah.setDividerPositions(0.68); // Panel atas lebih dominan, statistik lebih kecil
        splitKiriTengah.setStyle("-fx-background-color: transparent; -fx-box-border: transparent; -fx-padding: 0;");

        // === VIEW LEADERBOARD ===
        leaderboardView = new LeaderboardView(
                katalog,
                this::tambahKeBandingkan,
                () -> setModeLeaderboard(false)
        );
        leaderboardView.setStyle(STYLE_GLASS_PANEL);
        leaderboardView.setVisible(false);
        leaderboardView.setManaged(false);

        StackPane areaUtama = new StackPane(splitKiriTengah, leaderboardView);
        areaUtama.setStyle("-fx-background-color: transparent;");
        HBox.setHgrow(areaUtama, Priority.ALWAYS);

        // === KANAN PENUH: BANDINGKAN LAPTOP / RIWAYAT ===
        lblJudulPanelKanan = buatJudulSection("Bandingkan Laptop");
        Region spacerPanel = new Region();
        HBox.setHgrow(spacerPanel, Priority.ALWAYS);

        Button btnTutupPanel = new Button("X");
        btnTutupPanel.setStyle("-fx-background-color: rgba(241,245,249,0.95); -fx-text-fill: #64748b; -fx-font-weight: bold; "
                + "-fx-font-size: 11.5; -fx-background-radius: 999; -fx-padding: 3 8; -fx-cursor: hand;");
        btnTutupPanel.setOnAction(e -> tutupPanelKanan());

        HBox headerPanelKanan = new HBox(8, lblJudulPanelKanan, spacerPanel, btnTutupPanel);
        headerPanelKanan.setAlignment(Pos.CENTER_LEFT);

        containerPanelKanan = new VBox(9);
        containerPanelKanan.setPadding(new Insets(4, 2, 4, 2));
        containerPanelKanan.setStyle("-fx-background-color: transparent;");

        ScrollPane scrollPanelKanan = new ScrollPane(containerPanelKanan);
        scrollPanelKanan.setFitToWidth(true);
        scrollPanelKanan.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        VBox.setVgrow(scrollPanelKanan, Priority.ALWAYS);

        btnAksiPanelKanan = new Button();
        btnAksiPanelKanan.setMaxWidth(Double.MAX_VALUE);

        panelKanan = new VBox(10, headerPanelKanan, new Separator(), scrollPanelKanan, btnAksiPanelKanan);
        panelKanan.setPrefWidth(310);
        panelKanan.setMinWidth(310);
        panelKanan.setPadding(new Insets(15));
        panelKanan.setStyle(STYLE_GLASS_PANEL);
        panelKanan.setEffect(buatBayanganHalus());

        // === EVENT HANDLER HEADER ===
        btnLeaderboard.setOnAction(e -> setModeLeaderboard(!modeLeaderboard));
        btnTabRiwayat.setOnAction(e -> togglePanelKanan("riwayat"));
        btnTabBandingkan.setOnAction(e -> togglePanelKanan("bandingkan"));

        btnAksiPanelKanan.setOnAction(e -> {
            if ("riwayat".equals(tabAktif)) {
                String dihapus = stackRiwayat.pop();
                if (dihapus == null) {
                    tampilkanAlert(Alert.AlertType.INFORMATION, "Riwayat Kosong", "Belum ada riwayat pencarian untuk dihapus.");
                } else {
                    refreshPanelKanan();
                }
            } else if ("bandingkan".equals(tabAktif)) {
                Laptop keluar = queueBandingkan.dequeue();
                if (keluar == null) {
                    tampilkanAlert(Alert.AlertType.INFORMATION, "Daftar Kosong", "Belum ada laptop di daftar perbandingan.");
                } else {
                    refreshPanelKanan();
                    refreshPanelStatistik();
                }
            }
        });

        // === EVENT HANDLER CARI & RESET ===
        btnCari.setOnAction(e -> {
            filterPopup.sembunyikan();
            String nama = inputNama.getText().trim();
            String budgetDigits = inputBudget.getText().replaceAll("[^0-9]", "");

            if (nama.isEmpty()) {
                tampilkanAlert(Alert.AlertType.ERROR, "Validasi Gagal", "Nama pengguna wajib diisi!");
                return;
            }

            if (budgetDigits.isEmpty()) {
                tampilkanAlert(Alert.AlertType.ERROR, "Validasi Gagal", "Budget maksimal wajib diisi!");
                return;
            }

            long budgetLong;
            try {
                budgetLong = Long.parseLong(budgetDigits);
            } catch (NumberFormatException ex) {
                tampilkanAlert(Alert.AlertType.ERROR, "Validasi Gagal", "Budget harus berupa angka yang valid!");
                return;
            }

            if (budgetLong > Integer.MAX_VALUE) {
                tampilkanAlert(Alert.AlertType.ERROR, "Validasi Gagal", "Budget maksimal terlalu besar (maks. Rp 2,147,483,647)!");
                return;
            }

            int budget = (int) budgetLong;
            if (budget < 3000000) {
                tampilkanAlert(Alert.AlertType.ERROR, "Validasi Gagal", "Budget minimal adalah Rp 3.000.000!");
                return;
            }

            String tipeDipilih = comboTipe.getValue();
            String kebutuhan = comboKebutuhan.getValue();

            // Simpan state pencarian utama dari panel Kebutuhan
            sudahPernahCari = true;
            lastNamaUser = nama;
            lastBudget = budget;
            lastTipeDipilih = tipeDipilih;
            lastKebutuhan = kebutuhan;

            // Perbarui daftar Merk pada Pop-up dari seluruh model yang sesuai budget & tipe
            HasilRekomendasi[] basisMerk = katalog.cariRekomendasi(
                    budget, tipeDipilih, "Semua Prosesor", kebutuhan, 0, true, false, false
            );
            filterPopup.updateDaftarMerk(basisMerk);

            String infoTipe = "Semua Tipe".equals(tipeDipilih) ? "" : " [" + tipeDipilih + "]";
            String prosesorDipilih = filterPopup.getProsesorDipilih();
            String infoCpu = "Semua Prosesor".equals(prosesorDipilih) ? "" : " [" + prosesorDipilih + "]";
            int ramMin = filterPopup.getRamMin();
            String infoRam = (ramMin == 0) ? "RAM Bebas" : ("RAM >= " + ramMin + "GB" + (filterPopup.isHitungMaxRam() ? " (Max)" : ""));
            String catatan = nama + " - " + kebutuhan + infoTipe + infoCpu + " | " + infoRam + " | <= " + KatalogLaptop.formatRupiah(budget);

            if (!stackRiwayat.push(catatan)) {
                tampilkanAlert(Alert.AlertType.WARNING, "Riwayat Penuh",
                        "Riwayat pencarian sudah penuh (maks. 5). Buka menu Riwayat lalu hapus riwayat terakhir terlebih dahulu.");
            }
            refreshPanelKanan();

            jalankanPencarianDanFilter();
        });

        btnReset.setOnAction(e -> {
            inputNama.clear();
            inputBudget.setText("150,000,000");
            comboTipe.getSelectionModel().select(0);
            updatePreviewTipe("Semua Tipe");
            comboKebutuhan.getSelectionModel().select(2);
            stackRiwayat.clear();
            queueBandingkan.clear();
            tabStatistikAktif = "Ringkasan";
            sudahPernahCari = false;
            filterPopup.resetFilter();
            filterPopup.sembunyikan();
            updateGayaTombolFilterHasil();
            containerHasil.getChildren().clear();
            labelStatusHasil.setText("Semua filter dan data telah direset.");
            refreshPanelKanan();
            refreshPanelStatistik();
        });

        refreshPanelKanan();
        refreshPanelStatistik();

        // === LAYOUT UTAMA ===
        HBox body = new HBox(14, areaUtama, panelKanan);
        body.setPadding(new Insets(12));
        body.setStyle("-fx-background-color: transparent;");
        VBox.setVgrow(body, Priority.ALWAYS);

        VBox kontenDepan = new VBox(headerBox, body);
        kontenDepan.setStyle("-fx-background-color: transparent;");

        StackPane rootStack = new StackPane(pixelBg, kontenDepan);
        rootStack.setStyle("-fx-background-color: #ffffff;");

        Scene scene = new Scene(rootStack, 1360, 840);
        stage.setTitle("Aplikasi Rekomendasi Laptop");
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.setOnHidden(e -> filterPopup.sembunyikan());
        stage.show();
    }

    private void pasangFormatKomaAngka(TextField field) {
        final boolean[] sedangFormat = {false};
        field.textProperty().addListener((obs, oldVal, newVal) -> {
            if (sedangFormat[0] || newVal == null) return;
            String digitSaja = newVal.replaceAll("[^0-9]", "");
            if (digitSaja.length() > 10) {
                digitSaja = digitSaja.substring(0, 10);
            }
            String terformat = "";
            if (!digitSaja.isEmpty()) {
                long angka = Long.parseLong(digitSaja);
                terformat = String.format(Locale.US, "%,d", angka);
            }
            if (!terformat.equals(newVal)) {
                sedangFormat[0] = true;
                field.setText(terformat);
                field.positionCaret(terformat.length());
                sedangFormat[0] = false;
            }
        });
    }

    private void jalankanPencarianDanFilter() {
        if (!sudahPernahCari) {
            return;
        }

        String prosesorDipilih = filterPopup.getProsesorDipilih();
        int ramMin = filterPopup.getRamMin();
        boolean hitungMaxRam = filterPopup.isHitungMaxRam();
        boolean prioritasRingan = filterPopup.isPrioritasRingan();
        boolean butuhOled = filterPopup.isButuhOled();

        HasilRekomendasi[] hasilDasar = katalog.cariRekomendasi(
                lastBudget, lastTipeDipilih, prosesorDipilih, lastKebutuhan,
                ramMin, hitungMaxRam, prioritasRingan, butuhOled
        );
        HasilRekomendasi[] hasilAkhir = filterPopup.terapkan(hasilDasar);

        KatalogLaptop.cetakLog("Pencarian oleh " + lastNamaUser + " (" + lastTipeDipilih + ", " + prosesorDipilih
                + ") menampilkan " + hasilAkhir.length + " model.");

        renderKartuHasil(lastNamaUser, lastTipeDipilih, prosesorDipilih,
                lastKebutuhan, ramMin, hitungMaxRam, hasilAkhir);

        if (filterPopup.adaFilterAktif()) {
            String ringkas = filterPopup.getRingkasanAktif();
            if (!ringkas.isEmpty()) {
                labelStatusHasil.setText(labelStatusHasil.getText() + "  •  " + ringkas);
            }
        }
    }

    private void updatePreviewTipe(String tipe) {
        boxPreviewTipe.getChildren().clear();
        String tipeTampil = (tipe == null || "Semua Tipe".equals(tipe)) ? "Ultrabook" : tipe;
        StackPane thumb = LaptopImageLoader.buatPreviewTipe(tipeTampil, 76, 52);

        Label lblJudul = new Label("Semua Tipe".equals(tipe) ? "Semua Kategori (" + katalog.getTotalKatalog() + " Model)" : "Kategori: " + tipe);
        lblJudul.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11.5));
        lblJudul.setTextFill(Color.web("#0f172a"));
        lblJudul.setWrapText(true);

        Label lblSub = new Label(getKeteranganSingkatTipe(tipe));
        lblSub.setFont(Font.font("Segoe UI", 10.5));
        lblSub.setTextFill(Color.web("#64748b"));
        lblSub.setWrapText(true);

        VBox teks = new VBox(2, lblJudul, lblSub);
        HBox.setHgrow(teks, Priority.ALWAYS);
        boxPreviewTipe.getChildren().addAll(thumb, teks);
    }

    private String getKeteranganSingkatTipe(String tipe) {
        if (tipe == null) return "";
        switch (tipe) {
            case "Entry-Level": return "Pelajar & kuliah harian (ASUS Vivobook, Advan, Axioo)";
            case "Ultrabook": return "Tipis, ringan, baterai awet (Zenbook, MacBook Air, Swift)";
            case "Bisnis": return "Durabilitas & keamanan tinggi (ThinkPad, OmniBook)";
            case "2-in-1": return "Layar sentuh lipat 360/detachable (Yoga, Surface Pro)";
            case "Creator": return "Layar akurat & GPU render (ProArt, MacBook Pro)";
            case "Gaming": return "GPU RTX & refresh rate tinggi (ROG, Titan, Blade)";
            case "AI Workstation": return "Memori 64-128GB & Tensor AI (DGX Spark, ThinkPad P16)";
            default: return "Menampilkan seluruh kategori dari Entry-Level s/d AI Workstation";
        }
    }

    private void setModeLeaderboard(boolean aktif) {
        if (filterPopup != null) {
            filterPopup.sembunyikan();
        }
        modeLeaderboard = aktif;
        splitKiriTengah.setVisible(!aktif);
        splitKiriTengah.setManaged(!aktif);
        leaderboardView.setVisible(aktif);
        leaderboardView.setManaged(aktif);
        if (aktif) {
            leaderboardView.refreshData();
        }
        updateGayaTombolHeader();
    }

    private void updateGayaTombolFilterHasil() {
        int jumlahAktif = (filterPopup != null) ? filterPopup.hitungFilterAktif() : 0;
        if (jumlahAktif > 0) {
            btnFilterHasil.setText("Filter & Urutkan (" + jumlahAktif + ")");
            btnFilterHasil.setStyle("-fx-background-color: linear-gradient(to right, #2563eb, #4f46e5); "
                    + "-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 12; "
                    + "-fx-padding: 7 15; -fx-background-radius: 999; -fx-cursor: hand;");
        } else {
            btnFilterHasil.setText("Filter & Urutkan");
            btnFilterHasil.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #0f172a; "
                    + "-fx-font-weight: bold; -fx-font-size: 12; -fx-padding: 7 15; "
                    + "-fx-background-radius: 999; -fx-border-color: #94a3b8; -fx-border-radius: 999; -fx-cursor: hand;");
        }
    }

    private void tambahKeBandingkan(Laptop lp) {
        if (queueBandingkan.contains(lp.getNama())) {
            tampilkanAlert(Alert.AlertType.INFORMATION, "Bandingkan Laptop",
                    "Perangkat \"" + lp.getNama() + "\" sudah ada di daftar perbandingan.");
            return;
        }
        queueBandingkan.enqueue(lp);
        tabAktif = "bandingkan";
        panelKanan.setVisible(true);
        panelKanan.setManaged(true);
        refreshPanelKanan();
        refreshPanelStatistik();
        updateGayaTombolHeader();
    }

    private void togglePanelKanan(String tab) {
        if (tab.equals(tabAktif)) {
            tutupPanelKanan();
        } else {
            tabAktif = tab;
            panelKanan.setVisible(true);
            panelKanan.setManaged(true);
            refreshPanelKanan();
            updateGayaTombolHeader();
        }
    }

    private void tutupPanelKanan() {
        tabAktif = "";
        panelKanan.setVisible(false);
        panelKanan.setManaged(false);
        updateGayaTombolHeader();
    }

    private void updateGayaTombolHeader() {
        String gayaDefault = "-fx-background-color: rgba(255,255,255,0.12); -fx-text-fill: white; "
                + "-fx-font-weight: bold; -fx-padding: 8 16; -fx-background-radius: 999; "
                + "-fx-border-color: rgba(255,255,255,0.28); -fx-border-radius: 999; -fx-cursor: hand;";
        String gayaAktif = "-fx-background-color: white; -fx-text-fill: #1e1b4b; "
                + "-fx-font-weight: bold; -fx-padding: 8 16; -fx-background-radius: 999; "
                + "-fx-border-color: white; -fx-border-radius: 999; -fx-cursor: hand;";

        String gayaLeaderboardDefault = "-fx-background-color: rgba(250,204,21,0.18); -fx-text-fill: #fde047; "
                + "-fx-font-weight: bold; -fx-padding: 8 16; -fx-background-radius: 999; "
                + "-fx-border-color: rgba(250,204,21,0.65); -fx-border-radius: 999; -fx-cursor: hand;";
        String gayaLeaderboardAktif = "-fx-background-color: #facc15; -fx-text-fill: #0f172a; "
                + "-fx-font-weight: extra-bold; -fx-padding: 8 16; -fx-background-radius: 999; "
                + "-fx-border-color: #facc15; -fx-border-radius: 999; -fx-cursor: hand;";

        btnLeaderboard.setStyle(modeLeaderboard ? gayaLeaderboardAktif : gayaLeaderboardDefault);
        btnTabRiwayat.setStyle("riwayat".equals(tabAktif) ? gayaAktif : gayaDefault);
        btnTabBandingkan.setStyle("bandingkan".equals(tabAktif) ? gayaAktif : gayaDefault);
    }

    private void renderKartuHasil(String namaUser, String tipeDipilih, String prosesorDipilih,
                                  String kebutuhan, int ramMin, boolean hitungMaxRam,
                                  HasilRekomendasi[] hasil) {
        containerHasil.getChildren().clear();

        String teksRam = (ramMin == 0) ? "RAM Bebas" : ("Min RAM " + ramMin + " GB" + (hitungMaxRam ? " (Max)" : " (Bawaan)"));

        if (hasil.length == 0) {
            labelStatusHasil.setText("Tidak ada perangkat yang cocok untuk " + namaUser + " (" + tipeDipilih
                    + " | " + prosesorDipilih + " | " + teksRam
                    + "). Coba naikkan budget di menu Kebutuhan atau longgarkan filter pada tombol Filter & Urutkan.");
            return;
        }

        labelStatusHasil.setText("Menampilkan " + hasil.length + " rekomendasi untuk " + namaUser
                + "  •  " + tipeDipilih + "  •  " + prosesorDipilih + "  •  " + teksRam);

        for (HasilRekomendasi item : hasil) {
            Laptop lp = item.getLaptop();
            String kelasHarga = KatalogLaptop.klasifikasiHarga(lp.getHarga());

            StackPane thumbLaptop = LaptopImageLoader.buatThumbnailLaptop(lp, 128, 94);

            Label lblNama = new Label(lp.getNama());
            lblNama.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 14.5));
            lblNama.setTextFill(Color.web("#0f172a"));
            lblNama.setWrapText(true);

            Label badgeSkor = new Label(item.getSkor() + "% Cocok");
            badgeSkor.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11.5));
            badgeSkor.setTextFill(Color.web("#1d4ed8"));
            badgeSkor.setPadding(new Insets(3, 10, 3, 10));
            badgeSkor.setStyle("-fx-background-color: #dbeafe; -fx-background-radius: 999;");

            Region spacerAtas = new Region();
            HBox.setHgrow(spacerAtas, Priority.ALWAYS);
            HBox barisNama = new HBox(10, lblNama, spacerAtas, badgeSkor);
            barisNama.setAlignment(Pos.CENTER_LEFT);

            FlowPane boxBadge = new FlowPane(6, 4);
            boxBadge.getChildren().add(buatPillBadge(lp.getTipe(), "#e0e7ff", "#3730a3"));

            String labelCpuBadge = lp.getArsitekturCpu() + " • " + lp.getMerkProsesor();
            if ("NVIDIA".equalsIgnoreCase(lp.getMerkProsesor())) {
                boxBadge.getChildren().add(buatPillBadge(labelCpuBadge, "#dcfce7", "#15803d"));
            } else if (lp.isArm()) {
                boxBadge.getChildren().add(buatPillBadge(labelCpuBadge, "#fce7f3", "#9d174d"));
            } else {
                boxBadge.getChildren().add(buatPillBadge(labelCpuBadge, "#e0f2fe", "#0369a1"));
            }

            boxBadge.getChildren().add(buatPillBadge(kelasHarga,
                    "Ultra-Flagship".equals(kelasHarga) ? "#fef3c7" : "#f1f5f9",
                    "Ultra-Flagship".equals(kelasHarga) ? "#92400e" : "#334155"));

            if (lp.isLayarOled()) {
                boxBadge.getChildren().add(buatPillBadge("Layar OLED", "#f3e8ff", "#6b21a8"));
            }
            if (lp.getRamMax() >= 128) {
                boxBadge.getChildren().add(buatPillBadge("Support s/d 128 GB RAM", "#ccfbf1", "#115e59"));
            } else if (lp.isRamUpgradeable()) {
                boxBadge.getChildren().add(buatPillBadge("Upgrade RAM s/d " + lp.getRamMax() + " GB", "#f1f5f9", "#334155"));
            }

            GridPane specGrid = new GridPane();
            specGrid.setHgap(12);
            specGrid.setVgap(4);
            specGrid.setPadding(new Insets(6, 10, 6, 10));
            specGrid.setStyle("-fx-background-color: rgba(248,250,252,0.92); -fx-background-radius: 8; -fx-border-color: #e2e8f0; -fx-border-radius: 8;");

            ColumnConstraints sc1 = new ColumnConstraints();
            sc1.setPercentWidth(50);
            ColumnConstraints sc2 = new ColumnConstraints();
            sc2.setPercentWidth(50);
            specGrid.getColumnConstraints().addAll(sc1, sc2);

            specGrid.add(buatBarisSpec("Prosesor (" + lp.getArsitekturCpu() + ")", lp.getProsesor()), 0, 0);
            specGrid.add(buatBarisSpec("Grafis (GPU) & Bobot", lp.getGpu() + "  |  " + lp.getBobot() + " kg"), 1, 0);
            specGrid.add(buatBarisSpec("RAM (Tipe / Max / Slot)",
                    lp.getRam() + " GB " + lp.getRamTipe() + "  •  Max " + lp.getRamMax() + " GB  •  " + lp.getRamSlot()), 0, 1);
            specGrid.add(buatBarisSpec("SSD (Tipe / Max / Slot)",
                    KatalogLaptop.formatKapasitas(lp.getSsd()) + " " + lp.getSsdTipe()
                            + "  •  Max " + KatalogLaptop.formatKapasitas(lp.getSsdMax()) + "  •  " + lp.getSsdSlot()), 1, 1);

            Label lblHarga = new Label(KatalogLaptop.formatRupiah(lp.getHarga()));
            lblHarga.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 15));
            lblHarga.setTextFill(Color.web("#0f766e"));

            Button btnBanding = new Button("+ Bandingkan");
            btnBanding.setStyle("-fx-background-color: #0f172a; -fx-text-fill: white; -fx-font-weight: bold; "
                    + "-fx-padding: 6 14; -fx-background-radius: 8; -fx-cursor: hand;");
            btnBanding.setOnAction(ev -> tambahKeBandingkan(lp));

            Region spacerFooter = new Region();
            HBox.setHgrow(spacerFooter, Priority.ALWAYS);
            HBox footerKartu = new HBox(10, lblHarga, spacerFooter, btnBanding);
            footerKartu.setAlignment(Pos.CENTER_LEFT);
            footerKartu.setPadding(new Insets(3, 0, 0, 0));

            VBox kolomInfo = new VBox(6, barisNama, boxBadge, specGrid, footerKartu);
            HBox.setHgrow(kolomInfo, Priority.ALWAYS);

            String warnaAksen;
            if ("NVIDIA".equalsIgnoreCase(lp.getMerkProsesor())) {
                warnaAksen = "#16a34a";
            } else if (lp.isArm()) {
                warnaAksen = "#db2777";
            } else if ("Ultra-Flagship".equals(kelasHarga)) {
                warnaAksen = "#d97706";
            } else {
                warnaAksen = "#2563eb";
            }

            HBox kartu = new HBox(12, thumbLaptop, kolomInfo);
            kartu.setAlignment(Pos.TOP_LEFT);
            kartu.setPadding(new Insets(12));
            kartu.setStyle("-fx-background-color: rgba(255,255,255,0.92); -fx-border-color: #e2e8f0 #e2e8f0 #e2e8f0 " + warnaAksen
                    + "; -fx-border-width: 1 1 1 4; -fx-border-radius: 10; -fx-background-radius: 10;");
            containerHasil.getChildren().add(kartu);
        }
    }

    private VBox buatBarisSpec(String judul, String isi) {
        Label lJudul = new Label(judul);
        lJudul.setFont(Font.font("Segoe UI", FontWeight.BOLD, 10.5));
        lJudul.setTextFill(Color.web("#64748b"));

        Label lIsi = new Label(isi);
        lIsi.setFont(Font.font("Segoe UI", 11.4));
        lIsi.setTextFill(Color.web("#1e293b"));
        lIsi.setWrapText(true);

        return new VBox(1, lJudul, lIsi);
    }

    private Label buatPillBadge(String teks, String bgHex, String textHex) {
        Label pill = new Label(teks);
        pill.setFont(Font.font("Segoe UI", FontWeight.BOLD, 10.5));
        pill.setTextFill(Color.web(textHex));
        pill.setPadding(new Insets(2, 8, 2, 8));
        pill.setStyle("-fx-background-color: " + bgHex + "; -fx-background-radius: 999;");
        return pill;
    }

    private void refreshPanelKanan() {
        btnTabRiwayat.setText("Riwayat (" + stackRiwayat.currentSize() + ")");
        btnTabBandingkan.setText("Bandingkan (" + queueBandingkan.getCount() + ")");

        containerPanelKanan.getChildren().clear();

        if ("riwayat".equals(tabAktif)) {
            lblJudulPanelKanan.setText("Riwayat Pencarian");
            btnAksiPanelKanan.setText("Hapus Riwayat Terakhir");
            btnAksiPanelKanan.setStyle("-fx-background-color: #ef4444; -fx-text-fill: white; -fx-font-weight: bold; "
                    + "-fx-padding: 9; -fx-background-radius: 9; -fx-cursor: hand;");

            if (stackRiwayat.isEmpty()) {
                Label kosong = new Label("Belum ada riwayat pencarian.");
                kosong.setTextFill(Color.web("#475569"));
                containerPanelKanan.getChildren().add(kosong);
                return;
            }

            String[] isi = stackRiwayat.getAllTopToBottom();
            for (int i = 0; i < isi.length; i++) {
                String labelUrutan = (i == 0) ? "Terbaru" : "Riwayat #" + (isi.length - i);
                Label lblTag = new Label(labelUrutan);
                lblTag.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11));
                lblTag.setTextFill(i == 0 ? Color.web("#2563eb") : Color.web("#64748b"));

                Label lblIsi = new Label(isi[i]);
                lblIsi.setWrapText(true);
                lblIsi.setFont(Font.font("Segoe UI", 12));
                lblIsi.setTextFill(Color.web("#1e293b"));

                VBox kartu = new VBox(3, lblTag, lblIsi);
                kartu.setPadding(new Insets(10));
                kartu.setStyle("-fx-background-color: rgba(255,255,255,0.92); -fx-border-color: " + (i == 0 ? "#2563eb" : "#cbd5e1")
                        + "; -fx-border-width: 1 1 1 4; -fx-border-radius: 8; -fx-background-radius: 8;");
                containerPanelKanan.getChildren().add(kartu);
            }

        } else if ("bandingkan".equals(tabAktif)) {
            lblJudulPanelKanan.setText("Bandingkan Laptop (" + queueBandingkan.getCount() + ")");
            btnAksiPanelKanan.setText("Hapus Daftar Pertama");
            btnAksiPanelKanan.setStyle("-fx-background-color: #f59e0b; -fx-text-fill: white; -fx-font-weight: bold; "
                    + "-fx-padding: 9; -fx-background-radius: 9; -fx-cursor: hand;");

            if (queueBandingkan.isEmpty()) {
                Label kosong = new Label("Belum ada perangkat yang dibandingkan.\nKlik \"+ Bandingkan\" pada sebanyak mungkin laptop untuk melihat grafik radar & perbandingan lengkap.");
                kosong.setTextFill(Color.web("#475569"));
                kosong.setWrapText(true);
                containerPanelKanan.getChildren().add(kosong);
                return;
            }

            Laptop[] isi = queueBandingkan.getAllFrontToRear();

            int i = 0;
            do {
                Laptop lp = isi[i];
                Color warnaSeri = RadarChartView.getWarnaSeri(i);
                String hexWarna = toHex(warnaSeri);

                StackPane thumbKecil = LaptopImageLoader.buatThumbnailLaptop(lp, 68, 48);

                Label lblNomor = new Label("Pilihan #" + (i + 1) + " • " + lp.getTipe());
                lblNomor.setFont(Font.font("Segoe UI", FontWeight.BOLD, 10.5));
                lblNomor.setTextFill(warnaSeri);

                Label lblNama = new Label(lp.getNama());
                lblNama.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12.5));
                lblNama.setTextFill(Color.web("#0f172a"));
                lblNama.setWrapText(true);

                VBox boxJudulKanan = new VBox(2, lblNomor, lblNama);
                HBox.setHgrow(boxJudulKanan, Priority.ALWAYS);

                HBox barisAtasKartu = new HBox(8, thumbKecil, boxJudulKanan);
                barisAtasKartu.setAlignment(Pos.CENTER_LEFT);

                Label lblDetail = new Label(
                        "CPU: " + lp.getProsesor() + "\n"
                                + "RAM: " + lp.getRam() + "GB " + lp.getRamTipe() + " (Max " + lp.getRamMax() + "GB)\n"
                                + "SSD: " + KatalogLaptop.formatKapasitas(lp.getSsd()) + " " + lp.getSsdTipe() + "\n"
                                + "GPU: " + lp.getGpu() + " | " + lp.getBobot() + " kg"
                );
                lblDetail.setFont(Font.font("Segoe UI", 10.8));
                lblDetail.setTextFill(Color.web("#475569"));
                lblDetail.setWrapText(true);

                Label lblHarga = new Label(KatalogLaptop.formatRupiah(lp.getHarga()));
                lblHarga.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 12.5));
                lblHarga.setTextFill(Color.web("#0f766e"));

                VBox kartu = new VBox(5, barisAtasKartu, lblDetail, lblHarga);
                kartu.setPadding(new Insets(10));
                kartu.setStyle("-fx-background-color: rgba(255,255,255,0.92); -fx-border-color: #e2e8f0 #e2e8f0 #e2e8f0 " + hexWarna
                        + "; -fx-border-width: 1 1 1 4; -fx-border-radius: 8; -fx-background-radius: 8;");
                containerPanelKanan.getChildren().add(kartu);

                i++;
            } while (i < isi.length);
        }
    }

    private void refreshPanelStatistik() {
        Laptop[] isi = queueBandingkan.getAllFrontToRear();
        radarChart.updateData(isi);
        containerTabelBeda.getChildren().clear();

        scrollTabelBeda.setFitToWidth(isi.length <= 3);

        Label lblHeader = new Label("STATISTIK & BENCHMARK" + (isi.length >= 2 ? " (" + isi.length + " LAPTOP)" : ""));
        lblHeader.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 13));
        lblHeader.setTextFill(Color.web("#0f172a"));

        Region sp = new Region();
        HBox.setHgrow(sp, Priority.ALWAYS);

        HBox boxTabStat = new HBox(5);
        boxTabStat.setAlignment(Pos.CENTER_RIGHT);
        for (String tab : TAB_STATISTIK) {
            Button btn = new Button(tab);
            boolean aktif = tab.equals(tabStatistikAktif);
            if (aktif) {
                btn.setStyle("-fx-background-color: #2563eb; -fx-text-fill: white; -fx-font-weight: bold; "
                        + "-fx-font-size: 10.5; -fx-padding: 3 9; -fx-background-radius: 999; -fx-cursor: hand;");
            } else {
                btn.setStyle("-fx-background-color: #f1f5f9; -fx-text-fill: #334155; -fx-font-weight: semi-bold; "
                        + "-fx-font-size: 10.5; -fx-padding: 3 9; -fx-background-radius: 999; "
                        + "-fx-border-color: #cbd5e1; -fx-border-radius: 999; -fx-cursor: hand;");
            }
            btn.setOnAction(e -> {
                tabStatistikAktif = tab;
                refreshPanelStatistik();
            });
            boxTabStat.getChildren().add(btn);
        }

        HBox barisHeaderStat = new HBox(8, lblHeader, sp, boxTabStat);
        barisHeaderStat.setAlignment(Pos.CENTER_LEFT);
        containerTabelBeda.getChildren().add(barisHeaderStat);

        if (isi.length == 0) {
            Label kosong = new Label("Belum ada data perbandingan. Klik \"+ Bandingkan\" pada 2 atau lebih laptop untuk melihat grafik radar & 22 benchmark.");
            kosong.setTextFill(Color.web("#64748b"));
            kosong.setFont(Font.font("Segoe UI", 11.5));
            kosong.setWrapText(true);
            containerTabelBeda.getChildren().add(kosong);
            return;
        }

        if (isi.length == 1) {
            Laptop lp = isi[0];
            Label info = new Label("Tambahkan 1 atau lebih perangkat lagi untuk perbandingan multi-laptop (" + lp.getNama() + "):");
            info.setTextFill(Color.web("#1d4ed8"));
            info.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 11.2));
            info.setWrapText(true);

            StringBuilder sb = new StringBuilder();
            if ("Ringkasan".equals(tabStatistikAktif)) {
                sb.append("CPU: ").append(lp.getProsesor()).append(" [").append(lp.getArsitekturCpu()).append("]")
                        .append("  |  RAM: ").append(lp.getRam()).append("GB (Max ").append(lp.getRamMax()).append("GB)\n")
                        .append("SSD: ").append(KatalogLaptop.formatKapasitas(lp.getSsd())).append(" ").append(lp.getSsdTipe())
                        .append("  |  GPU: ").append(lp.getGpu()).append("\n")
                        .append("Cinebench R23: ").append(BenchmarkSuite.formatSkorTool(BenchmarkSuite.hitungSkorTool(lp, "Cinebench R23"), "Cinebench R23"))
                        .append("  |  3DMark Time Spy: ").append(BenchmarkSuite.formatSkorTool(BenchmarkSuite.hitungSkorTool(lp, "3DMark Time Spy"), "3DMark Time Spy"));
            } else {
                String[] tools = getToolsDariTabStatistik(tabStatistikAktif);
                for (String t : tools) {
                    int val = BenchmarkSuite.hitungSkorTool(lp, t);
                    sb.append(t).append(": ").append(BenchmarkSuite.formatSkorTool(val, t)).append("\n");
                }
            }

            Label ringkas = new Label(sb.toString().trim());
            ringkas.setTextFill(Color.web("#1e293b"));
            ringkas.setFont(Font.font("Segoe UI", 11.2));
            ringkas.setWrapText(true);

            containerTabelBeda.getChildren().addAll(info, ringkas);
            return;
        }

        int n = isi.length;
        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(5);

        ColumnConstraints colLabel = new ColumnConstraints();
        colLabel.setMinWidth(120);
        colLabel.setPrefWidth(130);
        grid.getColumnConstraints().add(colLabel);

        for (int i = 0; i < n; i++) {
            ColumnConstraints colLp = new ColumnConstraints();
            if (n <= 3) {
                colLp.setHgrow(Priority.ALWAYS);
                colLp.setMinWidth(135);
            } else {
                colLp.setMinWidth(165);
                colLp.setPrefWidth(175);
            }
            grid.getColumnConstraints().add(colLp);
        }

        ColumnConstraints colMargin = new ColumnConstraints();
        colMargin.setMinWidth(108);
        colMargin.setPrefWidth(116);
        grid.getColumnConstraints().add(colMargin);

        tambahHeaderTabel(grid, 0, "Ringkasan".equals(tabStatistikAktif) ? "Spesifikasi" : "Benchmark Tool", "#475569", Pos.CENTER_LEFT);
        for (int i = 0; i < n; i++) {
            String hex = toHex(RadarChartView.getWarnaSeri(i));
            tambahHeaderTabel(grid, i + 1, "#" + (i + 1) + " " + potongTeks(isi[i].getNama(), 20), hex, Pos.CENTER_LEFT);
        }
        tambahHeaderTabel(grid, n + 1, "Unggul / Margin", "#475569", Pos.CENTER_RIGHT);

        int row = 1;

        if ("Ringkasan".equals(tabStatistikAktif)) {
            String[] valCpu = new String[n];
            int[] numCpu = new int[n];
            for (int i = 0; i < n; i++) {
                valCpu[i] = isi[i].getProsesor() + " (" + isi[i].getArsitekturCpu() + ")";
                numCpu[i] = isi[i].getSkorProsesor();
            }
            tambahBarisMulti(grid, row++, "Prosesor & Ars.", valCpu, numCpu, true, "pts");

            String[] valRam = new String[n];
            int[] numRam = new int[n];
            for (int i = 0; i < n; i++) {
                valRam[i] = isi[i].getRam() + "GB " + isi[i].getRamTipe() + " (Max " + isi[i].getRamMax() + "GB)";
                numRam[i] = isi[i].getRamMax();
            }
            tambahBarisMulti(grid, row++, "RAM & Max", valRam, numRam, true, "GB");

            String[] valSsd = new String[n];
            int[] numSsd = new int[n];
            for (int i = 0; i < n; i++) {
                valSsd[i] = KatalogLaptop.formatKapasitas(isi[i].getSsd()) + " " + isi[i].getSsdTipe() + " (" + isi[i].getSsdSlot() + ")";
                numSsd[i] = isi[i].getSsd();
            }
            tambahBarisMulti(grid, row++, "SSD & Slot", valSsd, numSsd, true, "GB");

            String[] valGpu = new String[n];
            int[] numGpu = new int[n];
            for (int i = 0; i < n; i++) {
                valGpu[i] = isi[i].getGpu();
                numGpu[i] = isi[i].getSkorGrafis();
            }
            tambahBarisMulti(grid, row++, "Grafis (GPU)", valGpu, numGpu, true, "pts");

            String[] valHarga = new String[n];
            int[] numHarga = new int[n];
            for (int i = 0; i < n; i++) {
                valHarga[i] = KatalogLaptop.formatRupiah(isi[i].getHarga());
                numHarga[i] = isi[i].getHarga();
            }
            tambahBarisMulti(grid, row++, "Harga", valHarga, numHarga, false, "jt");

            String[] valSkor = new String[n];
            int[] numSkor = new int[n];
            for (int i = 0; i < n; i++) {
                valSkor[i] = isi[i].getSkorTotalStatistik() + " / 100 (" + isi[i].getBobot() + " kg)";
                numSkor[i] = isi[i].getSkorTotalStatistik();
            }
            tambahBarisMulti(grid, row++, "Skor Statistik", valSkor, numSkor, true, "x");
        } else {
            String[] tools = getToolsDariTabStatistik(tabStatistikAktif);
            for (String tool : tools) {
                String[] vals = new String[n];
                int[] nums = new int[n];
                for (int i = 0; i < n; i++) {
                    nums[i] = BenchmarkSuite.hitungSkorTool(isi[i], tool);
                    vals[i] = BenchmarkSuite.formatSkorTool(nums[i], tool);
                }
                tambahBarisMulti(grid, row++, tool, vals, nums, true, "x");
            }
        }

        containerTabelBeda.getChildren().add(grid);
    }

    private void tambahBarisMulti(GridPane grid, int row, String namaFakta, String[] teksNilai,
                                  int[] angkaNilai, boolean lebihTinggiLebihBaik, String modeMargin) {
        int n = teksNilai.length;
        int idxTerbaik = 0;
        int nilaiTerbaik = angkaNilai[0];
        int nilaiTerendah = angkaNilai[0];
        int nilaiTertinggi = angkaNilai[0];

        for (int i = 1; i < n; i++) {
            if (angkaNilai[i] < nilaiTerendah) nilaiTerendah = angkaNilai[i];
            if (angkaNilai[i] > nilaiTertinggi) nilaiTertinggi = angkaNilai[i];
            if (lebihTinggiLebihBaik ? (angkaNilai[i] > nilaiTerbaik) : (angkaNilai[i] < nilaiTerbaik)) {
                nilaiTerbaik = angkaNilai[i];
                idxTerbaik = i;
            }
        }

        boolean semuaSama = (nilaiTertinggi == nilaiTerendah);
        String bgBaris = (row % 2 == 0) ? "rgba(248,250,252,0.9)" : "rgba(255,255,255,0.8)";

        Label lblFakta = new Label(namaFakta);
        lblFakta.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 10.8));
        lblFakta.setTextFill(Color.web("#475569"));
        lblFakta.setWrapText(true);
        lblFakta.setPadding(new Insets(3, 5, 3, 4));
        lblFakta.setMaxWidth(Double.MAX_VALUE);
        lblFakta.setStyle("-fx-background-color: " + bgBaris + "; -fx-background-radius: 5;");
        grid.add(lblFakta, 0, row);

        for (int i = 0; i < n; i++) {
            boolean unggul = !semuaSama && (angkaNilai[i] == nilaiTerbaik);
            Label lbl = new Label(teksNilai[i]);
            lbl.setFont(Font.font("Segoe UI", unggul ? FontWeight.BOLD : FontWeight.NORMAL, 10.8));
            lbl.setTextFill(unggul ? Color.web("#0f172a") : Color.web("#475569"));
            lbl.setWrapText(true);
            lbl.setPadding(new Insets(3, 7, 3, 7));
            lbl.setMaxWidth(Double.MAX_VALUE);
            lbl.setStyle("-fx-background-color: " + (unggul ? "#eff6ff" : bgBaris)
                    + "; -fx-background-radius: 5;"
                    + (unggul ? " -fx-border-color: #bfdbfe; -fx-border-radius: 5;" : ""));
            grid.add(lbl, i + 1, row);
        }

        String teksBadge;
        if (semuaSama) {
            teksBadge = "Seimbang";
        } else if ("jt".equals(modeMargin)) {
            double selisihJt = (nilaiTertinggi - nilaiTerendah) / 1_000_000.0;
            teksBadge = "#" + (idxTerbaik + 1) + String.format(Locale.US, " (-%.1f jt)", selisihJt);
        } else if ("x".equals(modeMargin)) {
            double rasio = (double) nilaiTertinggi / Math.max(1, nilaiTerendah);
            teksBadge = "#" + (idxTerbaik + 1) + String.format(Locale.US, " (%.2fx)", rasio);
        } else {
            int selisih = nilaiTertinggi - nilaiTerendah;
            teksBadge = "#" + (idxTerbaik + 1) + " (+" + selisih + " " + modeMargin + ")";
        }

        Color warnaPemenang = RadarChartView.getWarnaSeri(idxTerbaik);
        Label badgeMargin = new Label(teksBadge);
        badgeMargin.setFont(Font.font("Segoe UI", FontWeight.BOLD, 10));
        badgeMargin.setTextFill(semuaSama ? Color.web("#475569") : Color.WHITE);
        badgeMargin.setPadding(new Insets(2, 8, 2, 8));
        badgeMargin.setStyle("-fx-background-color: " + (semuaSama ? "#e2e8f0" : toHex(warnaPemenang))
                + "; -fx-background-radius: 999;");

        HBox boxMargin = new HBox(badgeMargin);
        boxMargin.setAlignment(Pos.CENTER_RIGHT);
        boxMargin.setPadding(new Insets(1, 2, 1, 2));
        grid.add(boxMargin, n + 1, row);
    }

    private String[] getToolsDariTabStatistik(String tab) {
        switch (tab) {
            case "CPU (8)": return BenchmarkSuite.TOOLS_CPU;
            case "GPU (8)": return BenchmarkSuite.TOOLS_GPU;
            case "Storage (3)": return BenchmarkSuite.TOOLS_STORAGE;
            case "RAM (3)": return BenchmarkSuite.TOOLS_RAM;
            default: return new String[0];
        }
    }

    private void tambahHeaderTabel(GridPane grid, int col, String teks, String hexWarna, Pos align) {
        Label lbl = new Label(teks);
        lbl.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11));
        lbl.setTextFill(Color.web(hexWarna));
        lbl.setWrapText(true);
        HBox box = new HBox(lbl);
        box.setAlignment(align);
        box.setPadding(new Insets(0, 4, 4, 4));
        box.setStyle("-fx-border-color: transparent transparent #cbd5e1 transparent; -fx-border-width: 0 0 1.2 0;");
        grid.add(box, col, 0);
    }

    private DropShadow buatBayanganHalus() {
        DropShadow shadow = new DropShadow();
        shadow.setRadius(14);
        shadow.setOffsetY(3);
        shadow.setColor(Color.rgb(15, 23, 42, 0.10));
        return shadow;
    }

    private Label buatLabelField(String teks) {
        Label lbl = new Label(teks);
        lbl.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 11.5));
        lbl.setTextFill(Color.web("#1e293b"));
        return lbl;
    }

    private String potongTeks(String teks, int maks) {
        return (teks.length() > maks) ? teks.substring(0, maks - 2) + ".." : teks;
    }

    private String toHex(Color c) {
        return String.format("#%02x%02x%02x",
                (int) (c.getRed() * 255),
                (int) (c.getGreen() * 255),
                (int) (c.getBlue() * 255));
    }

    private Label buatJudulSection(String teks) {
        Label lbl = new Label(teks);
        lbl.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 15));
        lbl.setTextFill(Color.web("#0f172a"));
        return lbl;
    }

    private void tampilkanAlert(Alert.AlertType tipe, String judul, String isi) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(isi);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}