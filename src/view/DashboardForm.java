package view;

import config.Koneksi;
import model.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.NumberFormat;
import java.util.Locale;

public class DashboardForm extends JFrame {

    private User userLogin;
    private JLabel lblTotalProduk, lblTotalStok, lblProdukTermahal, lblHargaTermahal;
    private DefaultTableModel tableModel;

    // ── Palet warna — sidebar biru solid, konten terang ─────────────────
    private static final Color CLR_SIDEBAR   = new Color(30, 64, 145);   // biru tua solid
    private static final Color CLR_SIDEBAR_AC= new Color(45, 82, 168);   // item aktif di sidebar
    private static final Color CLR_SIDEBAR_HV= new Color(38, 72, 156);   // hover sidebar
    private static final Color CLR_BG        = new Color(244, 246, 250);
    private static final Color CLR_CARD      = Color.WHITE;
    private static final Color CLR_ACCENT    = new Color(37, 99, 235);   // blue-600
    private static final Color CLR_ACCENT_BG = new Color(219, 234, 254); // blue-100
    private static final Color CLR_GREEN     = new Color(22, 163, 74);
    private static final Color CLR_GREEN_BG  = new Color(220, 252, 231);
    private static final Color CLR_AMBER     = new Color(217, 119, 6);
    private static final Color CLR_AMBER_BG  = new Color(254, 243, 199);
    private static final Color CLR_PURPLE    = new Color(147, 51, 234);
    private static final Color CLR_PURPLE_BG = new Color(243, 232, 255);
    private static final Color CLR_RED       = new Color(220, 38, 38);
    private static final Color CLR_RED_BG    = new Color(254, 226, 226);
    private static final Color CLR_TEXT      = new Color(17, 24, 39);
    private static final Color CLR_SUBTEXT   = new Color(107, 114, 128);
    private static final Color CLR_BORDER    = new Color(229, 231, 235);

    public DashboardForm(User user) {
        this.userLogin = user;
        initUI();
        loadData();
    }

    private void initUI() {
        setTitle("LaptopMart — Dashboard");
        setSize(1100, 660);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(CLR_BG);

        add(buildSidebar(), BorderLayout.WEST);
        add(buildMainPanel(), BorderLayout.CENTER);
    }

    // ═══════════════════════════════════════════════════════════════════
    //  SIDEBAR — biru solid
    // ═══════════════════════════════════════════════════════════════════
    private JPanel buildSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(CLR_SIDEBAR);
        sidebar.setPreferredSize(new Dimension(210, 0));

        // Brand
        JPanel logoArea = new JPanel();
        logoArea.setLayout(new BoxLayout(logoArea, BoxLayout.Y_AXIS));
        logoArea.setOpaque(false);
        logoArea.setBorder(BorderFactory.createEmptyBorder(22, 18, 18, 18));
        logoArea.setMaximumSize(new Dimension(Integer.MAX_VALUE, 76));
        logoArea.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblBrand = new JLabel("LaptopMart");
        lblBrand.setFont(new Font("Segoe UI", Font.BOLD, 17));
        lblBrand.setForeground(Color.WHITE);
        lblBrand.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblSub = new JLabel("Toko Laptop Terpercaya");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        lblSub.setForeground(new Color(191, 211, 250));
        lblSub.setAlignmentX(Component.LEFT_ALIGNMENT);

        logoArea.add(lblBrand);
        logoArea.add(Box.createVerticalStrut(2));
        logoArea.add(lblSub);
        sidebar.add(logoArea);

        sidebar.add(buildSectionLabel("MENU UTAMA"));
        sidebar.add(buildNavItem("Dashboard", true, null));
        sidebar.add(buildNavItem("Produk", false, () -> {
            new ProdukForm(userLogin).setVisible(true); dispose();
        }));
        sidebar.add(buildNavItem("Kategori", false, () -> {
            new KategoriForm(userLogin).setVisible(true); dispose();
        }));

        sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(buildSectionLabel("LAPORAN"));
        sidebar.add(buildNavItem("Laporan", false, () -> {
            new LaporanForm(userLogin).setVisible(true); dispose();
        }));
        sidebar.add(buildNavItem("Log Aktivitas", false, () -> {
            new LogForm(userLogin).setVisible(true); dispose();
        }));

