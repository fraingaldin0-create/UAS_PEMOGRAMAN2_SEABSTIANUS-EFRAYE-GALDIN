package dao;

import config.Koneksi;
import model.Kategori;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KategoriDAO {

    public boolean tambah(Kategori k) {
        String sql = "INSERT INTO kategori (nama_kategori, keterangan) VALUES (?,?)";
        try (Connection con = Koneksi.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, k.getNamaKategori());
            ps.setString(2, k.getKeterangan());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error tambah kategori: " + e.getMessage());
            return false;
        }
    }

    public List<Kategori> getAll() {
        List<Kategori> list = new ArrayList<>();
        String sql = "SELECT * FROM kategori ORDER BY nama_kategori";
        try (Connection con = Koneksi.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Kategori(
                    rs.getInt("id"),
                    rs.getString("nama_kategori"),
                    rs.getString("keterangan")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error getAll kategori: " + e.getMessage());
        }
        return list;
    }

    public boolean update(Kategori k) {
        String sql = "UPDATE kategori SET nama_kategori=?, keterangan=? WHERE id=?";
        try (Connection con = Koneksi.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, k.getNamaKategori());
            ps.setString(2, k.getKeterangan());
            ps.setInt(3, k.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error update kategori: " + e.getMessage());
            return false;
        }
    }

    public boolean hapus(int id) {
        String sql = "DELETE FROM kategori WHERE id=?";
        try (Connection con = Koneksi.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error hapus kategori: " + e.getMessage());
            return false;
        }
    }
}