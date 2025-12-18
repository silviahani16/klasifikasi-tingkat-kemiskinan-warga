package com.example.silvia;

public class Warga {
    private String nama;
    private double pendapatan;
    private double pengeluaran;
    private int aset;
    private int cluster;

    public Warga(String nama, double pendapatan, double pengeluaran, int aset) {
        if (pendapatan < 0 || pengeluaran < 0 || aset < 0)
            throw new IllegalArgumentException("Nilai tidak boleh negatif");
        this.nama = nama;
        this.pendapatan = pendapatan;
        this.pengeluaran = pengeluaran;
        this.aset = aset;
        this.cluster = -1; // default sebelum clustering
    }

    public double[] toArray() {
        return new double[]{pendapatan, pengeluaran, aset};
    }

    // Getter & Setter
    public String getNama() { return nama; }
    public double getPendapatan() { return pendapatan; }
    public double getPengeluaran() { return pengeluaran; }
    public int getAset() { return aset; }
    public int getCluster() { return cluster; }
    public void setCluster(int cluster) { this.cluster = cluster; }

    @Override
    public String toString() {
        return nama + " | Pendapatan: " + pendapatan + " | Pengeluaran: " + pengeluaran +
                " | Aset: " + aset + " | Cluster: " + cluster;
    }
}
