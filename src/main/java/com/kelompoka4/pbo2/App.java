package com.kelompoka4.pbo2;

import com.formdev.flatlaf.FlatLightLaf;
import com.kelompoka4.pbo2.controller.LoginController;
import com.kelompoka4.pbo2.view.LoginFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Titik masuk utama aplikasi KaKeKo (Aplikasi Kasir Kedai Kopi).
 * Menginisialisasi tema FlatLaf lalu menampilkan jendela login beserta controllernya.
 */
public class App {

    public static void main(String[] args) {
        try {
            FlatLightLaf.setup();
            UIManager.put("Component.arc", 8);
            UIManager.put("Button.arc", 8);
            UIManager.put("TextComponent.arc", 8);
        } catch (Exception ex) {
            System.err.println("Gagal menginisialisasi FlatLaf: " + ex.getMessage());
        }

        SwingUtilities.invokeLater(() -> {
            LoginFrame loginFrame = new LoginFrame();
            new LoginController(loginFrame);
            loginFrame.setLocationRelativeTo(null);
            loginFrame.setVisible(true);
        });
    }
}
