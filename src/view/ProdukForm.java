package view;

import controller.ProdukController;
import dao.LogDAO;
import model.Produk;
import model.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class ProdukForm extends JFrame {

    private ProdukController ctrl = new ProdukController();
    private LogDAO logDAO = new LogDAO();
    private DefaultTableModel tableModel;
    private JTable tabel;
    private int selectedId = -1;
    private User userLogin;

    private JTextField txtNama, txtMerek, txtHarga, txtStok, txtCari;
    private JTextArea txtSpesifikasi;
    private JButton btnTambah, btnUpdate, btnHapus, btnBersihkan, btnCari, btnLogout, btnDashboard;
    private JLabel lblStatus, lblUser;

    public ProdukForm(User user) {
        this.userLogin = user;
        initUI();
        loadData();
    }

    private void initUI() {
        setTitle("LaptopMart - Manajemen Produk");
        setSize(1000, 660);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(26, 82, 118));
        header.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        JPanel headerLeft = new JPanel(new GridLayout(2, 1));
        headerLeft.setOpaque(false);
        JLabel judul = new JLabel("LaptopMart - Manajemen Produk");
        judul.setFont(new Font("Segoe UI", Font.BOLD, 20));
        judul.setForeground(Color.WHITE);
        JLabel sub = new JLabel("Toko Laptop Terpercaya");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        sub.setForeground(new Color(174, 214, 241));
        headerLeft.add(judul);
        headerLeft.add(sub);

        JPanel headerRight = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        headerRight.setOpaque(false);
        lblUser = new JLabel("Login sebagai: " + userLogin.getNama());
        lblUser.setForeground(Color.WHITE);
        lblUser.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        btnDashboard = new JButton("Dashboard");
        btnDashboard.setBackground(new Color(39, 174, 96));
        btnDashboard.setForeground(Color.WHITE);
        btnDashboard.setFont(new Font("Segoe UI", Font.BOLD, 11));
        btnDashboard.setFocusPainted(false);
        btnDashboard.setBorderPainted(false);
        btnDashboard.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        btnLogout = new JButton("Logout");
        btnLogout.setBackground(new Color(192, 57, 43));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setFont(new Font("Segoe UI", Font.BOLD, 11));
        btnLogout.setFocusPainted(false);
        btnLogout.setBorderPainted(false);
        btnLogout.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        headerRight.add(lblUser);
        headerRight.add(btnDashboard);
        headerRight.add(btnLogout);

        header.add(headerLeft, BorderLayout.WEST);
        header.add(headerRight, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // FORM
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(174, 214, 241), 1),
            "Data Produk", 0, 0,
            new Font("Segoe UI", Font.BOLD, 12), new Color(26, 82, 118)));
        formPanel.setPreferredSize(new Dimension(300, 0));
        formPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 8, 5, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        gbc.gridy=0; formPanel.add(buatLabel("Nama Produk:"), gbc);
        gbc.gridy=1; txtNama = new JTextField(); formPanel.add(txtNama, gbc);
        gbc.gridy=2; formPanel.add(buatLabel("Merek:"), gbc);
        gbc.gridy=3; txtMerek = new JTextField(); formPanel.add(txtMerek, gbc);
        gbc.gridy=4; formPanel.add(buatLabel("Harga (Rp):"), gbc);
        gbc.gridy=5; txtHarga = new JTextField(); formPanel.add(txtHarga, gbc);
        gbc.gridy=6; formPanel.add(buatLabel("Stok:"), gbc);
        gbc.gridy=7; txtStok = new JTextField(); formPanel.add(txtStok, gbc);
        gbc.gridy=8; formPanel.add(buatLabel("Spesifikasi:"), gbc);
        gbc.gridy=9; gbc.ipady=70;
        txtSpesifikasi = new JTextArea();
        txtSpesifikasi.setLineWrap(true);
        txtSpesifikasi.setWrapStyleWord(true);
        formPanel.add(new JScrollPane(txtSpesifikasi), gbc);
        gbc.ipady=0;

        JPanel btnPanel = new JPanel(new GridLayout(2, 2, 6, 6));
        btnPanel.setBackground(Color.WHITE);
        btnTambah    = buatTombol("+ Tambah",  new Color(39, 174, 96));
        btnUpdate    = buatTombol("Update",    new Color(41, 128, 185));
        btnHapus     = buatTombol("Hapus",     new Color(192, 57, 43));
        btnBersihkan = buatTombol("Bersihkan", new Color(127, 140, 141));
        btnPanel.add(btnTambah); btnPanel.add(btnUpdate);
        btnPanel.add(btnHapus);  btnPanel.add(btnBersihkan);
        gbc.gridy=10; gbc.insets = new Insets(14, 8, 5, 8);
        formPanel.add(btnPanel, gbc);

        // TABEL
        JPanel tablePanel = new JPanel(new BorderLayout(5, 8));
        tablePanel.setBackground(Color.WHITE);

        JPanel searchPanel = new JPanel(new BorderLayout(6, 0));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 6, 0));
        txtCari = new JTextField();
        txtCari.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnCari = buatTombol("Cari", new Color(26, 82, 118));
        searchPanel.add(new JLabel("  Cari: "), BorderLayout.WEST);
        searchPanel.add(txtCari, BorderLayout.CENTER);
        searchPanel.add(btnCari, BorderLayout.EAST);

        String[] kolom = {"ID", "Nama Produk", "Merek", "Harga", "Stok", "Spesifikasi"};
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabel = new JTable(tableModel);
        tabel.setRowHeight(28);
        tabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabel.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabel.getTableHeader().setBackground(new Color(26, 82, 118));
        tabel.getTableHeader().setForeground(Color.black);
        tabel.setSelectionBackground(new Color(214, 234, 248));
        tabel.setGridColor(new Color(230, 230, 230));
        tabel.getColumnModel().getColumn(0).setMaxWidth(45);
        tabel.getColumnModel().getColumn(4).setMaxWidth(55);

        tablePanel.add(searchPanel, BorderLayout.NORTH);
        tablePanel.add(new JScrollPane(tabel), BorderLayout.CENTER);

        lblStatus = new JLabel("  Siap");
        lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblStatus.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        JPanel center = new JPanel(new BorderLayout(10, 0));
        center.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        center.setBackground(new Color(245, 248, 250));
        center.add(formPanel, BorderLayout.WEST);
        center.add(tablePanel, BorderLayout.CENTER);

        add(center, BorderLayout.CENTER);
        add(lblStatus, BorderLayout.SOUTH);

        // EVENTS
        btnTambah.addActionListener(e -> tambahData());
        btnUpdate.addActionListener(e -> updateData());
        btnHapus.addActionListener(e -> hapusData());
        btnBersihkan.addActionListener(e -> bersihkanForm());
        btnCari.addActionListener(e -> cariData());
        txtCari.addActionListener(e -> cariData());
        btnLogout.addActionListener(e -> logout());
        btnDashboard.addActionListener(e -> keDashboard());
        tabel.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) { isiForm(); }
        });
    }

    private JLabel buatLabel(String t) {
        JLabel l = new JLabel(t);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        return l;
    }

    private JButton buatTombol(String t, Color c) {
        JButton b = new JButton(t);
        b.setBackground(c); b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setFocusPainted(false); b.setBorderPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    private void loadData() {
        tableModel.setRowCount(0);
        NumberFormat nf = NumberFormat.getInstance(new Locale("id","ID"));
        for (Produk p : ctrl.getAll()) {
            tableModel.addRow(new Object[]{
                p.getId(), p.getNamaProduk(), p.getMerek(),
                "Rp "+nf.format(p.getHarga()), p.getStok(), p.getSpesifikasi()
            });
        }
        lblStatus.setText("  Total: " + tableModel.getRowCount() + " produk");
    }

    private void tambahData() {
        if (!validasi()) return;
        if (ctrl.tambah(ambilForm())) {
            logDAO.tambahLog(userLogin.getUsername(),
                "Tambah produk: " + txtNama.getText().trim());
            JOptionPane.showMessageDialog(this, "Produk berhasil ditambahkan!");
            bersihkanForm();
        } else JOptionPane.showMessageDialog(this, "Gagal!", "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void updateData() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data di tabel dulu!"); return;
        }
        if (!validasi()) return;
        Produk p = ambilForm();
        p.setId(selectedId);
        if (ctrl.update(p)) {
            logDAO.tambahLog(userLogin.getUsername(),
                "Update produk ID: " + selectedId + " - " + txtNama.getText().trim());
            JOptionPane.showMessageDialog(this, "Produk berhasil diupdate!");
            bersihkanForm();
        } else JOptionPane.showMessageDialog(this, "Gagal!", "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void hapusData() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data di tabel dulu!"); return;
        }
        int k = JOptionPane.showConfirmDialog(this,
            "Yakin ingin menghapus produk ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (k == JOptionPane.YES_OPTION) {
            if (ctrl.hapus(selectedId)) {
                logDAO.tambahLog(userLogin.getUsername(),
                    "Hapus produk ID: " + selectedId);
                JOptionPane.showMessageDialog(this, "Produk berhasil dihapus!");
                bersihkanForm();
            }
        }
    }

    private void cariData() {
        String kw = txtCari.getText().trim();
        if (kw.isEmpty()) { loadData(); return; }
        tableModel.setRowCount(0);
        NumberFormat nf = NumberFormat.getInstance(new Locale("id","ID"));
        for (Produk p : ctrl.cari(kw)) {
            tableModel.addRow(new Object[]{
                p.getId(), p.getNamaProduk(), p.getMerek(),
                "Rp "+nf.format(p.getHarga()), p.getStok(), p.getSpesifikasi()
            });
        }
        lblStatus.setText("  Ditemukan: " + tableModel.getRowCount() + " produk");
    }

    private void isiForm() {
        int row = tabel.getSelectedRow();
        if (row < 0) return;
        selectedId = (int) tableModel.getValueAt(row, 0);
        txtNama.setText(tableModel.getValueAt(row, 1).toString());
        txtMerek.setText(tableModel.getValueAt(row, 2).toString());
        txtHarga.setText(tableModel.getValueAt(row, 3).toString()
            .replace("Rp ","").replace(".","").replace(",","."));
        txtStok.setText(tableModel.getValueAt(row, 4).toString());
        txtSpesifikasi.setText(tableModel.getValueAt(row, 5).toString());
        lblStatus.setText("  Editing ID: " + selectedId);
    }

    private void bersihkanForm() {
        txtNama.setText(""); txtMerek.setText("");
        txtHarga.setText(""); txtStok.setText("");
        txtSpesifikasi.setText(""); txtCari.setText("");
        selectedId = -1; loadData();
    }

    private Produk ambilForm() {
        Produk p = new Produk();
        p.setNamaProduk(txtNama.getText().trim());
        p.setMerek(txtMerek.getText().trim());
        p.setHarga(Double.parseDouble(txtHarga.getText().trim()));
        p.setStok(Integer.parseInt(txtStok.getText().trim()));
        p.setSpesifikasi(txtSpesifikasi.getText().trim());
        return p;
    }

    private boolean validasi() {
        if (txtNama.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama produk tidak boleh kosong!"); return false;
        }
        try { Double.valueOf(txtHarga.getText().trim()); }
        catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Harga harus berupa angka!"); return false;
        }
        try { Integer.valueOf(txtStok.getText().trim()); }
        catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Stok harus berupa angka!"); return false;
        }
        return true;
    }

    private void keDashboard() {
        new DashboardForm(userLogin).setVisible(true);
        this.dispose();
    }

    private void logout() {
        int k = JOptionPane.showConfirmDialog(this,
            "Yakin ingin logout?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (k == JOptionPane.YES_OPTION) {
            logDAO.tambahLog(userLogin.getUsername(), "Logout dari aplikasi");
            new LoginForm().setVisible(true);
            this.dispose();
        }
    }
}