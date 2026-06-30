package view;

import dao.LogDAO;
import model.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class LogForm extends JFrame {

    private LogDAO logDAO = new LogDAO();
    private DefaultTableModel tableModel;
    private User userLogin;

    public LogForm(User user) {
        this.userLogin = user;
        initUI();
        loadData();
    }

    private void initUI() {
        setTitle("LaptopMart - History Aktivitas");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(26, 82, 118));
        header.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        JLabel judul = new JLabel("History Log Aktivitas");
        judul.setFont(new Font("Segoe UI", Font.BOLD, 18));
        judul.setForeground(Color.WHITE);

        JButton btnKembali = new JButton("Kembali ke Dashboard");
        btnKembali.setBackground(new Color(39, 174, 96));
        btnKembali.setForeground(Color.WHITE);
        btnKembali.setFont(new Font("Segoe UI", Font.BOLD, 11));
        btnKembali.setFocusPainted(false);
        btnKembali.setBorderPainted(false);
        btnKembali.addActionListener(e -> {
            new DashboardForm(userLogin).setVisible(true);
            this.dispose();
        });

        header.add(judul, BorderLayout.WEST);
        header.add(btnKembali, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // TABEL
        String[] kolom = {"ID", "Username", "Aktivitas", "Waktu"};
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tabel = new JTable(tableModel);
        tabel.setRowHeight(28);
        tabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabel.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabel.getTableHeader().setBackground(new Color(25, 118, 210));
        tabel.getTableHeader().setForeground(Color.black);
        tabel.setSelectionBackground(new Color(214, 234, 248));
        tabel.getColumnModel().getColumn(0).setMaxWidth(50);
        tabel.getColumnModel().getColumn(1).setPreferredWidth(100);
        tabel.getColumnModel().getColumn(3).setPreferredWidth(150);

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        tablePanel.add(new JScrollPane(tabel), BorderLayout.CENTER);
        add(tablePanel, BorderLayout.CENTER);

        // STATUS
        JLabel lblStatus = new JLabel("  Menampilkan 100 aktivitas terakhir");
        lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblStatus.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        add(lblStatus, BorderLayout.SOUTH);
    }

    private void loadData() {
        tableModel.setRowCount(0);
        for (String[] log : logDAO.getAll()) {
            tableModel.addRow(log);
        }
    }
}