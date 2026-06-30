package view;

import controller.LoginController;
import model.User;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginForm extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin, btnKeluar;
    private JLabel lblRole;
    private LoginController ctrl = new LoginController();
    private String[] roles = {"Admin", "Kasir"};
    private int selectedRole = 0;

    public LoginForm() {
        initUI();
    }

    private void initUI() {
        setTitle("LaptopMart — Login");
        setSize(420, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());

        // === PANEL ATAS (BIRU) ===
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBackground(new Color(26, 82, 118));
        topPanel.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));

        // Icon logo
        JLabel lblIcon = new JLabel("\uD83D\uDCBB", SwingConstants.CENTER);
        lblIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 40));
        lblIcon.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblNama = new JLabel("LaptopMart", SwingConstants.CENTER);
        lblNama.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblNama.setForeground(Color.WHITE);
        lblNama.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblSub = new JLabel("Sistem Manajemen Toko Laptop", SwingConstants.CENTER);
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSub.setForeground(new Color(174, 214, 241));
        lblSub.setAlignmentX(Component.CENTER_ALIGNMENT);

        topPanel.add(lblIcon);
        topPanel.add(Box.createVerticalStrut(8));
        topPanel.add(lblNama);
        topPanel.add(Box.createVerticalStrut(4));
        topPanel.add(lblSub);

        // === PANEL FORM (PUTIH) ===
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));

        // Tab Role
        JPanel tabPanel = new JPanel(new GridLayout(1, 2, 0, 0));
        tabPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        tabPanel.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        tabPanel.setBackground(Color.WHITE);

        JButton btnAdmin = buatTab("Admin", true);
        JButton btnKasir = buatTab("Kasir", false);

        btnAdmin.addActionListener(e -> {
            selectedRole = 0;
            btnAdmin.setBackground(new Color(26, 82, 118));
            btnAdmin.setForeground(Color.WHITE);
            btnKasir.setBackground(new Color(245, 245, 245));
            btnKasir.setForeground(new Color(100, 100, 100));
            lblRole.setText("Login sebagai Admin");
        });

        btnKasir.addActionListener(e -> {
            selectedRole = 1;
            btnKasir.setBackground(new Color(26, 82, 118));
            btnKasir.setForeground(Color.WHITE);
            btnAdmin.setBackground(new Color(245, 245, 245));
            btnAdmin.setForeground(new Color(100, 100, 100));
            lblRole.setText("Login sebagai Kasir");
        });

        tabPanel.add(btnAdmin);
        tabPanel.add(btnKasir);

        // Label role
        lblRole = new JLabel("Login sebagai Admin", SwingConstants.CENTER);
        lblRole.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblRole.setForeground(new Color(150, 150, 150));
        lblRole.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Field username
        JLabel lblUser = buatLabel("Username");
        txtUsername = buatField("Masukkan username");

        // Field password
        JLabel lblPass = buatLabel("Password");
        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(210, 210, 210)),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        txtPassword.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));

        // Tombol Login
        btnLogin = new JButton("Masuk");
        btnLogin.setBackground(new Color(26, 82, 118));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnLogin.setFocusPainted(false);
        btnLogin.setBorderPainted(false);
        btnLogin.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnLogin.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        btnLogin.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Tombol Keluar
        btnKeluar = new JButton("Keluar");
        btnKeluar.setBackground(new Color(245, 245, 245));
        btnKeluar.setForeground(new Color(150, 50, 50));
        btnKeluar.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        btnKeluar.setFocusPainted(false);
        btnKeluar.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        btnKeluar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnKeluar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        btnKeluar.setAlignmentX(Component.CENTER_ALIGNMENT);

        formPanel.add(tabPanel);
        formPanel.add(Box.createVerticalStrut(6));
        formPanel.add(lblRole);
        formPanel.add(Box.createVerticalStrut(16));
        formPanel.add(lblUser);
        formPanel.add(Box.createVerticalStrut(5));
        formPanel.add(txtUsername);
        formPanel.add(Box.createVerticalStrut(12));
        formPanel.add(lblPass);
        formPanel.add(Box.createVerticalStrut(5));
        formPanel.add(txtPassword);
        formPanel.add(Box.createVerticalStrut(20));
        formPanel.add(btnLogin);
        formPanel.add(Box.createVerticalStrut(8));
        formPanel.add(btnKeluar);

        add(topPanel, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);

        // Events
        btnLogin.addActionListener(e -> prosesLogin());
        btnKeluar.addActionListener(e -> System.exit(0));
        txtPassword.addActionListener(e -> prosesLogin());

        // Hover effect
        btnLogin.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) { btnLogin.setBackground(new Color(21, 67, 96)); }
            @Override
            public void mouseExited(MouseEvent e)  { btnLogin.setBackground(new Color(26, 82, 118)); }
        });
    }

    private JButton buatTab(String teks, boolean aktif) {
        JButton btn = new JButton(teks);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        if (aktif) {
            btn.setBackground(new Color(26, 82, 118));
            btn.setForeground(Color.white);
        } else {
            btn.setBackground(new Color(245, 245, 245));
            btn.setForeground(new Color(100, 100, 100));
        }
        return btn;
    }

    private JLabel buatLabel(String teks) {
        JLabel l = new JLabel(teks);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        l.setForeground(new Color(80, 80, 80));
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        return l;
    }

    private JTextField buatField(String masukkan_username) {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(210, 210, 210)),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        tf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        return tf;
    }

    private void prosesLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            tampilError("Username dan password tidak boleh kosong!");
            return;
        }

        User user = ctrl.login(username, password);
        if (user != null) {
            JOptionPane.showMessageDialog(this,
                "Selamat datang, " + user.getNama() + "!",
                "Login Berhasil", JOptionPane.INFORMATION_MESSAGE);
            new DashboardForm(user).setVisible(true);
            this.dispose();
        } else {
            tampilError("Username atau password salah!");
            txtPassword.setText("");
            txtUsername.requestFocus();
        }
    }

    private void tampilError(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }
}   