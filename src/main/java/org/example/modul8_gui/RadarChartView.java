package org.example;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

public class RadarChartView extends VBox {

    private static final String[] LABEL_SUMBU = {
            "Prosesor", "Memori", "Penyimpanan", "Grafis", "Portabilitas", "Fitur & Layar"
    };

    public static final Color[] WARNA_SERI = {
            Color.web("#2563eb"),
            Color.web("#db2777"),
            Color.web("#059669"),
            Color.web("#d97706"),
            Color.web("#7c3aed"),
            Color.web("#0891b2"),
            Color.web("#dc2626"),
            Color.web("#4f46e5")
    };

    private final FlowPane boxLegenda;
    private final Canvas canvas;

    public RadarChartView() {
        setSpacing(4);
        setAlignment(Pos.CENTER);
        setPadding(new Insets(6, 8, 6, 8));
        setMinWidth(398);
        setPrefWidth(404);
        setStyle("-fx-background-color: rgba(255,255,255,0.88); -fx-background-radius: 10; "
                + "-fx-border-color: rgba(203,213,225,0.9); -fx-border-radius: 10;");

        boxLegenda = new FlowPane(6, 4);
        boxLegenda.setAlignment(Pos.CENTER);
        boxLegenda.setPadding(new Insets(1));

        ScrollPane scrollLegenda = new ScrollPane(boxLegenda);
        scrollLegenda.setFitToWidth(true);
        scrollLegenda.setPrefHeight(34);
        scrollLegenda.setMaxHeight(40);
        scrollLegenda.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        canvas = new Canvas(384, 232);
        getChildren().addAll(scrollLegenda, canvas);

        updateData(new Laptop[0]);
    }

    public static Color getWarnaSeri(int index) {
        if (index < WARNA_SERI.length) {
            return WARNA_SERI[index];
        }
        double hue = (index * 137.508) % 360.0;
        return Color.hsb(hue, 0.78, 0.78);
    }

    public void updateData(Laptop[] daftarLaptop) {
        boxLegenda.getChildren().clear();

        if (daftarLaptop == null || daftarLaptop.length == 0) {
            Label info = new Label("Tambahkan laptop ke Bandingkan untuk grafik radar");
            info.setTextFill(Color.web("#64748b"));
            info.setFont(Font.font("Segoe UI", 11));
            boxLegenda.getChildren().add(info);
        } else {
            for (int i = 0; i < daftarLaptop.length; i++) {
                Color warna = getWarnaSeri(i);
                Circle titik = new Circle(4.0, warna);

                String namaPendek = daftarLaptop[i].getNama();
                if (namaPendek.length() > 18) {
                    namaPendek = namaPendek.substring(0, 16) + "..";
                }

                Label lbl = new Label("#" + (i + 1) + " " + namaPendek);
                lbl.setTextFill(Color.web("#0f172a"));
                lbl.setFont(Font.font("Segoe UI", FontWeight.BOLD, 10.5));

                HBox item = new HBox(4, titik, lbl);
                item.setAlignment(Pos.CENTER_LEFT);
                item.setPadding(new Insets(2, 7, 2, 7));
                item.setStyle("-fx-background-color: rgba(241,245,249,0.92); -fx-background-radius: 999; "
                        + "-fx-border-color: #e2e8f0; -fx-border-radius: 999;");
                boxLegenda.getChildren().add(item);
            }
        }

        gambarRadar(daftarLaptop);
    }

