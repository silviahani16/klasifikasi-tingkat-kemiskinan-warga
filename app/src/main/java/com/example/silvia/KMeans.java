package com.example.silvia;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class KMeans {
    private int k;
    private List<double[]> data;
    private List<double[]> centroids;

    public KMeans(int k, List<double[]> data) {
        this.k = k;
        this.data = data;
        this.centroids = new ArrayList<>();
    }

    public int[] run() {
        if (data == null || data.isEmpty()) return new int[0];

        // Gunakan seed tetap agar hasil selalu sama
        Random rand = new Random(12345);

        // Inisialisasi centroid
        for (int i = 0; i < k; i++) {
            centroids.add(data.get(rand.nextInt(data.size())));
        }

        int[] labels = new int[data.size()];
        boolean changed;

        do {
            changed = false;

            // Assign labels berdasarkan jarak terdekat
            for (int i = 0; i < data.size(); i++) {
                double minDist = Double.MAX_VALUE;
                int label = 0;
                for (int j = 0; j < k; j++) {
                    double dist = euclideanDistance(data.get(i), centroids.get(j));
                    if (dist < minDist) {
                        minDist = dist;
                        label = j;
                    }
                }
                if (labels[i] != label) {
                    labels[i] = label;
                    changed = true;
                }
            }

            // Update centroid berdasarkan rata-rata cluster
            for (int j = 0; j < k; j++) {
                double[] sum = new double[data.get(0).length];
                int count = 0;
                for (int i = 0; i < data.size(); i++) {
                    if (labels[i] == j) {
                        for (int d = 0; d < sum.length; d++)
                            sum[d] += data.get(i)[d];
                        count++;
                    }
                }
                if (count > 0) {
                    for (int d = 0; d < sum.length; d++)
                        sum[d] /= count;
                    centroids.set(j, sum);
                }
            }

        } while (changed);

        // Mengurutkan cluster berdasarkan rata-rata pendapatan
        Map<Integer, Double> avgPendapatanPerCluster = new HashMap<>();
        for (int j = 0; j < k; j++) {
            double total = 0;
            int count = 0;
            for (int i = 0; i < data.size(); i++) {
                if (labels[i] == j) {
                    total += data.get(i)[0]; // indeks 0 = pendapatan
                    count++;
                }
            }
            avgPendapatanPerCluster.put(j, count == 0 ? Double.MAX_VALUE : total / count);
        }

        // Buat mapping label lama → label baru (0 = termiskin, k-1 = mampu)
        List<Integer> sortedLabels = new ArrayList<>(avgPendapatanPerCluster.keySet());
        sortedLabels.sort((a, b) -> Double.compare(avgPendapatanPerCluster.get(a), avgPendapatanPerCluster.get(b)));

        int[] newLabels = new int[labels.length];
        for (int i = 0; i < labels.length; i++) {
            newLabels[i] = sortedLabels.indexOf(labels[i]);
        }

        return newLabels;
    }

    // Hitung jarak Euclidean
    private double euclideanDistance(double[] a, double[] b) {
        double sum = 0;
        for (int i = 0; i < a.length; i++)
            sum += Math.pow(a[i] - b[i], 2);
        return Math.sqrt(sum);
    }
}
