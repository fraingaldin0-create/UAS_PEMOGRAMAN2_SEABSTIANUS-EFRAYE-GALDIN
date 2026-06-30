package controller;

import dao.ProdukDAO;
import model.Produk;
import java.util.List;

public class ProdukController {
    private ProdukDAO dao = new ProdukDAO();

    public boolean tambah(Produk p) { return dao.tambah(p); }
    public List<Produk> getAll() { return dao.getAll(); }
    public boolean update(Produk p) { return dao.update(p); }
    public boolean hapus(int id) { return dao.hapus(id); }
    public List<Produk> cari(String keyword) { return dao.cari(keyword); }
}