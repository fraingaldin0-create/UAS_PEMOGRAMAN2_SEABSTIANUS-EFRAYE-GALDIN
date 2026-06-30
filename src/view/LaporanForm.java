package view;

import config.Koneksi;
import dao.LogDAO;
import model.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.print.*;
import java.sql.*;
import java.text.NumberFormat;
import java.util.Locale;

public class LaporanForm extends JFrame {

    private final User userLogin;
    private final LogDAO logDAO = new LogDAO();
    private DefaultTableModel tableModel;
    private JTable tabel;

    public LaporanForm(User user) {
        this.userLogin = user;
        initUI();
        loadData();
    }

    private void initUI() {
        setTitle("LaptopMart - Laporan Produk");
        setSize(900, 580);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(26, 82, 118));
        header.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        JPanel headerLeft = new JPanel(new GridLayout(2, 1));
        headerLeft.setOpaque(false);
        JLabel judul = new JLabel("Laporan Data Produk LaptopMart");
        judul.setFont(new Font("Segoe UI", Font.BOLD, 18));
        judul.setForeground(Color.WHITE);
        JLabel sub = new JLabel("Cetak atau export data produk");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        sub.setForeground(new Color(174, 214, 241));
        headerLeft.add(judul);
        headerLeft.add(sub);

        JPanel headerRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        headerRight.setOpaque(false);

        JButton btnCetak = buatTombol("Cetak/Print", new Color(39, 174, 96));
        JButton btnKembali = buatTombol("Kembali", new Color(192, 57, 43));

        headerRight.add(btnCetak);
        headerRight.add(btnKembali);

        header.add(headerLeft, BorderLayout.WEST);
        header.add(headerRight, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // INFO PANEL
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        infoPanel.setBackground(new Color(236, 240, 241));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        JLabel lblToko = new JLabel("Toko: LaptopMart");
        lblToko.setFont(new Font("Segoe UI", Font.BOLD, 13));
        JLabel lblDibuat = new JLabel("Dibuat oleh: " + userLogin.getNama());
        lblDibuat.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        JLabel lblTanggal = new JLabel("Tanggal: " + new java.util.Date());
        lblTanggal.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        infoPanel.add(lblToko);
        infoPanel.add(new JLabel("|"));
        infoPanel.add(lblDibuat);
        infoPanel.add(new JLabel("|"));
        infoPanel.add(lblTanggal);
        add(infoPanel, BorderLayout.AFTER_LAST_LINE);

        // TABEL
        String[] kolom = {"No", "Nama Produk", "Merek", "Harga", "Stok", "Spesifikasi"};
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabel = new JTable(tableModel);
        tabel.setRowHeight(28);
        tabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabel.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabel.getTableHeader().setBackground(new Color(26, 82, 118));
        tabel.getTableHeader().setForeground(Color.WHITE);
        tabel.setGridColor(new Color(220, 220, 220));
        tabel.setShowHorizontalLines(true);
        tabel.getColumnModel().getColumn(0).setMaxWidth(40);
        tabel.getColumnModel().getColumn(2).setPreferredWidth(80);
        tabel.getColumnModel().getColumn(3).setPreferredWidth(110);
        tabel.getColumnModel().getColumn(4).setMaxWidth(55);

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        tablePanel.add(new JScrollPane(tabel), BorderLayout.CENTER);

        // TOTAL PANEL
        JPanel totalPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 8));
        totalPanel.setBackground(new Color(236, 240, 241));
        JLabel lblTotal = new JLabel();
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 13));
        totalPanel.add(lblTotal);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(tablePanel, BorderLayout.CENTER);
        centerPanel.add(totalPanel, BorderLayout.SOUTH);
        add(centerPanel, BorderLayout.CENTER);

        // Pasang infoPanel di posisi yang benar
        remove(infoPanel);
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(header, BorderLayout.NORTH);
        wrapper.add(infoPanel, BorderLayout.SOUTH);
        remove(header);
        add(wrapper, BorderLayout.NORTH);

        // STATUS
        JLabel lblStatus = new JLabel("  Siap dicetak");
        lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblStatus.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        add(lblStatus, BorderLayout.SOUTH);

        // EVENTS
        btnCetak.addActionListener(e -> cetakLaporan(lblTotal));
        btnKembali.addActionListener(e -> {
            new DashboardForm(userLogin).setVisible(true);
            this.dispose();
        });
    }

    private void loadData() {
        tableModel.setRowCount(0);
        NumberFormat nf = NumberFormat.getInstance(new Locale("id","ID"));
        String sql = "SELECT * FROM produk ORDER BY id ASC";
        int no = 1;
        try (Connection con = Koneksi.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                tableModel.addRow(new Object[]{
                    no++,
                    rs.getString("nama_produk"),
                    rs.getString("merek"),
                    "Rp " + nf.format(rs.getDouble("harga")),
                    rs.getInt("stok"),
                    rs.getString("spesifikasi")
                });
            }
        } catch (SQLException e) {
            System.out.println("Error load laporan: " + e.getMessage());
        }
    }

    private void cetakLaporan(JLabel lblTotal) {
        PrinterJob job = PrinterJob.getPrinterJob();
        job.setJobName("Laporan Produk LaptopMart");

        job.setPrintable((graphics, pageFormat, pageIndex) -> {
            if (pageIndex > 0) return Printable.NO_SUCH_PAGE;

            Graphics2D g2 = (Graphics2D) graphics;
            g2.translate(pageFormat.getImageableX(), pageFormat.getImageableY());

            double scaleX = pageFormat.getImageableWidth() / tabel.getWidth();
            double scaleY = pageFormat.getImageableHeight() / tabel.getHeight();
            double scale = Math.min(scaleX, scaleY);
            g2.scale(scale, scale);

            // Judul
            g2.setFont(new Font("Segoe UI", Font.BOLD, 16));
            g2.setColor(new Color(26, 82, 118));
            g2.drawString("LAPORAN DATA PRODUK - LAPTOPMART", 10, 20);

            g2.setFont(new Font("Segoe UI", Font.PLAIN, 10));
            g2.setColor(Color.BLACK);
            g2.drawString("Dibuat oleh: " + userLogin.getNama() +
                "   |   Tanggal: " + new java.util.Date(), 10, 35);

            g2.translate(0, 50);
            tabel.print(g2);

            return Printable.PAGE_EXISTS;
        });

        boolean doPrint = job.printDialog();
        if (doPrint) {
            try {
                job.print();
                logDAO.tambahLog(userLogin.getUsername(), "Cetak laporan produk");
                JOptionPane.showMessageDialog(this, "Laporan berhasil dicetak!");
            } catch (PrinterException e) {
                JOptionPane.showMessageDialog(this, "Gagal cetak: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private JButton buatTombol(String t, Color c) {
        JButton b = new JButton(t);
        b.setBackground(c); b.setForeground(Color.black);
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setFocusPainted(false); b.setBorderPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }
}