package view;

import controller.KategoriController;
import model.Kategori;
import model.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class KategoriForm extends JFrame {

    private final KategoriController ctrl = new KategoriController();
    private DefaultTableModel tableModel;
    private JTable tabel;
    private int selectedId = -1;
    private final User userLogin;

    private JTextField txtNama;
    private JTextArea txtKeterangan;
    private JButton btnTambah, btnUpdate, btnHapus, btnBersihkan, btnKembali;
    private JLabel lblStatus;

    public KategoriForm(User user) {
        this.userLogin = user;
        initUI();
        loadData();
    }

    private void initUI() {
        setTitle("LaptopMart - Manajemen Kategori");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(26, 82, 118));
        header.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        JLabel judul = new JLabel("Manajemen Kategori Laptop");
        judul.setFont(new Font("Segoe UI", Font.BOLD, 18));
        judul.setForeground(Color.WHITE);

        btnKembali = new JButton("Kembali ke Dashboard");
        btnKembali.setBackground(new Color(39, 174, 96));
        btnKembali.setForeground(Color.WHITE);
        btnKembali.setFont(new Font("Segoe UI", Font.BOLD, 11));
        btnKembali.setFocusPainted(false);
        btnKembali.setBorderPainted(false);
        btnKembali.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        header.add(judul, BorderLayout.WEST);
        header.add(btnKembali, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // FORM
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(174, 214, 241)),
            "Data Kategori", 0, 0,
            new Font("Segoe UI", Font.BOLD, 12), new Color(26, 82, 118)));
        formPanel.setPreferredSize(new Dimension(260, 0));
        formPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 8, 5, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        gbc.gridy=0; formPanel.add(new JLabel("Nama Kategori:"), gbc);
        gbc.gridy=1; txtNama = new JTextField(); formPanel.add(txtNama, gbc);
        gbc.gridy=2; formPanel.add(new JLabel("Keterangan:"), gbc);
        gbc.gridy=3; gbc.ipady=60;
        txtKeterangan = new JTextArea();
        txtKeterangan.setLineWrap(true);
        txtKeterangan.setWrapStyleWord(true);
        formPanel.add(new JScrollPane(txtKeterangan), gbc);
        gbc.ipady=0;

        JPanel btnPanel = new JPanel(new GridLayout(2, 2, 6, 6));
        btnPanel.setBackground(Color.WHITE);
        btnTambah    = buatTombol("+ Tambah",  new Color(39, 174, 96));
        btnUpdate    = buatTombol("Update",    new Color(41, 128, 185));
        btnHapus     = buatTombol("Hapus",     new Color(192, 57, 43));
        btnBersihkan = buatTombol("Bersihkan", new Color(127, 140, 141));
        btnPanel.add(btnTambah); btnPanel.add(btnUpdate);
        btnPanel.add(btnHapus);  btnPanel.add(btnBersihkan);
        gbc.gridy=4; gbc.insets = new Insets(14, 8, 5, 8);
        formPanel.add(btnPanel, gbc);

        // TABEL
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(Color.WHITE);

        String[] kolom = {"ID", "Nama Kategori", "Keterangan"};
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
        tabel.getColumnModel().getColumn(0).setMaxWidth(50);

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
        btnKembali.addActionListener(e -> {
            new DashboardForm(userLogin).setVisible(true);
            this.dispose();
        });
        tabel.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) { isiForm(); }
        });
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
        for (Kategori k : ctrl.getAll()) {
            tableModel.addRow(new Object[]{
                k.getId(), k.getNamaKategori(), k.getKeterangan()
            });
        }
        lblStatus.setText("  Total: " + tableModel.getRowCount() + " kategori");
    }

    private void tambahData() {
        if (txtNama.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama kategori tidak boleh kosong!");
            return;
        }
        Kategori k = new Kategori();
        k.setNamaKategori(txtNama.getText().trim());
        k.setKeterangan(txtKeterangan.getText().trim());
        if (ctrl.tambah(k)) {
            JOptionPane.showMessageDialog(this, "Kategori berhasil ditambahkan!");
            bersihkanForm();
        } else JOptionPane.showMessageDialog(this, "Gagal!", "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void updateData() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data dulu!"); return;
        }
        Kategori k = new Kategori();
        k.setId(selectedId);
        k.setNamaKategori(txtNama.getText().trim());
        k.setKeterangan(txtKeterangan.getText().trim());
        if (ctrl.update(k)) {
            JOptionPane.showMessageDialog(this, "Kategori berhasil diupdate!");
            bersihkanForm();
        } else JOptionPane.showMessageDialog(this, "Gagal!", "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void hapusData() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data dulu!"); return;
        }
        int k = JOptionPane.showConfirmDialog(this,
            "Yakin hapus kategori ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (k == JOptionPane.YES_OPTION) {
            if (ctrl.hapus(selectedId)) {
                JOptionPane.showMessageDialog(this, "Kategori berhasil dihapus!");
                bersihkanForm();
            }
        }
    }

    private void isiForm() {
        int row = tabel.getSelectedRow();
        if (row < 0) return;
        selectedId = (int) tableModel.getValueAt(row, 0);
        txtNama.setText(tableModel.getValueAt(row, 1).toString());
        txtKeterangan.setText(tableModel.getValueAt(row, 2).toString());
        lblStatus.setText("  Editing ID: " + selectedId);
    }

    private void bersihkanForm() {
        txtNama.setText("");
        txtKeterangan.setText("");
        selectedId = -1;
        loadData();
    }
}