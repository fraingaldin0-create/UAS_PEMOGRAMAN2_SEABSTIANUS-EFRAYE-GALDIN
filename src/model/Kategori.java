package model;

public class Kategori {
    private int id;
    private String namaKategori;
    private String keterangan;

    public Kategori() {}

    public Kategori(int id, String namaKategori, String keterangan) {
        this.id = id;
        this.namaKategori = namaKategori;
        this.keterangan = keterangan;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNamaKategori() { return namaKategori; }
    public void setNamaKategori(String namaKategori) { this.namaKategori = namaKategori; }
    public String getKeterangan() { return keterangan; }
    public void setKeterangan(String keterangan) { this.keterangan = keterangan; }

    @Override
    public String toString() { return namaKategori; }
}