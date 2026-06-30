package model;

public class Produk {
    private int id;
    private String namaProduk;
    private String merek;
    private double harga;
    private int stok;
    private String spesifikasi;

    public Produk() {}

    public Produk(int id, String namaProduk, String merek, double harga, int stok, String spesifikasi) {
        this.id = id;
        this.namaProduk = namaProduk;
        this.merek = merek;
        this.harga = harga;
        this.stok = stok;
        this.spesifikasi = spesifikasi;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNamaProduk() { return namaProduk; }
    public void setNamaProduk(String n) { this.namaProduk = n; }
    public String getMerek() { return merek; }
    public void setMerek(String m) { this.merek = m; }
    public double getHarga() { return harga; }
    public void setHarga(double h) { this.harga = h; }
    public int getStok() { return stok; }
    public void setStok(int s) { this.stok = s; }
    public String getSpesifikasi() { return spesifikasi; }
    public void setSpesifikasi(String s) { this.spesifikasi = s; }
}