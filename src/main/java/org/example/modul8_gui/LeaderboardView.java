package org.example;

import java.util.Locale;
import java.util.function.Consumer;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class LeaderboardView extends VBox {

    private final KatalogLaptop katalog;
    private final Consumer<Laptop> onBandingkan;

    private String grupAktif = BenchmarkSuite.GRUP_PENGGUNAAN;
    private String itemAktif = KatalogLaptop.DAFTAR_KATEGORI_LEADERBOARD[0];
    private boolean modeBandingTipe = false;

    private final HBox boxTombolGrup;
    private final FlowPane boxTombolItem;
    private final ComboBox<String> comboFilterTipe;
    private final ComboBox<String> comboFilterProsesor;
    private final Button btnModeBandingTipe;
    private final Label lblDeskripsi;
    private final Label lblTotalTampil;
    private final HBox boxPodium;
    private final VBox containerDaftar;

    public LeaderboardView(KatalogLaptop katalog, Consumer<Laptop> onBandingkan, Runnable onKembali) {
        this.katalog = katalog;
        this.onBandingkan = onBandingkan;

        setSpacing(10);
        setPadding(new Insets(16));
        setStyle("-fx-background-color: white; -fx-background-radius: 14; -fx-border-color: #e2e8f0; -fx-border-radius: 14;");

        DropShadow shadow = new DropShadow();
        shadow.setRadius(14);
        shadow.setOffsetY(3);
        shadow.setColor(Color.rgb(15, 23, 42, 0.08));
        setEffect(shadow);

        // === BARIS 1: HEADER & FILTER ===
        Label lblJudul = new Label("LEADERBOARD & BENCHMARK PERANGKAT");
        lblJudul.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 17.5));
        lblJudul.setTextFill(Color.web("#0f172a"));

        lblDeskripsi = new Label();
        lblDeskripsi.setFont(Font.font("Segoe UI", 11.8));
        lblDeskripsi.setTextFill(Color.web("#64748b"));
        lblDeskripsi.setWrapText(true);

        VBox boxInfoJudul = new VBox(2, lblJudul, lblDeskripsi);

        Region spacerHeader = new Region();
        HBox.setHgrow(spacerHeader, Priority.ALWAYS);

        comboFilterTipe = new ComboBox<>();
        comboFilterTipe.getItems().addAll(KatalogLaptop.DAFTAR_TIPE);
        comboFilterTipe.getSelectionModel().select(0);
        comboFilterTipe.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-background-radius: 8; -fx-font-size: 11.5;");
        comboFilterTipe.setOnAction(e -> refreshData());

        comboFilterProsesor = new ComboBox<>();
        comboFilterProsesor.getItems().addAll(KatalogLaptop.DAFTAR_PROSESOR);
        comboFilterProsesor.getSelectionModel().select(0);
        comboFilterProsesor.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-background-radius: 8; -fx-font-size: 11.5;");
        comboFilterProsesor.setOnAction(e -> refreshData());

        btnModeBandingTipe = new Button("Bandingkan Juara Tiap Kategori");
        btnModeBandingTipe.setOnAction(e -> {
            modeBandingTipe = !modeBandingTipe;
            comboFilterTipe.setDisable(modeBandingTipe);
            updateGayaTombolMode();
            refreshData();
        });
        updateGayaTombolMode();

        Button btnKembali = new Button("<- Kembali");
        btnKembali.setStyle("-fx-background-color: #f1f5f9; -fx-text-fill: #1e293b; -fx-font-weight: bold; "
                + "-fx-padding: 6 13; -fx-background-radius: 8; -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-cursor: hand;");
        btnKembali.setOnAction(e -> onKembali.run());

        HBox headerBar = new HBox(8, boxInfoJudul, spacerHeader, comboFilterTipe, comboFilterProsesor, btnModeBandingTipe, btnKembali);
        headerBar.setAlignment(Pos.CENTER_LEFT);

        // === BARIS 2: TAB GRUP ===
        boxTombolGrup = new HBox(8);
        boxTombolGrup.setPadding(new Insets(4, 6, 4, 6));
        boxTombolGrup.setStyle("-fx-background-color: #0f172a; -fx-background-radius: 10;");

        // === BARIS 3: OPSI TOOL / KATEGORI SPESIFIK ===
        boxTombolItem = new FlowPane(7, 7);
        boxTombolItem.setPadding(new Insets(2, 0, 2, 0));

        lblTotalTampil = new Label();
        lblTotalTampil.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 11.5));
        lblTotalTampil.setTextFill(Color.web("#475569"));

        // === BARIS 4: PODIUM TOP 3 ===
        boxPodium = new HBox(12);
        boxPodium.setAlignment(Pos.CENTER);

        // === BARIS 5: DAFTAR PERINGKAT ===
        containerDaftar = new VBox(8);
        containerDaftar.setPadding(new Insets(4, 6, 6, 2));

        ScrollPane scrollDaftar = new ScrollPane(containerDaftar);
        scrollDaftar.setFitToWidth(true);
        scrollDaftar.setStyle("-fx-background-color: transparent; -fx-background: #f8fafc;");
        VBox.setVgrow(scrollDaftar, Priority.ALWAYS);

        getChildren().addAll(headerBar, boxTombolGrup, boxTombolItem, lblTotalTampil, boxPodium, scrollDaftar);

        bangunTombolGrup();
        bangunTombolItem();
        refreshData();
    }

    private void updateGayaTombolMode() {
        if (modeBandingTipe) {
            btnModeBandingTipe.setStyle("-fx-background-color: #0f766e; -fx-text-fill: white; -fx-font-weight: bold; "
                    + "-fx-font-size: 11.5; -fx-padding: 6 13; -fx-background-radius: 8; -fx-cursor: hand;");
        } else {
            btnModeBandingTipe.setStyle("-fx-background-color: #f0fdfa; -fx-text-fill: #0f766e; -fx-font-weight: bold; "
                    + "-fx-font-size: 11.5; -fx-padding: 6 13; -fx-background-radius: 8; -fx-border-color: #5eead4; -fx-border-radius: 8; -fx-cursor: hand;");
        }
    }

    private void bangunTombolGrup() {
        boxTombolGrup.getChildren().clear();
        for (String grup : BenchmarkSuite.DAFTAR_GRUP) {
            Button btn = new Button(grup);
            boolean aktif = grup.equals(grupAktif);
            if (aktif) {
                btn.setStyle("-fx-background-color: #38bdf8; -fx-text-fill: #0f172a; -fx-font-weight: extra-bold; "
                        + "-fx-font-size: 11.5; -fx-padding: 6 14; -fx-background-radius: 7; -fx-cursor: hand;");
            } else {
                btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #cbd5e1; -fx-font-weight: semi-bold; "
                        + "-fx-font-size: 11.5; -fx-padding: 6 14; -fx-background-radius: 7; -fx-cursor: hand;");
            }
            btn.setOnAction(e -> {
                grupAktif = grup;
                String[] daftarSub = BenchmarkSuite.getToolsByGrup(grup);
                itemAktif = daftarSub[0];
                bangunTombolGrup();
                bangunTombolItem();
                refreshData();
            });
            boxTombolGrup.getChildren().add(btn);
        }
    }

    private void bangunTombolItem() {
        boxTombolItem.getChildren().clear();
        String[] daftarSub = BenchmarkSuite.getToolsByGrup(grupAktif);

        for (String item : daftarSub) {
            Button btn = new Button(item);
            boolean aktif = item.equals(itemAktif);
            if (aktif) {
                btn.setStyle("-fx-background-color: linear-gradient(to right, #1d4ed8, #4f46e5); -fx-text-fill: white; "
                        + "-fx-font-weight: bold; -fx-font-size: 11.2; -fx-padding: 5 12; -fx-background-radius: 999; -fx-cursor: hand;");
            } else {
                btn.setStyle("-fx-background-color: #f1f5f9; -fx-text-fill: #334155; -fx-font-weight: semi-bold; "
                        + "-fx-font-size: 11.2; -fx-padding: 5 12; -fx-background-radius: 999; -fx-border-color: #cbd5e1; -fx-border-radius: 999; -fx-cursor: hand;");
            }
            btn.setOnAction(e -> {
                itemAktif = item;
                bangunTombolItem();
                refreshData();
            });
            boxTombolItem.getChildren().add(btn);
        }
    }

    public void refreshData() {
        boolean modeBenchmark = !BenchmarkSuite.GRUP_PENGGUNAAN.equals(grupAktif);
        String filterTipe = comboFilterTipe.getValue();
        String filterCpu = comboFilterProsesor.getValue();

        lblDeskripsi.setText(BenchmarkSuite.getDeskripsiTool(itemAktif));

        HasilRekomendasi[] peringkat = modeBandingTipe
                ? katalog.getJuaraPerTipe(modeBenchmark, itemAktif, filterCpu)
                : katalog.getLeaderboardUmum(modeBenchmark, itemAktif, filterTipe, filterCpu);

        if (modeBandingTipe) {
            lblTotalTampil.setText("MODE PERBANDINGAN JUARA PER KATEGORI PERANGKAT (" + peringkat.length
                    + " kategori)  •  Acuan: " + itemAktif + "  •  Prosesor: " + filterCpu);
        } else {
            lblTotalTampil.setText("Menampilkan " + peringkat.length + " perangkat terurut  •  " + grupAktif
                    + " -> " + itemAktif + "  •  Tipe: " + filterTipe + "  •  Prosesor: " + filterCpu);
        }

        boxPodium.getChildren().clear();
        containerDaftar.getChildren().clear();

        if (peringkat.length == 0) {
            Label kosong = new Label("Tidak ada perangkat untuk kombinasi filter tipe dan prosesor ini.");
            kosong.setTextFill(Color.web("#64748b"));
            containerDaftar.getChildren().add(kosong);
            return;
        }

        int skorTertinggi = Math.max(1, peringkat[0].getSkor());

        int batasPodium = Math.min(3, peringkat.length);
        for (int i = 0; i < batasPodium; i++) {
            VBox kartuPodium = buatKartuPodium(i + 1, peringkat[i], modeBenchmark, skorTertinggi);
            HBox.setHgrow(kartuPodium, Priority.ALWAYS);
            boxPodium.getChildren().add(kartuPodium);
        }

        if (peringkat.length > 3) {
            String judulDaftar = modeBandingTipe
                    ? "JUARA KATEGORI LAINNYA (#4 - #" + peringkat.length + ")"
                    : "PERINGKAT LANJUTAN (#4 - #" + peringkat.length + ")";
            Label lblSub = new Label(judulDaftar);
            lblSub.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11.5));
            lblSub.setTextFill(Color.web("#64748b"));
            lblSub.setPadding(new Insets(4, 0, 2, 2));
            containerDaftar.getChildren().add(lblSub);

            for (int i = 3; i < peringkat.length; i++) {
                containerDaftar.getChildren().add(buatBarisPeringkat(i + 1, peringkat[i], modeBenchmark, skorTertinggi));
            }
        }
    }

    private String formatNilaiTampil(int skor, boolean modeBenchmark) {
        if (modeBenchmark) {
            return BenchmarkSuite.formatSkorTool(skor, itemAktif);
        }
        return skor + " / 100";
    }

    private VBox buatKartuPodium(int rank, HasilRekomendasi item, boolean modeBenchmark, int skorTertinggi) {
        Laptop lp = item.getLaptop();
        String warnaBorder;
        String bgBadge;
        String teksBadge;
        String labelRank;

        if (rank == 1) {
            warnaBorder = "#eab308";
            bgBadge = "#fef9c3";
            teksBadge = "#854d0e";
            labelRank = modeBandingTipe ? "#1 • " + lp.getTipe().toUpperCase(Locale.ROOT) : "#1 JUARA";
        } else if (rank == 2) {
            warnaBorder = "#38bdf8";
            bgBadge = "#e0f2fe";
            teksBadge = "#0369a1";
            labelRank = modeBandingTipe ? "#2 • " + lp.getTipe().toUpperCase(Locale.ROOT) : "#2 RUNNER-UP";
        } else {
            warnaBorder = "#f97316";
            bgBadge = "#ffedd5";
            teksBadge = "#9a3412";
            labelRank = modeBandingTipe ? "#3 • " + lp.getTipe().toUpperCase(Locale.ROOT) : "#3 TERBAIK";
        }

        Label badgeRank = new Label(labelRank);
        badgeRank.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 10.5));
        badgeRank.setTextFill(Color.web(teksBadge));
        badgeRank.setPadding(new Insets(3, 9, 3, 9));
        badgeRank.setStyle("-fx-background-color: " + bgBadge + "; -fx-background-radius: 999;");

        Label lblSkor = new Label(formatNilaiTampil(item.getSkor(), modeBenchmark));
        lblSkor.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 13.5));
        lblSkor.setTextFill(Color.WHITE);

        Region sp = new Region();
        HBox.setHgrow(sp, Priority.ALWAYS);
        HBox topRow = new HBox(8, badgeRank, sp, lblSkor);
        topRow.setAlignment(Pos.CENTER_LEFT);

        // Gambar resmi laptop di Podium
        StackPane thumbPodium = LaptopImageLoader.buatThumbnailLaptop(lp, 96, 66);

        Label lblNama = new Label(lp.getNama());
        lblNama.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));
        lblNama.setTextFill(Color.WHITE);
        lblNama.setWrapText(true);

        Label lblSpec = new Label(
                lp.getProsesor() + " (" + lp.getArsitekturCpu() + ")\n"
                        + lp.getGpu() + "\n"
                        + "RAM " + lp.getRam() + "GB • SSD " + KatalogLaptop.formatKapasitas(lp.getSsd())
        );
        lblSpec.setFont(Font.font("Segoe UI", 10.5));
        lblSpec.setTextFill(Color.web("#cbd5e1"));
        lblSpec.setWrapText(true);

        VBox boxTeksPodium = new VBox(3, lblNama, lblSpec);
        HBox.setHgrow(boxTeksPodium, Priority.ALWAYS);

        HBox kontenTengah = new HBox(10, thumbPodium, boxTeksPodium);
        kontenTengah.setAlignment(Pos.CENTER_LEFT);

        double rasioBar = modeBenchmark ? ((double) item.getSkor() / skorTertinggi) : (item.getSkor() / 100.0);
        ProgressBar bar = new ProgressBar(Math.max(0.05, Math.min(1.0, rasioBar)));
        bar.setMaxWidth(Double.MAX_VALUE);
        bar.setPrefHeight(7);
        bar.setStyle("-fx-accent: " + warnaBorder + "; -fx-control-inner-background: #1e293b;");

        Label lblHarga = new Label(KatalogLaptop.formatRupiah(lp.getHarga()));
        lblHarga.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12.2));
        lblHarga.setTextFill(Color.web("#34d399"));

        Button btnBanding = new Button("+ Bandingkan");
        btnBanding.setStyle("-fx-background-color: rgba(255,255,255,0.14); -fx-text-fill: white; "
                + "-fx-font-weight: bold; -fx-font-size: 11; -fx-padding: 4 10; -fx-background-radius: 6; -fx-cursor: hand;");
        btnBanding.setOnAction(e -> onBandingkan.accept(lp));

        Region spBawah = new Region();
        HBox.setHgrow(spBawah, Priority.ALWAYS);
        HBox footer = new HBox(8, lblHarga, spBawah, btnBanding);
        footer.setAlignment(Pos.CENTER_LEFT);

        VBox kartu = new VBox(6, topRow, kontenTengah, bar, footer);
        kartu.setPadding(new Insets(12));
        kartu.setMinWidth(240);
        kartu.setStyle("-fx-background-color: linear-gradient(to bottom right, #0f172a, #1e293b); "
                + "-fx-border-color: " + warnaBorder + "; -fx-border-width: 2 1 1 1; "
                + "-fx-border-radius: 12; -fx-background-radius: 12;");
        return kartu;
    }

    private HBox buatBarisPeringkat(int rank, HasilRekomendasi item, boolean modeBenchmark, int skorTertinggi) {
        Laptop lp = item.getLaptop();

        Label lblRank = new Label("#" + rank);
        lblRank.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 13));
        lblRank.setTextFill(Color.web("#1e293b"));
        lblRank.setMinWidth(38);
        lblRank.setAlignment(Pos.CENTER);
        lblRank.setPadding(new Insets(6, 4, 6, 4));
        lblRank.setStyle("-fx-background-color: #e2e8f0; -fx-background-radius: 8;");

        // Gambar resmi laptop di setiap baris leaderboard
        StackPane thumbBaris = LaptopImageLoader.buatThumbnailLaptop(lp, 76, 52);

        String prefixKategori = modeBandingTipe ? "[JUARA " + lp.getTipe().toUpperCase(Locale.ROOT) + "]  " : "";
        Label lblNama = new Label(prefixKategori + lp.getNama() + "   [" + lp.getTipe() + " • " + lp.getArsitekturCpu() + " - " + lp.getMerkProsesor() + "]");
        lblNama.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12.8));
        lblNama.setTextFill(Color.web("#0f172a"));
        lblNama.setWrapText(true);

        Label lblDetail = new Label(
                "CPU: " + lp.getProsesor()
                        + "  |  GPU: " + lp.getGpu()
                        + "  |  RAM: " + lp.getRam() + "GB " + lp.getRamTipe() + " (Max " + lp.getRamMax() + "GB)"
                        + "  |  SSD: " + KatalogLaptop.formatKapasitas(lp.getSsd()) + " " + lp.getSsdTipe()
        );
        lblDetail.setFont(Font.font("Segoe UI", 11));
        lblDetail.setTextFill(Color.web("#475569"));
        lblDetail.setWrapText(true);

        VBox infoTengah = new VBox(2, lblNama, lblDetail);
        HBox.setHgrow(infoTengah, Priority.ALWAYS);

        Label lblSkor = new Label(formatNilaiTampil(item.getSkor(), modeBenchmark));
        lblSkor.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 12.5));
        lblSkor.setTextFill(Color.web("#1d4ed8"));

        double rasioBar = modeBenchmark ? ((double) item.getSkor() / skorTertinggi) : (item.getSkor() / 100.0);
        int persenDariTop = (int) Math.round(rasioBar * 100);

        ProgressBar bar = new ProgressBar(Math.max(0.05, Math.min(1.0, rasioBar)));
        bar.setPrefWidth(105);
        bar.setPrefHeight(7);
        bar.setStyle("-fx-accent: #2563eb;");

        Label lblHarga = new Label(KatalogLaptop.formatRupiah(lp.getHarga()) + " (" + persenDariTop + "% vs #1)");
        lblHarga.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11));
        lblHarga.setTextFill(Color.web("#0f766e"));

        VBox boxSkorHarga = new VBox(2, lblSkor, bar, lblHarga);
        boxSkorHarga.setAlignment(Pos.CENTER_RIGHT);
        boxSkorHarga.setMinWidth(155);

        Button btnBanding = new Button("+ Bandingkan");
        btnBanding.setStyle("-fx-background-color: #0f172a; -fx-text-fill: white; -fx-font-weight: bold; "
                + "-fx-font-size: 11; -fx-padding: 6 11; -fx-background-radius: 7; -fx-cursor: hand;");
        btnBanding.setOnAction(e -> onBandingkan.accept(lp));

        HBox baris = new HBox(10, lblRank, thumbBaris, infoTengah, boxSkorHarga, btnBanding);
        baris.setAlignment(Pos.CENTER_LEFT);
        baris.setPadding(new Insets(8, 12, 8, 12));
        baris.setStyle("-fx-background-color: white; -fx-border-color: #e2e8f0; -fx-border-radius: 9; -fx-background-radius: 9;");
        return baris;
    }
}