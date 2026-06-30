package dao;

import config.Koneksi;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LogDAO {

    public void tambahLog(String username, String aktivitas) {
        String sql = "INSERT INTO log_aktivitas (username, aktivitas) VALUES (?,?)";
        try (Connection con = Koneksi.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, aktivitas);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error log: " + e.getMessage());
        }
    }

    public List<String[]> getAll() {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT * FROM log_aktivitas ORDER BY waktu DESC LIMIT 100";
        try (Connection con = Koneksi.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new String[]{
                    String.valueOf(rs.getInt("id")),
                    rs.getString("username"),
                    rs.getString("aktivitas"),
                    rs.getString("waktu")
                });
            }
        } catch (SQLException e) {
            System.out.println("Error getAll log: " + e.getMessage());
        }
        return list;
    }
}