        sidebar.add(Box.createVerticalGlue());

        // User mini-card bawah
        JPanel userCard = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        userCard.setOpaque(false);
        userCard.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(255,255,255,30)),
            BorderFactory.createEmptyBorder(12, 16, 12, 16)));
        userCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));

        JLabel lblAvatar = new JLabel(userLogin.getNama().substring(0,1).toUpperCase());
        lblAvatar.setOpaque(true);
        lblAvatar.setBackground(new Color(255,255,255,40));
        lblAvatar.setForeground(Color.WHITE);
        lblAvatar.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblAvatar.setHorizontalAlignment(SwingConstants.CENTER);
        lblAvatar.setPreferredSize(new Dimension(28, 28));

        JLabel lblUserName = new JLabel(userLogin.getNama());
        lblUserName.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblUserName.setForeground(new Color(220, 230, 250));

        userCard.add(lblAvatar);
        userCard.add(lblUserName);
        sidebar.add(userCard);

        return sidebar;
    }

    private JPanel buildSectionLabel(String text) {
        JPanel p = new JPanel(new BorderLayout());
        p.setOpaque(false);
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, 26));
        p.setBorder(BorderFactory.createEmptyBorder(14, 18, 6, 16));
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.BOLD, 9));
        l.setForeground(new Color(150, 175, 225));
        p.add(l, BorderLayout.WEST);
        return p;
    }

    private JPanel buildNavItem(String text, boolean active, Runnable action) {
        JPanel item = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        item.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        item.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        item.setBackground(active ? CLR_SIDEBAR_AC : CLR_SIDEBAR);
        item.setBorder(BorderFactory.createEmptyBorder(0, 18, 0, 0));

        // Kotak ikon kecil (outline putih) — pengganti ikon yang tidak render
        JPanel iconBox = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color c = active ? Color.WHITE : new Color(255,255,255,140);
                g2.setColor(c);
                g2.setStroke(new BasicStroke(1.4f));
                g2.drawRoundRect(1, 1, getWidth()-3, getHeight()-3, 3, 3);
            }
        };
        iconBox.setOpaque(false);
        iconBox.setPreferredSize(new Dimension(14, 14));

        JLabel lblText = new JLabel(text);
        lblText.setFont(new Font("Segoe UI", active ? Font.BOLD : Font.PLAIN, 12));
        lblText.setForeground(active ? Color.WHITE : new Color(205, 220, 245));

        item.add(iconBox);
        item.add(lblText);

        item.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                if (!active) item.setBackground(CLR_SIDEBAR_HV);
            }
            public void mouseExited(MouseEvent e) {
                if (!active) item.setBackground(CLR_SIDEBAR);
            }
            public void mouseClicked(MouseEvent e) { if (action != null) action.run(); }
        });
        return item;
    }

    // ═══════════════════════════════════════════════════════════════════
    //  MAIN PANEL
    // ═══════════════════════════════════════════════════════════════════
    private JPanel buildMainPanel() {
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(CLR_BG);

        // ── TOP BAR ──────────────────────────────────────────────────
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(CLR_CARD);
        topBar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, CLR_BORDER),
            BorderFactory.createEmptyBorder(12, 22, 12, 22)));

        JLabel lblPage = new JLabel("Dashboard");
        lblPage.setFont(new Font("Segoe UI", Font.BOLD, 17));
        lblPage.setForeground(CLR_TEXT);

        JPanel topRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        topRight.setOpaque(false);

        JLabel lblAvatarTop = new JLabel(userLogin.getNama().substring(0,1).toUpperCase());
        lblAvatarTop.setOpaque(true);
        lblAvatarTop.setBackground(CLR_ACCENT);
        lblAvatarTop.setForeground(Color.WHITE);
        lblAvatarTop.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblAvatarTop.setHorizontalAlignment(SwingConstants.CENTER);
        lblAvatarTop.setPreferredSize(new Dimension(28, 28));
        roundify(lblAvatarTop);

        JLabel lblHalo = new JLabel(userLogin.getNama());
        lblHalo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblHalo.setForeground(CLR_TEXT);

        JButton btnLogout = new JButton("Logout");
        btnLogout.setFont(new Font("Segoe UI", Font.BOLD, 11));
        btnLogout.setForeground(CLR_TEXT);
        btnLogout.setBackground(Color.WHITE);
        btnLogout.setBorder(BorderFactory.createLineBorder(CLR_BORDER, 1));
        btnLogout.setFocusPainted(false);
        btnLogout.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnLogout.addActionListener(e -> logout());

        topRight.add(lblAvatarTop);
        topRight.add(lblHalo);
        topRight.add(btnLogout);
        topBar.add(lblPage, BorderLayout.WEST);
        topBar.add(topRight, BorderLayout.EAST);

        // ── CONTENT ──────────────────────────────────────────────────
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(CLR_BG);
        content.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));

        // ── STAT CARDS (4 kartu compact) ────────────────────────────
        JPanel statRow = new JPanel(new GridLayout(1, 3, 14, 0));
        statRow.setOpaque(false);
        statRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
        statRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel card1 = buildStatCard(CLR_ACCENT, CLR_ACCENT_BG, "Total produk", "+8 bulan ini", CLR_GREEN);
        lblTotalProduk = (JLabel) card1.getClientProperty("valueLabel");

        JPanel card2 = buildStatCard(CLR_AMBER, CLR_AMBER_BG, "Total stok", "2 stok menipis", CLR_AMBER);
        lblTotalStok = (JLabel) card2.getClientProperty("valueLabel");

        JPanel card3 = buildStatCardName(CLR_PURPLE, CLR_PURPLE_BG, "Produk termahal");
        lblProdukTermahal = (JLabel) card3.getClientProperty("nameLabel");
        lblHargaTermahal  = (JLabel) card3.getClientProperty("priceLabel");

        statRow.add(card1);
        statRow.add(card2);
        statRow.add(card3);

        // ── TABLE CARD ───────────────────────────────────────────────
        JPanel tableCard = new JPanel(new BorderLayout());
        tableCard.setBackground(CLR_CARD);
        tableCard.setBorder(BorderFactory.createLineBorder(CLR_BORDER, 1));
        tableCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel tHeader = new JPanel(new BorderLayout());
        tHeader.setBackground(CLR_CARD);
        tHeader.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, CLR_BORDER),
            BorderFactory.createEmptyBorder(13, 16, 13, 16)));

        JLabel lTableTitle = new JLabel("Data produk terbaru");
        lTableTitle.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lTableTitle.setForeground(CLR_TEXT);

        JButton btnAdd = new JButton("+  Tambah");
        btnAdd.setFont(new Font("Segoe UI", Font.BOLD, 11));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setBackground(CLR_ACCENT);
        btnAdd.setBorderPainted(false);
        btnAdd.setFocusPainted(false);
        btnAdd.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnAdd.setBorder(BorderFactory.createEmptyBorder(7, 16, 7, 16));
        btnAdd.addActionListener(e -> { new ProdukForm(userLogin).setVisible(true); dispose(); });

        tHeader.add(lTableTitle, BorderLayout.WEST);
        tHeader.add(btnAdd, BorderLayout.EAST);

        String[] cols = {"No", "Nama produk", "Merek", "Harga", "Stok", "Status"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(tableModel);
        table.setRowHeight(36);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setForeground(CLR_TEXT);
        table.setBackground(CLR_CARD);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setSelectionBackground(CLR_ACCENT_BG);
        table.setSelectionForeground(CLR_TEXT);

        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 11));
        table.getTableHeader().setBackground(new Color(249, 250, 251));
        table.getTableHeader().setForeground(CLR_SUBTEXT);
        table.getTableHeader().setPreferredSize(new Dimension(0, 34));
        table.getTableHeader().setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, CLR_BORDER));

        table.getColumnModel().getColumn(0).setMaxWidth(46);
        table.getColumnModel().getColumn(2).setPreferredWidth(90);
        table.getColumnModel().getColumn(3).setPreferredWidth(110);
        table.getColumnModel().getColumn(4).setMaxWidth(55);
        table.getColumnModel().getColumn(5).setMaxWidth(85);

        table.getColumnModel().getColumn(5).setCellRenderer((t, val, sel, foc, r, c) -> {
            String v = val != null ? val.toString() : "";
            boolean menipis = "Menipis".equals(v);
            JLabel lbl = new JLabel(v, SwingConstants.CENTER);
            lbl.setOpaque(true);
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 10));
            lbl.setBorder(BorderFactory.createEmptyBorder(3, 8, 3, 8));
            lbl.setForeground(menipis ? CLR_RED : CLR_GREEN);
            lbl.setBackground(menipis ? CLR_RED_BG : CLR_GREEN_BG);
            return lbl;
        });

        DefaultTableCellRenderer rowRenderer = new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(
                    JTable t, Object val, boolean sel, boolean foc, int r, int c) {
                super.getTableCellRendererComponent(t, val, sel, foc, r, c);
                setForeground(CLR_TEXT);
                setBackground(sel ? CLR_ACCENT_BG : CLR_CARD);
                setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0,0,1,0, new Color(243,244,246)),
                    BorderFactory.createEmptyBorder(0, 10, 0, 10)));
                setHorizontalAlignment(c == 0 || c == 4 ? CENTER : LEFT);
                return this;
            }
        };
        for (int i = 0; i < 5; i++) table.getColumnModel().getColumn(i).setCellRenderer(rowRenderer);

        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(CLR_CARD);
        scroll.setBorder(BorderFactory.createEmptyBorder());

        tableCard.add(tHeader, BorderLayout.NORTH);
        tableCard.add(scroll, BorderLayout.CENTER);

        content.add(statRow);
        content.add(Box.createVerticalStrut(16));
        content.add(tableCard);

        JScrollPane contentScroll = new JScrollPane(content,
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        contentScroll.getViewport().setBackground(CLR_BG);
        contentScroll.setBorder(null);

        main.add(topBar, BorderLayout.NORTH);
        main.add(contentScroll, BorderLayout.CENTER);
        return main;
    }

    // ═══════════════════════════════════════════════════════════════════
    //  COMPONENT BUILDERS
    // ═══════════════════════════════════════════════════════════════════

    /** Kartu stat dengan icon-box berwarna + angka besar + sub-info berwarna */
    private JPanel buildStatCard(Color accent, Color softBg, String title, String subText, Color subColor) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(CLR_CARD);
        card.setBorder(BorderFactory.createLineBorder(CLR_BORDER));

        JPanel inner = new JPanel();
        inner.setLayout(new BoxLayout(inner, BoxLayout.Y_AXIS));
        inner.setOpaque(false);
        inner.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));

        // Baris atas: icon-box + judul
        JPanel topRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        topRow.setOpaque(false);
        topRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        topRow.setBorder(BorderFactory.createEmptyBorder());

        JLabel iconBox = new JLabel();
        iconBox.setOpaque(true);
        iconBox.setBackground(softBg);
        iconBox.setPreferredSize(new Dimension(30, 30));
        iconBox.setBorder(BorderFactory.createLineBorder(accent, 0));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblTitle.setForeground(CLR_SUBTEXT);

        topRow.add(iconBox);
        topRow.add(lblTitle);

        JLabel lblVal = new JLabel("—");
        lblVal.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblVal.setForeground(CLR_TEXT);
        lblVal.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblVal.setBorder(BorderFactory.createEmptyBorder(6, 0, 2, 0));

        JLabel lblSub = new JLabel(subText);
        lblSub.setFont(new Font("Segoe UI", Font.BOLD, 10));
        lblSub.setForeground(subColor);
        lblSub.setAlignmentX(Component.LEFT_ALIGNMENT);

        inner.add(topRow);
        inner.add(lblVal);
        inner.add(lblSub);

        card.add(inner, BorderLayout.CENTER);
        card.putClientProperty("valueLabel", lblVal);
        return card;
    }

    /** Kartu khusus produk termahal: nama produk + harga sebagai pengganti angka */
    private JPanel buildStatCardName(Color accent, Color softBg, String title) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(CLR_CARD);
        card.setBorder(BorderFactory.createLineBorder(CLR_BORDER));

        JPanel inner = new JPanel();
        inner.setLayout(new BoxLayout(inner, BoxLayout.Y_AXIS));
        inner.setOpaque(false);
        inner.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));

        JPanel topRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        topRow.setOpaque(false);
        topRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        topRow.setBorder(BorderFactory.createEmptyBorder());

        JLabel iconBox = new JLabel();
        iconBox.setOpaque(true);
        iconBox.setBackground(softBg);
        iconBox.setPreferredSize(new Dimension(30, 30));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblTitle.setForeground(CLR_SUBTEXT);

        topRow.add(iconBox);
        topRow.add(lblTitle);

        JLabel lblName = new JLabel("—");
        lblName.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblName.setForeground(accent);
        lblName.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblName.setBorder(BorderFactory.createEmptyBorder(7, 0, 2, 0));

        JLabel lblPrice = new JLabel("—");
        lblPrice.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblPrice.setForeground(CLR_TEXT);
        lblPrice.setAlignmentX(Component.LEFT_ALIGNMENT);

        inner.add(topRow);
        inner.add(lblName);
        inner.add(lblPrice);

        card.add(inner, BorderLayout.CENTER);
        card.putClientProperty("nameLabel", lblName);
        card.putClientProperty("priceLabel", lblPrice);
        return card;
    }

    private void roundify(JComponent c) {
        // Pendekatan sederhana: biarkan kotak persegi, fokus pada kontras warna saja
        // (custom rounded shape dihindari demi kompatibilitas Look&Feel)
    }

    // ═══════════════════════════════════════════════════════════════════
    //  LOAD DATA
    // ═══════════════════════════════════════════════════════════════════
    private void loadData() {
        try (Connection con = Koneksi.getConnection();
             Statement st = con.createStatement()) {

            ResultSet rs1 = st.executeQuery("SELECT COUNT(*) as total FROM produk");
            if (rs1.next()) lblTotalProduk.setText(String.valueOf(rs1.getInt("total")));

            ResultSet rs2 = st.executeQuery("SELECT SUM(stok) as total FROM produk");
            if (rs2.next()) lblTotalStok.setText(String.valueOf(rs2.getInt("total")));

            ResultSet rs3 = st.executeQuery("SELECT nama_produk, harga FROM produk ORDER BY harga DESC LIMIT 1");
            if (rs3.next()) {
                String nama = rs3.getString("nama_produk");
                if (nama.length() > 16) nama = nama.substring(0, 16) + "…";
                lblProdukTermahal.setText(nama);
                NumberFormat nf = NumberFormat.getInstance(new Locale("id", "ID"));
                lblHargaTermahal.setText("Rp " + nf.format(rs3.getDouble("harga")));
            }

            tableModel.setRowCount(0);
            NumberFormat nf = NumberFormat.getInstance(new Locale("id", "ID"));
            ResultSet rs4 = st.executeQuery("SELECT * FROM produk ORDER BY id DESC LIMIT 10");
            int no = 1;
            while (rs4.next()) {
                int stok = rs4.getInt("stok");
                tableModel.addRow(new Object[]{
                    no++,
                    rs4.getString("nama_produk"),
                    rs4.getString("merek"),
                    "Rp " + nf.format(rs4.getDouble("harga")),
                    stok,
                    stok <= 5 ? "Menipis" : "Aman"
                });
            }

        } catch (SQLException e) {
            System.out.println("Error dashboard: " + e.getMessage());
        }
    }

    // ═══════════════════════════════════════════════════════════════════
    //  LOGOUT
    // ═══════════════════════════════════════════════════════════════════
    private void logout() {
        int k = JOptionPane.showConfirmDialog(this,
            "Yakin ingin logout?", "Konfirmasi Logout", JOptionPane.YES_NO_OPTION);
        if (k == JOptionPane.YES_OPTION) {
            new LoginForm().setVisible(true);
            this.dispose();
        }
    }
}