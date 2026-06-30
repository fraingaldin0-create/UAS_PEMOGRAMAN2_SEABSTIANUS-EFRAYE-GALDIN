package controller;

import dao.KategoriDAO;
import model.Kategori;
import java.util.List;

public class KategoriController {
    private final KategoriDAO dao = new KategoriDAO();

    public boolean tambah(Kategori k) { return dao.tambah(k); }
    public List<Kategori> getAll() { return dao.getAll(); }
    public boolean update(Kategori k) { return dao.update(k); }
    public boolean hapus(int id) { return dao.hapus(id); }
}