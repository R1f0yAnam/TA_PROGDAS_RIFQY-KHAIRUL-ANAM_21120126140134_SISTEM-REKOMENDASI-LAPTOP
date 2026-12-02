package org.example;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Tooltip;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

public class LaptopImageLoader {

    private static final String USER_AGENT =
            "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 "
                    + "(KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36";

    private static final HttpClient HTTP_CLIENT = HttpClient.newBuilder()
            .followRedirects(HttpClient.Redirect.NORMAL)
            .connectTimeout(Duration.ofSeconds(6))
            .build();

    private static final ExecutorService EXECUTOR = Executors.newFixedThreadPool(4, r -> {
        Thread t = new Thread(r, "laptop-img-loader");
        t.setDaemon(true);
        return t;
    });

    private static final Map<String, Image> MEMORY_CACHE = new ConcurrentHashMap<>();
    private static final Map<String, Boolean> FAILED_CACHE = new ConcurrentHashMap<>();
    private static final Path DISK_CACHE_DIR = Paths.get("cache_gambar");

    private static final Pattern META_OG_1 = Pattern.compile(
            "<meta[^>]+(?:property|name)\\s*=\\s*[\"'](?:og:image|twitter:image)[\"'][^>]+content\\s*=\\s*[\"']([^\"']+)[\"']",
            Pattern.CASE_INSENSITIVE
    );
    private static final Pattern META_OG_2 = Pattern.compile(
            "<meta[^>]+content\\s*=\\s*[\"']([^\"']+)[\"'][^>]+(?:property|name)\\s*=\\s*[\"'](?:og:image|twitter:image)[\"']",
            Pattern.CASE_INSENSITIVE
    );

    public static StackPane buatThumbnailLaptop(Laptop lp, double width, double height) {
        String urlResmi = getUrlHalamanResmi(lp);
        String cacheKey = buatCacheKey(urlResmi);
        return bangunKotakGambar(cacheKey, urlResmi, lp.getTipe(), lp.getMerk(), lp.getNama(), width, height);
    }

    public static StackPane buatPreviewTipe(String tipe, double width, double height) {
        String urlResmi = getUrlResmiByTipe(tipe);
        String cacheKey = buatCacheKey(urlResmi);
        String merkLabel = getLabelSumberTipe(tipe);
        return bangunKotakGambar(cacheKey, urlResmi, tipe, merkLabel, "Model " + tipe, width, height);
    }

    private static StackPane bangunKotakGambar(String cacheKey, String urlHalamanResmi, String tipe,
                                               String merk, String judulTooltip, double width, double height) {
        StackPane frame = new StackPane();
        frame.setPrefSize(width, height);
        frame.setMinSize(width, height);
        frame.setMaxSize(width, height);
        frame.setAlignment(Pos.CENTER);
        frame.setStyle("-fx-background-color: #0f172a; -fx-background-radius: 10; "
                + "-fx-border-color: #334155; -fx-border-radius: 10;");

        Canvas fallback = gambarSiluetTipe(tipe, merk, width - 4, height - 4);
        frame.getChildren().add(fallback);

        ImageView imgView = new ImageView();
        imgView.setFitWidth(width - 4);
        imgView.setFitHeight(height - 4);
        imgView.setPreserveRatio(true);
        imgView.setSmooth(true);

        Rectangle clip = new Rectangle(width - 4, height - 4);
        clip.setArcWidth(14);
        clip.setArcHeight(14);
        imgView.setClip(clip);

        Tooltip tip = new Tooltip(judulTooltip + "\nSumber resmi: " + urlHalamanResmi);
        Tooltip.install(frame, tip);

        Image cached = MEMORY_CACHE.get(cacheKey);
        if (cached != null) {
            tampilkanGambarDiFrame(frame, imgView, cached);
            return frame;
        }

        if (!FAILED_CACHE.containsKey(cacheKey)) {
            EXECUTOR.submit(() -> {
                Image hasil = muatGambarAsync(cacheKey, tipe, urlHalamanResmi);
                if (hasil != null && !hasil.isError() && hasil.getWidth() > 0) {
                    MEMORY_CACHE.put(cacheKey, hasil);
                    Platform.runLater(() -> tampilkanGambarDiFrame(frame, imgView, hasil));
                } else {
                    FAILED_CACHE.put(cacheKey, Boolean.TRUE);
                }
            });
        }

        return frame;
    }

