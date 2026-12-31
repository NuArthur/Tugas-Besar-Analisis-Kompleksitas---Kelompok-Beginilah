package com.mycompany.searchingdatagame;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.*;

public class Benchmark {

    static final int[] SIZES = {100, 200, 400, 600, 800, 1000};
    static final String[] LABELS = {
        "Linear best", "Linear average", "Linear worst",
        "Binary best", "Binary average", "Binary worst"};
    static long sink; // agar pencarian tidak dihapus oleh optimasi Java

    public static void main(String[] args) throws IOException {
        List<String[]> all = new ArrayList<>();
        List<String> lines = Files.readAllLines(Paths.get("vgsales.csv"), StandardCharsets.UTF_8);
        for (String line : lines.subList(1, lines.size())) {
            String[] k = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);
            all.add(new String[]{k[1].replace("\"", "")});
        }

        // Pemanasan JVM supaya ukuran pertama tidak terlihat lambat
        for (int i = 0; i < 3; i++) {
            for (int n : SIZES) {
                run(all.subList(0, n));
                sortTime(all.subList(0, n));
            }
        }

        // Ukur 7 putaran lalu ambil median, supaya lonjakan sesaat tidak terpakai
        double[][][][] rounds = new double[7][SIZES.length][][];
        double[][] sorting = new double[SIZES.length][7];
        for (int i = 0; i < 7; i++) {
            for (int s = 0; s < SIZES.length; s++) {
                rounds[i][s] = run(all.subList(0, SIZES[s]));
                sorting[s][i] = sortTime(all.subList(0, SIZES[s]));
            }
        }

        double[][] time = new double[6][SIZES.length];
        StringBuilder csv = new StringBuilder("n,skenario,waktu_ns,perbandingan,sorting_ns\n");
        for (int s = 0; s < SIZES.length; s++) {
            Arrays.sort(sorting[s]);
            for (int c = 0; c < 6; c++) {
                double[] t = new double[7];
                for (int i = 0; i < 7; i++) {
                    t[i] = rounds[i][s][c][0];
                }
                Arrays.sort(t);
                time[c][s] = t[3];
                String row = String.format(Locale.US, "%d,%s,%.1f,%.1f,%.0f",
                        SIZES[s], LABELS[c], t[3], rounds[0][s][c][1], sorting[s][3]);
                csv.append(row).append('\n');
                System.out.println(row);
            }
        }
        Files.write(Paths.get("hasil_uji.csv"), csv.toString().getBytes(StandardCharsets.UTF_8));

        BufferedImage chart = drawChart(time);
        ImageIO.write(chart, "png", new File("grafik.png"));
        if (!GraphicsEnvironment.isHeadless()) {
            JOptionPane.showMessageDialog(null, new JLabel(new ImageIcon(chart)),
                    "Hasil Uji", JOptionPane.PLAIN_MESSAGE);
        }
    }

    // Hasil: [skenario][0 = waktu ns, 1 = jumlah perbandingan]
    static double[][] run(List<String[]> data) {
        double[][] out = new double[6][];
        SearchStrategy[] strategies = {new LinearSearch(), new BinarySearch()};
        for (int a = 0; a < 2; a++) {
            List<String[]> prepared = strategies[a].prepare(data); // sorting tidak ikut diukur

            // Best case: nama yang ada dengan jumlah perbandingan paling sedikit
            String[] best = {prepared.get(0)[0]};
            int fewest = strategies[a].search(prepared, best[0])[1];
            for (String[] row : prepared) {
                int count = strategies[a].search(prepared, row[0])[1];
                if (count < fewest) {
                    fewest = count;
                    best[0] = row[0];
                }
            }

            String[] average = new String[prepared.size()]; // setiap data dicari sekali
            for (int i = 0; i < average.length; i++) {
                average[i] = prepared.get(i)[0];
            }
            Collections.shuffle(Arrays.asList(average), new Random(42));
            // Worst case: nama yang tidak ada dan urutannya sebelum semua nama
            String[] worst = {"\u0001 tidak ada"};

            out[a * 3] = measure(strategies[a], prepared, best);
            out[a * 3 + 1] = measure(strategies[a], prepared, average);
            out[a * 3 + 2] = measure(strategies[a], prepared, worst);
        }
        return out;
    }

    static double[] measure(SearchStrategy strategy, List<String[]> data, String[] targets) {
        int repeat = 10000;
        double[] times = new double[7];
        long comparisons = 0;
        for (int t = 0; t < times.length; t++) {
            comparisons = 0;
            long start = System.nanoTime();
            for (int i = 0; i < repeat; i++) {
                int[] r = strategy.search(data, targets[i % targets.length]);
                sink += r[0];
                comparisons += r[1];
            }
            times[t] = (System.nanoTime() - start) / (double) repeat;
        }
        Arrays.sort(times); // ambil median
        return new double[]{times[3], comparisons / (double) repeat};
    }

    static double sortTime(List<String[]> data) {
        long[] times = new long[31];
        SearchStrategy binary = new BinarySearch();
        for (int i = 0; i < times.length; i++) {
            long start = System.nanoTime();
            sink += binary.prepare(data).size();
            times[i] = System.nanoTime() - start;
        }
        Arrays.sort(times);
        return times[15];
    }

    static BufferedImage drawChart(double[][] time) {
        int w = 900, h = 520, left = 90, right = 180, top = 50, bottom = 60;
        BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, w, h);

        double min = Double.MAX_VALUE, max = 0;
        for (double[] line : time) {
            for (double v : line) {
                min = Math.min(min, v);
                max = Math.max(max, v);
            }
        }
        int lo = (int) Math.floor(Math.log10(min)), hi = (int) Math.ceil(Math.log10(max));
        int pw = w - left - right, ph = h - top - bottom;

        g.setColor(Color.BLACK);
        g.drawString("Waktu eksekusi vs ukuran data (skala logaritmik)", left, 25);
        g.drawString("Waktu (ns)", 15, top - 10);
        g.drawString("Ukuran data (n)", left + pw / 2 - 40, h - 15);
        for (int p = lo; p <= hi; p++) {
            int y = top + ph - (p - lo) * ph / (hi - lo);
            g.setColor(Color.LIGHT_GRAY);
            g.drawLine(left, y, left + pw, y);
            g.setColor(Color.BLACK);
            g.drawString(String.valueOf(Math.pow(10, p)), 30, y + 5);
        }
        for (int n : SIZES) {
            int x = left + (n - 100) * pw / 900;
            g.drawString(String.valueOf(n), x - 10, top + ph + 20);
        }

        Color[] colors = {Color.GREEN.darker(), Color.ORANGE, Color.RED,
            Color.CYAN.darker(), Color.BLUE, Color.MAGENTA};
        g.setStroke(new BasicStroke(2));
        for (int c = 0; c < 6; c++) {
            g.setColor(colors[c]);
            int px = 0, py = 0;
            for (int s = 0; s < SIZES.length; s++) {
                int x = left + (SIZES[s] - 100) * pw / 900;
                int y = top + ph - (int) ((Math.log10(time[c][s]) - lo) / (hi - lo) * ph);
                g.fillOval(x - 3, y - 3, 7, 7);
                if (s > 0) {
                    g.drawLine(px, py, x, y);
                }
                px = x;
                py = y;
            }
            g.fillRect(w - right + 30, top + c * 25, 14, 14);
            g.setColor(Color.BLACK);
            g.drawString(LABELS[c], w - right + 50, top + c * 25 + 12);
        }
        g.dispose();
        return img;
    }
}
