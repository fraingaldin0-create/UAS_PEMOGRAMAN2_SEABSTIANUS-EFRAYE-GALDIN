package main;

import view.LoginForm;

public class Main {
    public static void main(String[] args) {
        try {
            javax.swing.UIManager.setLookAndFeel(
                javax.swing.UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {}
        javax.swing.SwingUtilities.invokeLater(() -> new LoginForm().setVisible(true));
    }
}