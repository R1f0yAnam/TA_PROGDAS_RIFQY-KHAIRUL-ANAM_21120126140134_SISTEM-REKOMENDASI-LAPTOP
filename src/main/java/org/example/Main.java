package org.example;

import java.util.Locale;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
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
                    + "-fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 5 10; -fx-font-size: 12;";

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

    // Panel Bawah (Statistik & Hasil Benchmark — Tema Putih Transparan)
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
        headerBox.setPadding(new Insets(13, 22, 13, 22));
        headerBox.setStyle("-fx-background-color: linear-gradient(to right, rgba(15,23,42,0.88), rgba(30,27,75,0.88), rgba(29,78,216,0.88));");

        // === KIRI ATAS: FILTER KEBUTUHAN ===
        Label lblForm = buatJudulSection("Filter Kebutuhan");

        TextField inputNama = new TextField();
        inputNama.setPromptText("Masukkan nama Anda...");
        inputNama.setStyle(STYLE_INPUT);

        TextField inputBudget = new TextField("150000000");
        inputBudget.setPromptText("Contoh: 25000000 atau 150000000");
        inputBudget.setStyle(STYLE_INPUT);

        HBox boxQuickBudget = new HBox(6,
                buatChipBudget("20 jt", "20000000", inputBudget),
                buatChipBudget("50 jt", "50000000", inputBudget),
                buatChipBudget("95 jt", "95000000", inputBudget),
                buatChipBudget("150 jt", "150000000", inputBudget)
        );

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

        ComboBox<String> comboProsesor = new ComboBox<>();
        comboProsesor.getItems().addAll(KatalogLaptop.DAFTAR_PROSESOR);
        comboProsesor.getSelectionModel().select(0);
        comboProsesor.setMaxWidth(Double.MAX_VALUE);
        comboProsesor.setStyle(STYLE_INPUT);

        ComboBox<String> comboKebutuhan = new ComboBox<>();
        comboKebutuhan.getItems().addAll(KatalogLaptop.DAFTAR_KEBUTUHAN);
        comboKebutuhan.getSelectionModel().select(2);
        comboKebutuhan.setMaxWidth(Double.MAX_VALUE);
        comboKebutuhan.setStyle(STYLE_INPUT);

        ComboBox<String> comboRam = new ComboBox<>();
        comboRam.getItems().addAll(KatalogLaptop.OPSI_RAM_PRESET);
        comboRam.setEditable(true);
        comboRam.setValue("Bebas");
        comboRam.getEditor().setPromptText("Pilih atau ketik (misal: 48, 128)");
        comboRam.setMaxWidth(Double.MAX_VALUE);
        comboRam.setStyle("-fx-background-color: rgba(255,255,255,0.92); -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-background-radius: 8;");

        // Opsi Mode RAM (Font Hitam)
        ToggleGroup groupModeRam = new ToggleGroup();
        RadioButton rbRamBawaan = new RadioButton("RAM Bawaan");
        rbRamBawaan.setToggleGroup(groupModeRam);
        rbRamBawaan.setUserData(false);
        rbRamBawaan.setTextFill(Color.BLACK);
        rbRamBawaan.setStyle("-fx-text-fill: #000000;");

        RadioButton rbRamUpgrade = new RadioButton("Termasuk Max Upgrade");
        rbRamUpgrade.setToggleGroup(groupModeRam);
        rbRamUpgrade.setUserData(true);
        rbRamUpgrade.setSelected(true);
        rbRamUpgrade.setTextFill(Color.BLACK);
        rbRamUpgrade.setStyle("-fx-text-fill: #000000;");
        HBox boxModeRam = new HBox(10, rbRamBawaan, rbRamUpgrade);

        // Preferensi Tambahan (Font Hitam)
        Label lblPreferensi = buatLabelField("Preferensi Tambahan");
        lblPreferensi.setTextFill(Color.BLACK);
        lblPreferensi.setStyle("-fx-text-fill: #000000;");

        CheckBox cbRingan = new CheckBox("Prioritas bobot ringan (<= 1.5 kg)");
        cbRingan.setTextFill(Color.BLACK);
        cbRingan.setStyle("-fx-text-fill: #000000;");

        CheckBox cbOled = new CheckBox("Diutamakan layar OLED");
        cbOled.setTextFill(Color.BLACK);
        cbOled.setStyle("-fx-text-fill: #000000;");

        Button btnCari = new Button("Cari Rekomendasi");
        btnCari.setMaxWidth(Double.MAX_VALUE);
        btnCari.setStyle("-fx-background-color: linear-gradient(to right, #2563eb, #4f46e5); -fx-text-fill: white; "
                + "-fx-font-weight: bold; -fx-font-size: 13; -fx-padding: 9; -fx-background-radius: 9; -fx-cursor: hand;");

        Button btnReset = new Button("Reset Filter & Data");
        btnReset.setMaxWidth(Double.MAX_VALUE);
        btnReset.setStyle("-fx-background-color: rgba(241,245,249,0.92); -fx-text-fill: #334155; -fx-font-weight: bold; "
                + "-fx-padding: 7; -fx-background-radius: 9; -fx-border-color: #cbd5e1; -fx-border-radius: 9; -fx-cursor: hand;");

        VBox isiForm = new VBox(5,
                lblForm,
                buatLabelField("Nama Pengguna"), inputNama,
                buatLabelField("Budget Maksimal (Rp)"), inputBudget, boxQuickBudget,
                buatLabelField("Tipe Perangkat"), comboTipe, boxPreviewTipe,
                buatLabelField("Tipe Prosesor (Intel / AMD / ARM)"), comboProsesor,
                buatLabelField("Kebutuhan Utama"), comboKebutuhan,
                buatLabelField("Minimal RAM (Bebas s/d 128 GB)"), comboRam, boxModeRam,
                lblPreferensi, cbRingan, cbOled,
                new Separator(),
                btnCari, btnReset
        );
        isiForm.setPadding(new Insets(13));
        isiForm.setStyle("-fx-background-color: transparent;");

        ScrollPane scrollFilter = new ScrollPane(isiForm);
        scrollFilter.setFitToWidth(true);
        scrollFilter.setPrefWidth(305);
        scrollFilter.setMinWidth(305);
        scrollFilter.setStyle("-fx-background: transparent; " + STYLE_GLASS_PANEL);
        scrollFilter.setEffect(buatBayanganHalus());

        // === TENGAH ATAS: HASIL REKOMENDASI ===
        Label lblHasil = buatJudulSection("Hasil Rekomendasi");
        labelStatusHasil = new Label("Atur filter di kiri lalu klik Cari Rekomendasi, atau buka menu Leaderboard di pojok kiri atas untuk benchmark & peringkat tiap kategori.");
        labelStatusHasil.setTextFill(Color.web("#334155"));
        labelStatusHasil.setFont(Font.font("Segoe UI", 12));
        labelStatusHasil.setWrapText(true);

        containerHasil = new VBox(11);
        containerHasil.setPadding(new Insets(4, 6, 4, 2));
        containerHasil.setStyle("-fx-background-color: transparent;");

        ScrollPane scrollHasil = new ScrollPane(containerHasil);
        scrollHasil.setFitToWidth(true);
        scrollHasil.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        VBox.setVgrow(scrollHasil, Priority.ALWAYS);

        VBox panelTengah = new VBox(8, lblHasil, labelStatusHasil, scrollHasil);
        panelTengah.setPadding(new Insets(16));
        panelTengah.setStyle(STYLE_GLASS_PANEL);
        panelTengah.setEffect(buatBayanganHalus());
        HBox.setHgrow(panelTengah, Priority.ALWAYS);

        HBox barisAtas = new HBox(14, scrollFilter, panelTengah);
        barisAtas.setPadding(new Insets(0, 0, 6, 0));
        barisAtas.setStyle("-fx-background-color: transparent;");

        // === BAWAH: STATISTIK & HASIL PERBANDINGAN (TEMA PUTIH TRANSPARAN) ===
        radarChart = new RadarChartView();

        containerTabelBeda = new VBox(10);
        containerTabelBeda.setPadding(new Insets(14, 16, 14, 16));
        containerTabelBeda.setStyle("-fx-background-color: rgba(255,255,255,0.88); -fx-border-color: rgba(203,213,225,0.9); "
                + "-fx-border-radius: 12; -fx-background-radius: 12;");
        HBox.setHgrow(containerTabelBeda, Priority.ALWAYS);

        scrollTabelBeda = new ScrollPane(containerTabelBeda);
        scrollTabelBeda.setFitToWidth(true);
        scrollTabelBeda.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        HBox.setHgrow(scrollTabelBeda, Priority.ALWAYS);

        HBox panelStatistik = new HBox(14, radarChart, scrollTabelBeda);
        panelStatistik.setMinHeight(350);
        panelStatistik.setPrefHeight(395);
        panelStatistik.setPadding(new Insets(14));
        panelStatistik.setAlignment(Pos.CENTER_LEFT);
        panelStatistik.setStyle(STYLE_GLASS_PANEL);
        panelStatistik.setEffect(buatBayanganHalus());

        splitKiriTengah = new SplitPane(barisAtas, panelStatistik);
        splitKiriTengah.setOrientation(Orientation.VERTICAL);
        splitKiriTengah.setDividerPositions(0.47);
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
        panelKanan.setPrefWidth(315);
        panelKanan.setMinWidth(315);
        panelKanan.setPadding(new Insets(16));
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
            String nama = inputNama.getText().trim();
            String budgetText = inputBudget.getText().trim().replace(".", "").replace(",", "");

            if (nama.isEmpty()) {
                tampilkanAlert(Alert.AlertType.ERROR, "Validasi Gagal", "Nama pengguna wajib diisi!");
                return;
            }

            int budget;
            try {
                budget = Integer.parseInt(budgetText);
            } catch (NumberFormatException ex) {
                tampilkanAlert(Alert.AlertType.ERROR, "Validasi Gagal", "Budget harus berupa angka bulat (contoh: 150000000)!");
                return;
            }

            if (budget < 3000000) {
                tampilkanAlert(Alert.AlertType.ERROR, "Validasi Gagal", "Budget minimal adalah Rp 3.000.000!");
                return;
            }

            String ramInputRaw = comboRam.getEditor().getText().trim();
            int ramMin;
            if (ramInputRaw.isEmpty() || ramInputRaw.equalsIgnoreCase("Bebas")) {
                ramMin = 0;
            } else {
                String angkaRam = ramInputRaw.toUpperCase().replace("GB", "").trim();
                try {
                    ramMin = Integer.parseInt(angkaRam);
                } catch (NumberFormatException ex) {
                    tampilkanAlert(Alert.AlertType.ERROR, "Validasi RAM Gagal",
                            "Kapasitas RAM harus berupa \"Bebas\" atau angka (contoh: 16, 48, 64, 128)!");
                    return;
                }
                if (ramMin < 0 || ramMin > 256) {
                    tampilkanAlert(Alert.AlertType.ERROR, "Validasi RAM Gagal",
                            "Masukkan kapasitas RAM antara 0 hingga 256 GB!");
                    return;
                }
            }

            boolean hitungMaxRam = (boolean) groupModeRam.getSelectedToggle().getUserData();
            String tipeDipilih = comboTipe.getValue();
            String prosesorDipilih = comboProsesor.getValue();
            String kebutuhan = comboKebutuhan.getValue();
            boolean prioritasRingan = cbRingan.isSelected();
            boolean butuhOled = cbOled.isSelected();

            String infoTipe = "Semua Tipe".equals(tipeDipilih) ? "" : " [" + tipeDipilih + "]";
            String infoCpu = "Semua Prosesor".equals(prosesorDipilih) ? "" : " [" + prosesorDipilih + "]";
            String infoRam = (ramMin == 0) ? "RAM Bebas" : ("RAM >= " + ramMin + "GB" + (hitungMaxRam ? " (Max)" : ""));
            String catatan = nama + " - " + kebutuhan + infoTipe + infoCpu + " | " + infoRam + " | <= " + KatalogLaptop.formatRupiah(budget);

            if (!stackRiwayat.push(catatan)) {
                tampilkanAlert(Alert.AlertType.WARNING, "Riwayat Penuh",
                        "Riwayat pencarian sudah penuh (maks. 5). Buka menu Riwayat lalu hapus riwayat terakhir terlebih dahulu.");
            }
            refreshPanelKanan();

            HasilRekomendasi[] hasil = katalog.cariRekomendasi(
                    budget, tipeDipilih, prosesorDipilih, kebutuhan, ramMin, hitungMaxRam, prioritasRingan, butuhOled
            );
            KatalogLaptop.cetakLog("Pencarian oleh " + nama + " (" + tipeDipilih + ", " + prosesorDipilih + ") menemukan " + hasil.length + " model.");
            renderKartuHasil(nama, tipeDipilih, prosesorDipilih, kebutuhan, ramMin, hitungMaxRam, hasil);
        });

        btnReset.setOnAction(e -> {
            inputNama.clear();
            inputBudget.setText("150000000");
            comboTipe.getSelectionModel().select(0);
            updatePreviewTipe("Semua Tipe");
            comboProsesor.getSelectionModel().select(0);
            comboKebutuhan.getSelectionModel().select(2);
            comboRam.setValue("Bebas");
            comboRam.getEditor().setText("Bebas");
            rbRamUpgrade.setSelected(true);
            cbRingan.setSelected(false);
            cbOled.setSelected(false);
            stackRiwayat.clear();
            queueBandingkan.clear();
            tabStatistikAktif = "Ringkasan";
            containerHasil.getChildren().clear();
            labelStatusHasil.setText("Semua filter dan data telah direset.");
            refreshPanelKanan();
            refreshPanelStatistik();
        });

        refreshPanelKanan();
        refreshPanelStatistik();

        // === LAYOUT UTAMA DENGAN LAPISAN BACKGROUND PIXEL CERAH ===
        HBox body = new HBox(14, areaUtama, panelKanan);
        body.setPadding(new Insets(14));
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
        stage.show();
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

    private Button buatChipBudget(String label, String nilai, TextField targetBudget) {
        Button chip = new Button(label);
        chip.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 10.5));
        chip.setStyle("-fx-background-color: #eff6ff; -fx-text-fill: #1d4ed8; -fx-border-color: #bfdbfe; "
                + "-fx-border-radius: 999; -fx-background-radius: 999; -fx-padding: 3 9; -fx-cursor: hand;");
        chip.setOnAction(e -> targetBudget.setText(nilai));
        return chip;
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
                    + "). Coba naikkan budget atau pilih \"Semua Tipe\" / \"Semua Prosesor\".");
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
        lblHeader.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 14.5));
        lblHeader.setTextFill(Color.web("#0f172a"));

        Region sp = new Region();
        HBox.setHgrow(sp, Priority.ALWAYS);

        HBox boxTabStat = new HBox(6);
        boxTabStat.setAlignment(Pos.CENTER_RIGHT);
        for (String tab : TAB_STATISTIK) {
            Button btn = new Button(tab);
            boolean aktif = tab.equals(tabStatistikAktif);
            if (aktif) {
                btn.setStyle("-fx-background-color: #2563eb; -fx-text-fill: white; -fx-font-weight: bold; "
                        + "-fx-font-size: 11; -fx-padding: 4 11; -fx-background-radius: 999; -fx-cursor: hand;");
            } else {
                btn.setStyle("-fx-background-color: #f1f5f9; -fx-text-fill: #334155; -fx-font-weight: semi-bold; "
                        + "-fx-font-size: 11; -fx-padding: 4 11; -fx-background-radius: 999; "
                        + "-fx-border-color: #cbd5e1; -fx-border-radius: 999; -fx-cursor: hand;");
            }
            btn.setOnAction(e -> {
                tabStatistikAktif = tab;
                refreshPanelStatistik();
            });
            boxTabStat.getChildren().add(btn);
        }

        HBox barisHeaderStat = new HBox(10, lblHeader, sp, boxTabStat);
        barisHeaderStat.setAlignment(Pos.CENTER_LEFT);
        containerTabelBeda.getChildren().add(barisHeaderStat);

        if (isi.length == 0) {
            Label kosong = new Label("Belum ada data perbandingan.\nKlik \"+ Bandingkan\" pada 2 laptop atau sebanyak mungkin laptop yang ingin diadu — grafik radar dan tabel 22 benchmark (Cinebench, Geekbench, 3DMark, CrystalDiskMark, AIDA64, dll) akan tampil di sini.");
            kosong.setTextFill(Color.web("#64748b"));
            kosong.setFont(Font.font("Segoe UI", 12.5));
            kosong.setWrapText(true);
            containerTabelBeda.getChildren().add(kosong);
            return;
        }

        if (isi.length == 1) {
            Laptop lp = isi[0];
            Label info = new Label("Tambahkan 1 atau lebih perangkat lagi untuk perbandingan multi-laptop.\nRingkasan Pilihan #1 (" + lp.getNama() + "):");
            info.setTextFill(Color.web("#1d4ed8"));
            info.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 12));
            info.setWrapText(true);

            StringBuilder sb = new StringBuilder();
            if ("Ringkasan".equals(tabStatistikAktif)) {
                sb.append("Prosesor : ").append(lp.getProsesor()).append(" [").append(lp.getArsitekturCpu()).append("]\n")
                        .append("RAM      : ").append(lp.getRam()).append(" GB ").append(lp.getRamTipe()).append(" (Max ").append(lp.getRamMax()).append(" GB)\n")
                        .append("SSD      : ").append(KatalogLaptop.formatKapasitas(lp.getSsd())).append(" ").append(lp.getSsdTipe()).append("\n")
                        .append("Grafis   : ").append(lp.getGpu()).append("\n")
                        .append("Cinebench R23: ").append(BenchmarkSuite.formatSkorTool(BenchmarkSuite.hitungSkorTool(lp, "Cinebench R23"), "Cinebench R23"))
                        .append("  |  3DMark Time Spy: ").append(BenchmarkSuite.formatSkorTool(BenchmarkSuite.hitungSkorTool(lp, "3DMark Time Spy"), "3DMark Time Spy"));
            } else {
                String[] tools = getToolsDariTabStatistik(tabStatistikAktif);
                for (String t : tools) {
                    int val = BenchmarkSuite.hitungSkorTool(lp, t);
                    sb.append(t).append(" : ").append(BenchmarkSuite.formatSkorTool(val, t)).append("\n");
                }
            }

            Label ringkas = new Label(sb.toString().trim());
            ringkas.setTextFill(Color.web("#1e293b"));
            ringkas.setFont(Font.font("Segoe UI", 12));
            ringkas.setWrapText(true);

            containerTabelBeda.getChildren().addAll(info, ringkas);
            return;
        }

        int n = isi.length;
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(7);

        ColumnConstraints colLabel = new ColumnConstraints();
        colLabel.setMinWidth(135);
        colLabel.setPrefWidth(145);
        grid.getColumnConstraints().add(colLabel);

        for (int i = 0; i < n; i++) {
            ColumnConstraints colLp = new ColumnConstraints();
            if (n <= 3) {
                colLp.setHgrow(Priority.ALWAYS);
                colLp.setMinWidth(145);
            } else {
                colLp.setMinWidth(175);
                colLp.setPrefWidth(185);
            }
            grid.getColumnConstraints().add(colLp);
        }

        ColumnConstraints colMargin = new ColumnConstraints();
        colMargin.setMinWidth(115);
        colMargin.setPrefWidth(125);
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
        lblFakta.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 11.5));
        lblFakta.setTextFill(Color.web("#475569"));
        lblFakta.setWrapText(true);
        lblFakta.setPadding(new Insets(4, 6, 4, 4));
        lblFakta.setMaxWidth(Double.MAX_VALUE);
        lblFakta.setStyle("-fx-background-color: " + bgBaris + "; -fx-background-radius: 6;");
        grid.add(lblFakta, 0, row);

        for (int i = 0; i < n; i++) {
            boolean unggul = !semuaSama && (angkaNilai[i] == nilaiTerbaik);
            Label lbl = new Label(teksNilai[i]);
            lbl.setFont(Font.font("Segoe UI", unggul ? FontWeight.BOLD : FontWeight.NORMAL, 11.5));
            lbl.setTextFill(unggul ? Color.web("#0f172a") : Color.web("#475569"));
            lbl.setWrapText(true);
            lbl.setPadding(new Insets(4, 8, 4, 8));
            lbl.setMaxWidth(Double.MAX_VALUE);
            lbl.setStyle("-fx-background-color: " + (unggul ? "#eff6ff" : bgBaris)
                    + "; -fx-background-radius: 6;"
                    + (unggul ? " -fx-border-color: #bfdbfe; -fx-border-radius: 6;" : ""));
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
        badgeMargin.setFont(Font.font("Segoe UI", FontWeight.BOLD, 10.5));
        badgeMargin.setTextFill(semuaSama ? Color.web("#475569") : Color.WHITE);
        badgeMargin.setPadding(new Insets(3, 9, 3, 9));
        badgeMargin.setStyle("-fx-background-color: " + (semuaSama ? "#e2e8f0" : toHex(warnaPemenang))
                + "; -fx-background-radius: 999;");

        HBox boxMargin = new HBox(badgeMargin);
        boxMargin.setAlignment(Pos.CENTER_RIGHT);
        boxMargin.setPadding(new Insets(2, 2, 2, 2));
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
        lbl.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11.8));
        lbl.setTextFill(Color.web(hexWarna));
        lbl.setWrapText(true);
        HBox box = new HBox(lbl);
        box.setAlignment(align);
        box.setPadding(new Insets(0, 4, 6, 4));
        box.setStyle("-fx-border-color: transparent transparent #cbd5e1 transparent; -fx-border-width: 0 0 1.5 0;");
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
        lbl.setTextFill(Color.BLACK);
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