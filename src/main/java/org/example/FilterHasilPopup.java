package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import javafx.geometry.Bounds;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Popup;
import javafx.stage.Screen;

public class FilterHasilPopup {

    public static final String[] OPSI_URUTAN = {
            "Kecocokan Tertinggi (Default)",
            "Harga: Termurah -> Termahal",
            "Harga: Termahal -> Termurah",
            "Performa Total Tertinggi",
            "Performa CPU (Cinebench R23)",
            "Performa GPU (3DMark Time Spy)",
            "RAM Terbesar",
            "SSD Terbesar",
            "Bobot Paling Ringan"
    };

    public static final String[] OPSI_GPU = {
            "Semua GPU",
            "NVIDIA GeForce RTX 50 Series",
            "NVIDIA GeForce RTX 20/30/40 Series",
            "NVIDIA AI & Workstation (Blackwell / Spark / Ada)",
            "AMD Radeon Dedicated (RX Series)",
            "AMD Radeon Integrated / Unified",
            "Intel (Arc / Iris Xe / UHD)",
            "Apple Silicon GPU",
            "Qualcomm Adreno GPU"
    };

    private static final String STYLE_FIELD =
            "-fx-background-color: #f8fafc; -fx-border-color: #cbd5e1; "
                    + "-fx-border-radius: 7; -fx-background-radius: 7; -fx-padding: 5 9; -fx-font-size: 11.8;";

    private final Popup popup = new Popup();
    private final Runnable onTerapkan;

    // Kontrol di dalam Pop-up Filter Kanan
    private final ComboBox<String> comboUrutan = new ComboBox<>();
    private final ComboBox<String> comboGpu = new ComboBox<>();
    private final ComboBox<String> comboProsesor = new ComboBox<>();
    private final ComboBox<String> comboRam = new ComboBox<>();
    private final ToggleGroup groupModeRam = new ToggleGroup();
    private final RadioButton rbRamBawaan = new RadioButton("RAM Bawaan");
    private final RadioButton rbRamUpgrade = new RadioButton("Termasuk Max Upgrade");
    private final TextField inputHargaMin = new TextField();
    private final TextField inputHargaMax = new TextField();
    private final ComboBox<String> comboMerk = new ComboBox<>();
    private final Slider sliderPerforma = new Slider(0, 100, 0);
    private final Slider sliderGpu = new Slider(0, 100, 0);
    private final Label lblNilaiPerforma = new Label("Min. Performa Total: 0 / 100");
    private final Label lblNilaiGpu = new Label("Min. Skor Grafis (GPU): 0 / 100");
    private final CheckBox cbRingan = new CheckBox("Prioritas bobot ringan (<= 1.5 kg)");
    private final CheckBox cbOled = new CheckBox("Diutamakan layar OLED");
    private final CheckBox cbRamUpgrade = new CheckBox("RAM Upgradeable / Support 128 GB");
    private final Label lblError = new Label();

    // State filter aktif yang sudah diterapkan
    private String urutanAktif = OPSI_URUTAN[0];
    private String gpuAktif = OPSI_GPU[0];
    private String prosesorAktif = KatalogLaptop.DAFTAR_PROSESOR[0];
    private int ramMinAktif = 0;
    private String ramTeksAktif = "Bebas";
    private boolean hitungMaxRamAktif = true;
    private int hargaMinAktif = 0;
    private int hargaMaxAktif = Integer.MAX_VALUE;
    private String merkAktif = "Semua Merk";
    private int minPerformaAktif = 0;
    private int minGpuAktif = 0;
    private boolean prioritasRinganAktif = false;
    private boolean butuhOledAktif = false;
    private boolean ramUpgradeAktif = false;

    public FilterHasilPopup(Runnable onTerapkan) {
        this.onTerapkan = onTerapkan;
        popup.setAutoFix(true);
        popup.setAutoHide(false);
        popup.setHideOnEscape(true);

        VBox kartuPopup = bangunKontenPopup();
        popup.getContent().add(kartuPopup);
    }

