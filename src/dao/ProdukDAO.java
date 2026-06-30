package dao;

import config.Koneksi;
import model.Produk;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProdukDAO {

    public boolean tambah(Produk p) {
        String sql = "INSERT INTO produk (nama_produk, merek, harga, stok, spesifikasi) VALUES (?,?,?,?,?)";
        try (Connection con = Koneksi.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNamaProduk());
            ps.setString(2, p.getMerek());
            ps.setDouble(3, p.getHarga());
            ps.setInt(4, p.getStok());
            ps.setString(5, p.getSpesifikasi());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error tambah: " + e.getMessage());
            return false;
        }
    }

    public List<Produk> getAll() {
        List<Produk> list = new ArrayList<>();
        String sql = "SELECT * FROM produk ORDER BY id DESC";
        try (Connection con = Koneksi.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Produk(
                    rs.getInt("id"),
                    rs.getString("nama_produk"),
                    rs.getString("merek"),
                    rs.getDouble("harga"),
                    rs.getInt("stok"),
                    rs.getString("spesifikasi")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error getAll: " + e.getMessage());
        }
        return list;
    }

    public boolean update(Produk p) {
        String sql = "UPDATE produk SET nama_produk=?, merek=?, harga=?, stok=?, spesifikasi=? WHERE id=?";
        try (Connection con = Koneksi.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNamaProduk());
            ps.setString(2, p.getMerek());
            ps.setDouble(3, p.getHarga());
            ps.setInt(4, p.getStok());
            ps.setString(5, p.getSpesifikasi());
            ps.setInt(6, p.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error update: " + e.getMessage());
            return false;
        }
    }

    public boolean hapus(int id) {
        String sql = "DELETE FROM produk WHERE id=?";
        try (Connection con = Koneksi.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error hapus: " + e.getMessage());
            return false;
        }
    }

    public List<Produk> cari(String keyword) {
        List<Produk> list = new ArrayList<>();
        String sql = "SELECT * FROM produk WHERE nama_produk LIKE ? OR merek LIKE ?";
        try (Connection con = Koneksi.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Produk(
                    rs.getInt("id"),
                    rs.getString("nama_produk"),
                    rs.getString("merek"),
                    rs.getDouble("harga"),
                    rs.getInt("stok"),
                    rs.getString("spesifikasi")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error cari: " + e.getMessage());
        }
        return list;
    }
}