    private static void tampilkanGambarDiFrame(StackPane frame, ImageView imgView, Image img) {
        imgView.setImage(img);
        frame.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 10; "
                + "-fx-border-color: #cbd5e1; -fx-border-radius: 10;");
        frame.getChildren().setAll(imgView);
    }

    private static Image muatGambarAsync(String cacheKey, String tipe, String urlHalamanResmi) {
        String slugTipe = tipe.toLowerCase(Locale.ROOT).replace(" ", "-");
        Image lokal = muatDariResources("/images/" + slugTipe + ".png");
        if (lokal == null) {
            lokal = muatDariResources("/images/" + slugTipe + ".jpg");
        }
        if (lokal != null) {
            return lokal;
        }

        try {
            Path fileCache = DISK_CACHE_DIR.resolve(cacheKey + ".img");
            if (Files.exists(fileCache)) {
                byte[] bytes = Files.readAllBytes(fileCache);
                Image img = decodeJavaFxImage(bytes);
                if (img != null) {
                    return img;
                }
            }
        } catch (Exception ignored) {
        }

        try {
            HttpRequest pageReq = HttpRequest.newBuilder()
                    .uri(URI.create(urlHalamanResmi))
                    .timeout(Duration.ofSeconds(7))
                    .header("User-Agent", USER_AGENT)
                    .header("Accept", "text/html,application/xhtml+xml")
                    .GET()
                    .build();

            HttpResponse<String> pageRes = HTTP_CLIENT.send(pageReq, HttpResponse.BodyHandlers.ofString());
            if (pageRes.statusCode() < 200 || pageRes.statusCode() >= 400) {
                return null;
            }

            String imgUrl = ekstrakUrlGambarDariHtml(pageRes.body(), pageRes.uri());
            if (imgUrl == null || imgUrl.isEmpty()) {
                return null;
            }

            HttpRequest imgReq = HttpRequest.newBuilder()
                    .uri(URI.create(imgUrl))
                    .timeout(Duration.ofSeconds(8))
                    .header("User-Agent", USER_AGENT)
                    .header("Accept", "image/png,image/jpeg,image/*;q=0.8")
                    .GET()
                    .build();

            HttpResponse<byte[]> imgRes = HTTP_CLIENT.send(imgReq, HttpResponse.BodyHandlers.ofByteArray());
            if (imgRes.statusCode() >= 200 && imgRes.statusCode() < 300) {
                byte[] bytes = imgRes.body();
                Image decoded = decodeJavaFxImage(bytes);
                if (decoded != null) {
                    simpanKeDiskCache(cacheKey, bytes);
                    return decoded;
                }
            }
        } catch (Exception ignored) {
        }

        return null;
    }

    private static Image muatDariResources(String resourcePath) {
        try (InputStream is = LaptopImageLoader.class.getResourceAsStream(resourcePath)) {
            if (is != null) {
                Image img = new Image(is, 280, 200, true, true);
                if (!img.isError() && img.getWidth() > 0) {
                    return img;
                }
            }
        } catch (Exception ignored) {
        }
        return null;
    }

    private static Image decodeJavaFxImage(byte[] bytes) {
        if (bytes == null || bytes.length < 32) {
            return null;
        }
        if (bytes.length > 12 && bytes[0] == 'R' && bytes[1] == 'I' && bytes[2] == 'F' && bytes[3] == 'F'
                && bytes[8] == 'W' && bytes[9] == 'E' && bytes[10] == 'B' && bytes[11] == 'P') {
            return null;
        }
        try {
            Image img = new Image(new ByteArrayInputStream(bytes), 300, 210, true, true);
            if (!img.isError() && img.getWidth() > 0) {
                return img;
            }
        } catch (Exception ignored) {
        }
        return null;
    }

    private static void simpanKeDiskCache(String cacheKey, byte[] bytes) {
        try {
            Files.createDirectories(DISK_CACHE_DIR);
            Files.write(DISK_CACHE_DIR.resolve(cacheKey + ".img"), bytes);
        } catch (Exception ignored) {
        }
    }

    private static String ekstrakUrlGambarDariHtml(String html, URI baseUri) {
        if (html == null || html.isEmpty()) {
            return null;
        }
        Matcher m1 = META_OG_1.matcher(html);
        String raw = m1.find() ? m1.group(1) : null;
        if (raw == null) {
            Matcher m2 = META_OG_2.matcher(html);
            if (m2.find()) {
                raw = m2.group(1);
            }
        }
        if (raw == null) {
            return null;
        }
        raw = raw.replace("&amp;", "&").trim();
        try {
            return baseUri.resolve(raw).toString();
        } catch (Exception e) {
            return raw;
        }
    }

    private static String buatCacheKey(String url) {
        return "img_" + Integer.toHexString(url.hashCode());
    }

    public static String getUrlHalamanResmi(Laptop lp) {
        String n = lp.getNama().toLowerCase(Locale.ROOT);
        String m = lp.getMerk().toLowerCase(Locale.ROOT);

        if (n.contains("dgx spark")) return "https://www.nvidia.com/en-us/products/workstations/dgx-spark/";
        if (n.contains("proart p16 h7607") || n.contains("proart p14")) return "https://www.asus.com/laptops/for-creators/proart/proart-p16-h7607/";
        if (n.contains("proart")) return "https://www.asus.com/laptops/for-creators/proart/proart-p16-h7606/";
        if (n.contains("zephyrus")) return "https://rog.asus.com/id/laptops/rog-zephyrus/rog-zephyrus-g16-2026/";
        if (n.contains("strix scar") || n.contains("tuf")) return "https://rog.asus.com/laptops/rog-strix/rog-strix-scar-18-2026/";
        if (n.contains("expertbook")) return "https://www.asus.com/id/laptops/for-work/expertbook/";
        if (n.contains("zenbook")) return "https://www.asus.com/laptops/for-home/zenbook/asus-zenbook-14-oled-ux3405/";
        if (n.contains("vivobook") || n.contains("gaming k16")) return "https://www.asus.com/laptops/for-home/vivobook/";
        if (n.contains("macbook pro")) return "https://www.apple.com/macbook-pro/";
        if (n.contains("macbook air") || m.equals("apple")) return "https://www.apple.com/macbook-air/";
        if (n.contains("legion")) return "https://www.lenovo.com/id/id/c/laptops/legion-laptops/";
        if (n.contains("thinkpad") || n.contains("thinkbook")) return "https://www.lenovo.com/id/id/p/laptops/thinkpad/thinkpadp/thinkpad-p16-16-inch-intel/len101t0041";
        if (n.contains("yoga") || n.contains("flex")) return "https://www.lenovo.com/id/id/p/laptops/yoga/yoga-2-in-1-series/lenovo-yoga-9i-2-in-1-gen-9-14-inch-intel/len101y0043";
        if (m.equals("lenovo")) return "https://www.lenovo.com/id/id/laptops/";
        if (m.equals("alienware") || n.contains("alienware")) return "https://www.dell.com/en-us/gaming/alienware";
        if (n.contains("xps")) return "https://www.dell.com/en-us/shop/dell-laptops/scr/laptops/appref=xps-product-line";
        if (n.contains("precision")) return "https://www.dell.com/en-us/shop/dell-laptops/scr/laptops/appref=precision-product-line";
        if (m.equals("dell")) return "https://www.dell.com/en-us/shop/dell-laptops/scr/laptops";
        if (m.equals("huawei")) return "https://consumer.huawei.com/id/laptops/";
        if (m.equals("samsung")) return "https://www.samsung.com/us/computing/galaxy-books/";
        if (m.equals("lg")) return "https://www.lg.com/us/laptops";
        if (n.contains("aorus") || m.equals("gigabyte")) return "https://www.gigabyte.com/Laptop";
        if (m.equals("infinix")) return "https://id.infinixmobility.com/laptops";
        if (m.equals("tecno")) return "https://www.tecno-mobile.com/id/laptops/";
        if (m.equals("zyrex")) return "https://zyrex.com/";
        if (m.equals("honor")) return "https://www.honor.com/global/laptops/";
        if (m.equals("xiaomi")) return "https://www.mi.co.id/";
        if (m.equals("framework")) return "https://frame.work/";
        if (m.equals("colorful")) return "https://en.colorful.cn/";
        if (m.equals("chuwi")) return "https://www.chuwi.com/";
        if (m.equals("dynabook")) return "https://asia.dynabook.com/";
        if (m.equals("advan")) return "https://www.advandigital.com/";
        if (m.equals("axioo")) return "https://axiooworld.com/";
        if (n.contains("raider") || n.contains("titan") || m.equals("msi")) return "https://id.msi.com/Laptop/Raider-18-HX-AI-A2XWX";
        if (n.contains("blade") || m.equals("razer")) return "https://www.razer.com/gaming-laptops/razer-blade-18";
        if (n.contains("nitro") || n.contains("predator")) return "https://www.acer.com/id-id/laptops/nitro/nitro-v-15";
        if (n.contains("swift") || m.equals("acer")) return "https://www.acer.com/id-id/laptops/swift/swift-go-14-ai-intel";
        if (n.contains("omen")) return "https://www.hp.com/id-id/gaming-pc/laptops.html";
        if (n.contains("zbook") || n.contains("elitebook")) return "https://www.hp.com/id-id/workstations/zbook-fury.html";
        if (n.contains("victus") || m.equals("hp")) return "https://www.hp.com/id-id/gaming-pc/laptops/2022-victus-15-intel.html";
        if (m.equals("microsoft")) return "https://www.microsoft.com/en-us/surface";

        return getUrlResmiByTipe(lp.getTipe());
    }

    public static String getUrlResmiByTipe(String tipe) {
        if (tipe == null) return "https://www.asus.com/laptops/for-home/zenbook/asus-zenbook-14-oled-ux3405/";
        switch (tipe) {
            case "Entry-Level":
                return "https://www.asus.com/laptops/for-home/vivobook/";
            case "Ultrabook":
                return "https://www.asus.com/laptops/for-home/zenbook/asus-zenbook-14-oled-ux3405/";
            case "Bisnis":
                return "https://www.lenovo.com/id/id/p/laptops/thinkpad/thinkpadp/thinkpad-p16-16-inch-intel/len101t0041";
            case "2-in-1":
                return "https://www.lenovo.com/id/id/p/laptops/yoga/yoga-2-in-1-series/lenovo-yoga-9i-2-in-1-gen-9-14-inch-intel/len101y0043";
            case "Creator":
                return "https://www.asus.com/laptops/for-creators/proart/proart-p16-h7606/";
            case "Gaming":
                return "https://rog.asus.com/laptops/rog-strix/rog-strix-scar-18-2026/";
            case "AI Workstation":
                return "https://www.nvidia.com/en-us/products/workstations/dgx-spark/";
            default:
                return "https://www.asus.com/laptops/for-home/zenbook/asus-zenbook-14-oled-ux3405/";
        }
    }

    private static String getLabelSumberTipe(String tipe) {
        switch (tipe) {
            case "Entry-Level": return "Vivobook / Zyrex";
            case "Ultrabook": return "Zenbook / XPS";
            case "Bisnis": return "ThinkPad / EliteBook";
            case "2-in-1": return "Yoga / Fold / Surface";
            case "Creator": return "ProArt / MacBook Pro";
            case "Gaming": return "ROG / Legion / Alienware";
            case "AI Workstation": return "DGX Spark / ZBook";
            default: return "26 Brand Resmi";
        }
    }

    private static Canvas gambarSiluetTipe(String tipe, String merk, double w, double h) {
        Canvas c = new Canvas(w, h);
        GraphicsContext gc = c.getGraphicsContext2D();

        Color aksen;
        switch (tipe) {
            case "Gaming": aksen = Color.web("#ef4444"); break;
            case "AI Workstation": aksen = Color.web("#22c55e"); break;
            case "Creator": aksen = Color.web("#a855f7"); break;
            case "2-in-1": aksen = Color.web("#ec4899"); break;
            case "Bisnis": aksen = Color.web("#f59e0b"); break;
            case "Ultrabook": aksen = Color.web("#38bdf8"); break;
            default: aksen = Color.web("#64748b"); break;
        }

        gc.setFill(Color.web("#0f172a"));
        gc.fillRoundRect(0, 0, w, h, 10, 10);

        if ("AI Workstation".equals(tipe)) {
            double bw = w * 0.56;
            double bh = h * 0.34;
            double bx = (w - bw) / 2.0;
            double by = h * 0.24;
            gc.setFill(Color.web("#1e293b"));
            gc.fillRoundRect(bx, by, bw, bh, 8, 8);
            gc.setStroke(aksen);
            gc.setLineWidth(1.8);
            gc.strokeRoundRect(bx, by, bw, bh, 8, 8);
            gc.setFill(aksen);
            gc.fillRect(bx + 8, by + bh / 2.0 - 2, bw - 16, 4);
        } else if ("2-in-1".equals(tipe)) {
            double cx = w / 2.0;
            gc.setStroke(aksen);
            gc.setLineWidth(2.4);
            gc.strokePolygon(
                    new double[]{cx - w * 0.24, cx, cx + w * 0.24},
                    new double[]{h * 0.62, h * 0.18, h * 0.62},
                    3
            );
        } else {
            double sw = w * 0.64;
            double sh = h * 0.42;
            double sx = (w - sw) / 2.0;
            double sy = h * 0.16;

            gc.setFill(Color.web("#1e293b"));
            gc.fillRoundRect(sx, sy, sw, sh, 6, 6);
            gc.setStroke(aksen);
            gc.setLineWidth(1.6);
            gc.strokeRoundRect(sx, sy, sw, sh, 6, 6);

            double kw = w * 0.78;
            double kx = (w - kw) / 2.0;
            double ky = sy + sh + 2;
            gc.setFill(Color.web("#475569"));
            gc.fillRoundRect(kx, ky, kw, 6, 4, 4);

            if ("Gaming".equals(tipe)) {
                gc.setFill(aksen);
                gc.fillRect(kx + 8, ky + 2, kw - 16, 2);
            } else if ("Bisnis".equals(tipe)) {
                gc.setFill(Color.web("#ef4444"));
                gc.fillOval(w / 2.0 - 2.5, ky + 0.5, 5, 5);
            }
        }

        gc.setFill(Color.web("#e2e8f0"));
        gc.setFont(Font.font("Segoe UI", FontWeight.BOLD, Math.max(9, Math.min(11, w * 0.095))));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText(merk, w / 2.0, h - 14);

        gc.setFill(aksen);
        gc.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, Math.max(8, Math.min(9.5, w * 0.08))));
        gc.fillText(tipe, w / 2.0, h - 4);

        return c;
    }
}