    private VBox bangunKontenPopup() {
        // Header Pop-up
        Label lblJudul = new Label("Filter & Urutkan Hasil");
        lblJudul.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 14));
        lblJudul.setTextFill(Color.web("#0f172a"));

        Region sp = new Region();
        HBox.setHgrow(sp, Priority.ALWAYS);

        Button btnTutup = new Button("X");
        btnTutup.setStyle("-fx-background-color: #f1f5f9; -fx-text-fill: #475569; -fx-font-weight: bold; "
                + "-fx-font-size: 11; -fx-background-radius: 999; -fx-padding: 3 8; -fx-cursor: hand;");
        btnTutup.setOnAction(e -> popup.hide());

        HBox header = new HBox(8, lblJudul, sp, btnTutup);
        header.setAlignment(Pos.CENTER_LEFT);

        // 1. Urutkan Berdasarkan
        comboUrutan.getItems().addAll(OPSI_URUTAN);
        comboUrutan.getSelectionModel().select(0);
        comboUrutan.setMaxWidth(Double.MAX_VALUE);
        comboUrutan.setStyle(STYLE_FIELD);

        // 2. Tipe GPU (List dropdown seperti Tipe Prosesor)
        comboGpu.getItems().addAll(OPSI_GPU);
        comboGpu.getSelectionModel().select(0);
        comboGpu.setMaxWidth(Double.MAX_VALUE);
        comboGpu.setStyle(STYLE_FIELD);

        // 3. Tipe Prosesor
        comboProsesor.getItems().addAll(KatalogLaptop.DAFTAR_PROSESOR);
        comboProsesor.getSelectionModel().select(0);
        comboProsesor.setMaxWidth(Double.MAX_VALUE);
        comboProsesor.setStyle(STYLE_FIELD);

        // 4. Minimal RAM
        comboRam.getItems().addAll(KatalogLaptop.OPSI_RAM_PRESET);
        comboRam.setEditable(true);
        comboRam.setValue("Bebas");
        comboRam.getEditor().setPromptText("Pilih atau ketik (misal: 48, 128)");
        comboRam.setMaxWidth(Double.MAX_VALUE);
        comboRam.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #cbd5e1; -fx-border-radius: 7; -fx-background-radius: 7;");

        rbRamBawaan.setToggleGroup(groupModeRam);
        rbRamBawaan.setUserData(false);
        rbRamBawaan.setTextFill(Color.BLACK);
        rbRamBawaan.setStyle("-fx-text-fill: #000000; -fx-font-size: 11.5;");

        rbRamUpgrade.setToggleGroup(groupModeRam);
        rbRamUpgrade.setUserData(true);
        rbRamUpgrade.setSelected(true);
        rbRamUpgrade.setTextFill(Color.BLACK);
        rbRamUpgrade.setStyle("-fx-text-fill: #000000; -fx-font-size: 11.5;");

        HBox boxModeRam = new HBox(10, rbRamBawaan, rbRamUpgrade);

        // 5. Rentang Harga (auto format koma)
        inputHargaMin.setPromptText("Min (Rp)");
        inputHargaMin.setStyle(STYLE_FIELD);
        pasangFormatKomaAngka(inputHargaMin);
        HBox.setHgrow(inputHargaMin, Priority.ALWAYS);

        inputHargaMax.setPromptText("Max (Rp)");
        inputHargaMax.setStyle(STYLE_FIELD);
        pasangFormatKomaAngka(inputHargaMax);
        HBox.setHgrow(inputHargaMax, Priority.ALWAYS);

        Label lblStrip = new Label("-");
        lblStrip.setTextFill(Color.web("#475569"));
        HBox boxRentangHarga = new HBox(6, inputHargaMin, lblStrip, inputHargaMax);
        boxRentangHarga.setAlignment(Pos.CENTER_LEFT);

        FlowPane chipHarga = new FlowPane(5, 5,
                buatChipHarga("Semua", "", ""),
                buatChipHarga("< 15 jt", "", "15,000,000"),
                buatChipHarga("15 - 40 jt", "15,000,000", "40,000,000"),
                buatChipHarga("40 - 90 jt", "40,000,000", "90,000,000"),
                buatChipHarga("> 90 jt", "90,000,000", "")
        );

        // 6. Filter Merk
        comboMerk.getItems().add("Semua Merk");
        comboMerk.getSelectionModel().select(0);
        comboMerk.setMaxWidth(Double.MAX_VALUE);
        comboMerk.setStyle(STYLE_FIELD);

        // 7. Filter Performance (Slider)
        sliderPerforma.setBlockIncrement(5);
        lblNilaiPerforma.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 11.5));
        lblNilaiPerforma.setTextFill(Color.BLACK);
        sliderPerforma.valueProperty().addListener((obs, oldV, newV) ->
                lblNilaiPerforma.setText("Min. Performa Total: " + newV.intValue() + " / 100"));

        sliderGpu.setBlockIncrement(5);
        lblNilaiGpu.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 11.5));
        lblNilaiGpu.setTextFill(Color.BLACK);
        sliderGpu.valueProperty().addListener((obs, oldV, newV) ->
                lblNilaiGpu.setText("Min. Skor Grafis (GPU): " + newV.intValue() + " / 100"));

        // 8. Preferensi Tambahan (huruf hitam)
        Label lblPreferensi = buatSubLabel("Preferensi Tambahan");
        lblPreferensi.setTextFill(Color.BLACK);

        cbRingan.setTextFill(Color.BLACK);
        cbRingan.setStyle("-fx-text-fill: #000000; -fx-font-size: 11.8;");
        cbOled.setTextFill(Color.BLACK);
        cbOled.setStyle("-fx-text-fill: #000000; -fx-font-size: 11.8;");
        cbRamUpgrade.setTextFill(Color.BLACK);
        cbRamUpgrade.setStyle("-fx-text-fill: #000000; -fx-font-size: 11.8;");

        lblError.setTextFill(Color.web("#dc2626"));
        lblError.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 11));
        lblError.setWrapText(true);
        lblError.setVisible(false);
        lblError.setManaged(false);

        VBox isiScroll = new VBox(6,
                buatSubLabel("Urutkan Berdasarkan"), comboUrutan,
                buatSubLabel("Tipe GPU"), comboGpu,
                buatSubLabel("Tipe Prosesor"), comboProsesor,
                buatSubLabel("Minimal RAM (Bebas s/d 128 GB)"), comboRam, boxModeRam,
                new Separator(),
                buatSubLabel("Rentang Harga (Rp)"), boxRentangHarga, chipHarga,
                buatSubLabel("Merk Laptop"), comboMerk,
                new Separator(),
                lblNilaiPerforma, sliderPerforma,
                lblNilaiGpu, sliderGpu,
                new Separator(),
                lblPreferensi, cbRingan, cbOled, cbRamUpgrade
        );
        isiScroll.setPadding(new Insets(2, 6, 4, 2));

        ScrollPane scrollKonten = new ScrollPane(isiScroll);
        scrollKonten.setFitToWidth(true);
        scrollKonten.setPrefViewportHeight(430);
        scrollKonten.setMaxHeight(450);
        scrollKonten.setStyle("-fx-background: #ffffff; -fx-background-color: transparent;");

        // Footer Tombol Aksi
        Button btnReset = new Button("Reset");
        btnReset.setStyle("-fx-background-color: #f1f5f9; -fx-text-fill: #334155; -fx-font-weight: bold; "
                + "-fx-padding: 7 14; -fx-background-radius: 8; -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-cursor: hand;");
        btnReset.setOnAction(e -> {
            resetFilter();
            onTerapkan.run();
        });

        Button btnTerapkan = new Button("Terapkan Filter");
        btnTerapkan.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(btnTerapkan, Priority.ALWAYS);
        btnTerapkan.setStyle("-fx-background-color: linear-gradient(to right, #2563eb, #4f46e5); -fx-text-fill: white; "
                + "-fx-font-weight: bold; -fx-padding: 7 16; -fx-background-radius: 8; -fx-cursor: hand;");
        btnTerapkan.setOnAction(e -> {
            if (simpanStateDariForm()) {
                popup.hide();
                onTerapkan.run();
            }
        });

        HBox footer = new HBox(8, btnReset, btnTerapkan);
        footer.setAlignment(Pos.CENTER_RIGHT);

        VBox box = new VBox(8,
                header,
                new Separator(),
                scrollKonten,
                lblError,
                new Separator(),
                footer
        );

        box.setPrefWidth(365);
        box.setPadding(new Insets(14));
        box.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12; "
                + "-fx-border-color: #cbd5e1; -fx-border-width: 1.2; -fx-border-radius: 12;");

        DropShadow shadow = new DropShadow();
        shadow.setRadius(18);
        shadow.setOffsetY(6);
        shadow.setColor(Color.rgb(15, 23, 42, 0.22));
        box.setEffect(shadow);

        return box;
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

    private Label buatSubLabel(String teks) {
        Label lbl = new Label(teks);
        lbl.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11.2));
        lbl.setTextFill(Color.web("#1e293b"));
        return lbl;
    }

    private Button buatChipHarga(String label, String minVal, String maxVal) {
        Button chip = new Button(label);
        chip.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 10.2));
        chip.setStyle("-fx-background-color: #eff6ff; -fx-text-fill: #1d4ed8; -fx-border-color: #bfdbfe; "
                + "-fx-border-radius: 999; -fx-background-radius: 999; -fx-padding: 2 8; -fx-cursor: hand;");
        chip.setOnAction(e -> {
            inputHargaMin.setText(minVal);
            inputHargaMax.setText(maxVal);
        });
        return chip;
    }

    public void toggle(Node anchorButton) {
        if (popup.isShowing()) {
            popup.hide();
            return;
        }
        sinkronkanFormDariState();
        Bounds bounds = anchorButton.localToScreen(anchorButton.getBoundsInLocal());
        if (bounds != null && anchorButton.getScene() != null) {
            Rectangle2D layar = Screen.getPrimary().getVisualBounds();
            double x = Math.max(12, bounds.getMaxX() - 365);
            double y = bounds.getMaxY() + 6;
            if (y + 560 > layar.getMaxY()) {
                y = Math.max(12, layar.getMaxY() - 570);
            }
            popup.show(anchorButton.getScene().getWindow(), x, y);
        }
    }

    public void sembunyikan() {
        if (popup.isShowing()) {
            popup.hide();
        }
    }

    public void updateDaftarMerk(HasilRekomendasi[] sumber) {
        Set<String> setMerk = new LinkedHashSet<>();
        if (sumber != null) {
            List<String> listMerk = new ArrayList<>();
            for (HasilRekomendasi item : sumber) {
                String merk = item.getLaptop().getMerk();
                if (merk != null && !merk.isEmpty() && !listMerk.contains(merk)) {
                    listMerk.add(merk);
                }
            }
            Collections.sort(listMerk);
            setMerk.addAll(listMerk);
        }

        comboMerk.getItems().clear();
        comboMerk.getItems().add("Semua Merk");
        comboMerk.getItems().addAll(setMerk);

        if (comboMerk.getItems().contains(merkAktif)) {
            comboMerk.setValue(merkAktif);
        } else {
            merkAktif = "Semua Merk";
            comboMerk.getSelectionModel().select(0);
        }
    }

    public void resetFilter() {
        urutanAktif = OPSI_URUTAN[0];
        gpuAktif = OPSI_GPU[0];
        prosesorAktif = KatalogLaptop.DAFTAR_PROSESOR[0];
        ramMinAktif = 0;
        ramTeksAktif = "Bebas";
        hitungMaxRamAktif = true;
        hargaMinAktif = 0;
        hargaMaxAktif = Integer.MAX_VALUE;
        merkAktif = "Semua Merk";
        minPerformaAktif = 0;
        minGpuAktif = 0;
        prioritasRinganAktif = false;
        butuhOledAktif = false;
        ramUpgradeAktif = false;
        sinkronkanFormDariState();
        tampilkanError(null);
    }

    private void sinkronkanFormDariState() {
        comboUrutan.setValue(urutanAktif);
        comboGpu.setValue(gpuAktif);
        comboProsesor.setValue(prosesorAktif);
        comboRam.setValue(ramTeksAktif);
        comboRam.getEditor().setText(ramTeksAktif);
        if (hitungMaxRamAktif) {
            rbRamUpgrade.setSelected(true);
        } else {
            rbRamBawaan.setSelected(true);
        }
        inputHargaMin.setText(hargaMinAktif > 0 ? String.format(Locale.US, "%,d", hargaMinAktif) : "");
        inputHargaMax.setText(hargaMaxAktif < Integer.MAX_VALUE ? String.format(Locale.US, "%,d", hargaMaxAktif) : "");
        comboMerk.setValue(comboMerk.getItems().contains(merkAktif) ? merkAktif : "Semua Merk");
        sliderPerforma.setValue(minPerformaAktif);
        sliderGpu.setValue(minGpuAktif);
        cbRingan.setSelected(prioritasRinganAktif);
        cbOled.setSelected(butuhOledAktif);
        cbRamUpgrade.setSelected(ramUpgradeAktif);
        tampilkanError(null);
    }

    private boolean simpanStateDariForm() {
        // Validasi Minimal RAM
        String ramInputRaw = comboRam.getEditor().getText().trim();
        int ramMin;
        String ramTeksBaru;
        if (ramInputRaw.isEmpty() || ramInputRaw.equalsIgnoreCase("Bebas")) {
            ramMin = 0;
            ramTeksBaru = "Bebas";
        } else {
            String angkaRam = ramInputRaw.toUpperCase(Locale.ROOT).replace("GB", "").trim();
            try {
                ramMin = Integer.parseInt(angkaRam);
            } catch (NumberFormatException ex) {
                tampilkanError("Minimal RAM harus berupa \"Bebas\" atau angka (contoh: 16, 48, 64, 128).");
                return false;
            }
            if (ramMin < 0 || ramMin > 256) {
                tampilkanError("Masukkan kapasitas RAM antara 0 hingga 256 GB.");
                return false;
            }
            ramTeksBaru = (ramMin == 0) ? "Bebas" : (ramMin + " GB");
        }

        // Validasi Rentang Harga
        int minHarga = parseHargaOpsional(inputHargaMin.getText(), 0);
        if (minHarga == -2) {
            tampilkanError("Harga minimal tidak valid (maksimal 2 miliar).");
            return false;
        }
        int maxHarga = parseHargaOpsional(inputHargaMax.getText(), Integer.MAX_VALUE);
        if (maxHarga == -2) {
            tampilkanError("Harga maksimal tidak valid (maksimal 2 miliar).");
            return false;
        }
        if (minHarga > maxHarga) {
            tampilkanError("Harga minimal tidak boleh lebih besar dari harga maksimal.");
            return false;
        }

        tampilkanError(null);
        urutanAktif = comboUrutan.getValue() != null ? comboUrutan.getValue() : OPSI_URUTAN[0];
        gpuAktif = comboGpu.getValue() != null ? comboGpu.getValue() : OPSI_GPU[0];
        prosesorAktif = comboProsesor.getValue() != null ? comboProsesor.getValue() : KatalogLaptop.DAFTAR_PROSESOR[0];
        ramMinAktif = ramMin;
        ramTeksAktif = ramTeksBaru;
        hitungMaxRamAktif = (boolean) groupModeRam.getSelectedToggle().getUserData();
        hargaMinAktif = minHarga;
        hargaMaxAktif = maxHarga;
        merkAktif = comboMerk.getValue() != null ? comboMerk.getValue() : "Semua Merk";
        minPerformaAktif = (int) sliderPerforma.getValue();
        minGpuAktif = (int) sliderGpu.getValue();
        prioritasRinganAktif = cbRingan.isSelected();
        butuhOledAktif = cbOled.isSelected();
        ramUpgradeAktif = cbRamUpgrade.isSelected();
        return true;
    }

    private int parseHargaOpsional(String teks, int nilaiDefault) {
        if (teks == null) return nilaiDefault;
        String bersih = teks.replaceAll("[^0-9]", "");
        if (bersih.isEmpty()) return nilaiDefault;
        try {
            long angka = Long.parseLong(bersih);
            if (angka < 0 || angka > Integer.MAX_VALUE) return -2;
            return (int) angka;
        } catch (NumberFormatException ex) {
            return -2;
        }
    }

    private void tampilkanError(String pesan) {
        if (pesan == null || pesan.isEmpty()) {
            lblError.setVisible(false);
            lblError.setManaged(false);
        } else {
            lblError.setText(pesan);
            lblError.setVisible(true);
            lblError.setManaged(true);
        }
    }

    // Getter state untuk dipass ke KatalogLaptop.cariRekomendasi(...)
    public String getGpuDipilih() { return gpuAktif; }
    public String getProsesorDipilih() { return prosesorAktif; }
    public int getRamMin() { return ramMinAktif; }
    public boolean isHitungMaxRam() { return hitungMaxRamAktif; }
    public boolean isPrioritasRingan() { return prioritasRinganAktif; }
    public boolean isButuhOled() { return butuhOledAktif; }

    // MODUL 2 (switch-case): Pengecekan filter Tipe GPU
    private boolean cocokFilterGpu(Laptop lp, String filterGpu) {
        if (filterGpu == null || OPSI_GPU[0].equals(filterGpu)) {
            return true;
        }
        String g = lp.getGpu() != null ? lp.getGpu().toLowerCase(Locale.ROOT) : "";

        switch (filterGpu) {
            case "NVIDIA GeForce RTX 50 Series":
                return g.contains("5050") || g.contains("5060") || g.contains("5070")
                        || g.contains("5080") || g.contains("5090");
            case "NVIDIA GeForce RTX 20/30/40 Series":
                return g.contains("2050") || g.contains("2060") || g.contains("2070") || g.contains("2080")
                        || g.contains("3050") || g.contains("3060") || g.contains("3070") || g.contains("3080")
                        || g.contains("4050") || g.contains("4060") || g.contains("4070") || g.contains("4080")
                        || g.contains("4090") || g.contains("gtx");
            case "NVIDIA AI & Workstation (Blackwell / Spark / Ada)":
                return g.contains("blackwell") || g.contains("1 pflop") || g.contains("rtx spark")
                        || g.contains("ada") || g.contains("pro 5000") || g.contains("rtx 5000")
                        || g.contains("quadro") || g.contains("rtx a");
            case "AMD Radeon Dedicated (RX Series)":
                return g.contains("rx ") || g.contains("radeon rx");
            case "AMD Radeon Integrated / Unified":
                return (g.contains("radeon") || g.contains("vega") || g.contains("660m")
                        || g.contains("780m") || g.contains("880m") || g.contains("890m")
                        || g.contains("8060s")) && !g.contains("rx ");
            case "Intel (Arc / Iris Xe / UHD)":
                return g.contains("intel") || g.contains("arc") || g.contains("iris") || g.contains("uhd");
            case "Apple Silicon GPU":
                return g.contains("apple") || g.contains("m1") || g.contains("m2")
                        || g.contains("m3") || g.contains("m4") || g.contains("m5");
            case "Qualcomm Adreno GPU":
                return g.contains("adreno") || g.contains("qualcomm");
            default:
                return true;
        }
    }

    // Filter lanjutan & pengurutan hasil rekomendasi
    public HasilRekomendasi[] terapkan(HasilRekomendasi[] sumber) {
        if (sumber == null || sumber.length == 0) {
            return new HasilRekomendasi[0];
        }

        HasilRekomendasi[] temp = new HasilRekomendasi[sumber.length];
        int jumlah = 0;

        for (int i = 0; i < sumber.length; i++) {
            Laptop lp = sumber[i].getLaptop();

            if (!cocokFilterGpu(lp, gpuAktif)) continue;
            if (lp.getHarga() < hargaMinAktif || lp.getHarga() > hargaMaxAktif) continue;
            if (!"Semua Merk".equals(merkAktif) && !lp.getMerk().equalsIgnoreCase(merkAktif)) continue;
            if (lp.getSkorTotalStatistik() < minPerformaAktif) continue;
            if (lp.getSkorGrafis() < minGpuAktif) continue;
            if (ramUpgradeAktif && !(lp.isRamUpgradeable() || lp.getRamMax() >= 128)) continue;

            temp[jumlah++] = sumber[i];
        }

        HasilRekomendasi[] hasil = new HasilRekomendasi[jumlah];
        for (int i = 0; i < jumlah; i++) {
            hasil[i] = temp[i];
        }

        // Pengurutan (Bubble Sort) sesuai pilihan menu Urutkan
        for (int i = 0; i < hasil.length - 1; i++) {
            for (int j = 0; j < hasil.length - i - 1; j++) {
                if (harusTukar(hasil[j], hasil[j + 1])) {
                    HasilRekomendasi tukar = hasil[j];
                    hasil[j] = hasil[j + 1];
                    hasil[j + 1] = tukar;
                }
            }
        }

        return hasil;
    }

    private boolean harusTukar(HasilRekomendasi a, HasilRekomendasi b) {
        Laptop la = a.getLaptop();
        Laptop lb = b.getLaptop();

        switch (urutanAktif) {
            case "Harga: Termurah -> Termahal":
                return la.getHarga() > lb.getHarga();
            case "Harga: Termahal -> Termurah":
                return la.getHarga() < lb.getHarga();
            case "Performa Total Tertinggi":
                return la.getSkorTotalStatistik() < lb.getSkorTotalStatistik();
            case "Performa CPU (Cinebench R23)":
                return BenchmarkSuite.hitungSkorTool(la, "Cinebench R23")
                        < BenchmarkSuite.hitungSkorTool(lb, "Cinebench R23");
            case "Performa GPU (3DMark Time Spy)":
                return BenchmarkSuite.hitungSkorTool(la, "3DMark Time Spy")
                        < BenchmarkSuite.hitungSkorTool(lb, "3DMark Time Spy");
            case "RAM Terbesar":
                if (la.getRam() != lb.getRam()) return la.getRam() < lb.getRam();
                return la.getRamMax() < lb.getRamMax();
            case "SSD Terbesar":
                return la.getSsd() < lb.getSsd();
            case "Bobot Paling Ringan":
                return la.getBobot() > lb.getBobot();
            default:
                return a.getSkor() < b.getSkor();
        }
    }

    public int hitungFilterAktif() {
        int aktif = 0;
        if (!OPSI_URUTAN[0].equals(urutanAktif)) aktif++;
        if (!OPSI_GPU[0].equals(gpuAktif)) aktif++;
        if (!KatalogLaptop.DAFTAR_PROSESOR[0].equals(prosesorAktif)) aktif++;
        if (ramMinAktif > 0) aktif++;
        if (hargaMinAktif > 0 || hargaMaxAktif < Integer.MAX_VALUE) aktif++;
        if (!"Semua Merk".equals(merkAktif)) aktif++;
        if (minPerformaAktif > 0) aktif++;
        if (minGpuAktif > 0) aktif++;
        if (prioritasRinganAktif) aktif++;
        if (butuhOledAktif) aktif++;
        if (ramUpgradeAktif) aktif++;
        return aktif;
    }

    public boolean adaFilterAktif() {
        return hitungFilterAktif() > 0;
    }

    public String getRingkasanAktif() {
        StringBuilder sb = new StringBuilder();
        if (!OPSI_URUTAN[0].equals(urutanAktif)) {
            sb.append("Urut: ").append(urutanAktif);
        }
        if (!OPSI_GPU[0].equals(gpuAktif)) {
            if (sb.length() > 0) sb.append(" | ");
            sb.append("GPU: ").append(gpuAktif);
        }
        if (hargaMinAktif > 0 || hargaMaxAktif < Integer.MAX_VALUE) {
            if (sb.length() > 0) sb.append(" | ");
            String minTxt = hargaMinAktif > 0 ? KatalogLaptop.formatRupiah(hargaMinAktif) : "0";
            String maxTxt = hargaMaxAktif < Integer.MAX_VALUE ? KatalogLaptop.formatRupiah(hargaMaxAktif) : "Max";
            sb.append("Harga: ").append(minTxt).append(" - ").append(maxTxt);
        }
        if (!"Semua Merk".equals(merkAktif)) {
            if (sb.length() > 0) sb.append(" | ");
            sb.append("Merk: ").append(merkAktif);
        }
        if (minPerformaAktif > 0) {
            if (sb.length() > 0) sb.append(" | ");
            sb.append("Perf >= ").append(minPerformaAktif);
        }
        if (minGpuAktif > 0) {
            if (sb.length() > 0) sb.append(" | ");
            sb.append("GPU >= ").append(minGpuAktif);
        }
        if (prioritasRinganAktif) {
            if (sb.length() > 0) sb.append(" | ");
            sb.append("Ringan");
        }
        if (butuhOledAktif) {
            if (sb.length() > 0) sb.append(" | ");
            sb.append("OLED");
        }
        return sb.toString();
    }
}