    private void gambarRadar(Laptop[] daftarLaptop) {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        double w = canvas.getWidth();
        double h = canvas.getHeight();

        gc.clearRect(0, 0, w, h);

        double cx = w / 2.0;
        double cy = h / 2.0;
        double radius = 74.0;
        int jumlahSumbu = 6;

        // 1. Jaring heksagonal (4 tingkat)
        gc.setLineWidth(1.1);
        for (int ring = 1; ring <= 4; ring++) {
            double r = radius * (ring / 4.0);
            double[] px = new double[jumlahSumbu];
            double[] py = new double[jumlahSumbu];
            for (int i = 0; i < jumlahSumbu; i++) {
                double sudut = Math.toRadians(i * 60.0 - 90.0);
                px[i] = cx + r * Math.cos(sudut);
                py[i] = cy + r * Math.sin(sudut);
            }
            if (ring == 4) {
                gc.setFill(Color.web("#f8fafc", 0.9));
                gc.fillPolygon(px, py, jumlahSumbu);
                gc.setStroke(Color.web("#cbd5e1"));
            } else {
                gc.setStroke(Color.web("#e2e8f0"));
            }
            gc.strokePolygon(px, py, jumlahSumbu);
        }

        // 2. Garis jari-jari
        gc.setStroke(Color.web("#e2e8f0"));
        for (int i = 0; i < jumlahSumbu; i++) {
            double sudut = Math.toRadians(i * 60.0 - 90.0);
            gc.strokeLine(cx, cy, cx + radius * Math.cos(sudut), cy + radius * Math.sin(sudut));
        }

        // 3. Poligon untuk seluruh laptop yang dibandingkan
        if (daftarLaptop != null) {
            double alphaFill = daftarLaptop.length > 3 ? 0.12 : 0.20;
            for (int idx = 0; idx < daftarLaptop.length; idx++) {
                Laptop lp = daftarLaptop[idx];
                int[] nilai = {
                        lp.getSkorProsesor(),
                        lp.getSkorMemori(),
                        lp.getSkorPenyimpanan(),
                        lp.getSkorGrafis(),
                        lp.getSkorPortabilitas(),
                        lp.getSkorFitur()
                };

                double[] px = new double[jumlahSumbu];
                double[] py = new double[jumlahSumbu];
                for (int i = 0; i < jumlahSumbu; i++) {
                    double sudut = Math.toRadians(i * 60.0 - 90.0);
                    double r = radius * (nilai[i] / 100.0);
                    px[i] = cx + r * Math.cos(sudut);
                    py[i] = cy + r * Math.sin(sudut);
                }

                Color warna = getWarnaSeri(idx);
                gc.setFill(Color.color(warna.getRed(), warna.getGreen(), warna.getBlue(), alphaFill));
                gc.fillPolygon(px, py, jumlahSumbu);

                gc.setStroke(warna);
                gc.setLineWidth(2.3);
                gc.strokePolygon(px, py, jumlahSumbu);

                gc.setFill(warna);
                for (int i = 0; i < jumlahSumbu; i++) {
                    gc.fillOval(px[i] - 3.2, py[i] - 3.2, 6.4, 6.4);
                }
            }
        }

        // 4. Label kapsul proporsional mengikuti sisi heksagon
        double dxSisi = radius * Math.cos(Math.toRadians(30.0));
        double dySisi = radius * Math.sin(Math.toRadians(30.0));

        gc.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 10.6));
        gc.setTextAlign(TextAlignment.CENTER);

        for (int i = 0; i < jumlahSumbu; i++) {
            String teks = LABEL_SUMBU[i];
            double pillW = Math.max(66, teks.length() * 6.5 + 16);
            double pillH = 21;

            double lx;
            double ly;
            switch (i) {
                case 0: // Atas: Prosesor
                    lx = cx;
                    ly = cy - radius - 20;
                    break;
                case 1: // Kanan Atas: Memori
                    lx = cx + dxSisi + 10 + pillW / 2.0;
                    ly = cy - dySisi;
                    break;
                case 2: // Kanan Bawah: Penyimpanan
                    lx = cx + dxSisi + 10 + pillW / 2.0;
                    ly = cy + dySisi;
                    break;
                case 3: // Bawah: Grafis
                    lx = cx;
                    ly = cy + radius + 20;
                    break;
                case 4: // Kiri Bawah: Portabilitas
                    lx = cx - dxSisi - 10 - pillW / 2.0;
                    ly = cy + dySisi;
                    break;
                default: // Kiri Atas: Fitur & Layar
                    lx = cx - dxSisi - 10 - pillW / 2.0;
                    ly = cy - dySisi;
                    break;
            }

            gc.setFill(Color.web("#f1f5f9"));
            gc.fillRoundRect(lx - pillW / 2.0, ly - pillH / 2.0, pillW, pillH, 20, 20);

            gc.setStroke(Color.web("#cbd5e1"));
            gc.setLineWidth(1.0);
            gc.strokeRoundRect(lx - pillW / 2.0, ly - pillH / 2.0, pillW, pillH, 20, 20);

            gc.setFill(Color.web("#0f172a"));
            gc.fillText(teks, lx, ly + 3.8);
        }
    }
}