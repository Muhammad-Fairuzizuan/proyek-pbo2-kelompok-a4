package com.kelompoka4.pbo2;

import com.formdev.flatlaf.FlatLightLaf;
import com.kelompoka4.pbo2.view.MainFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Titik masuk utama aplikasi KaKeKo (Aplikasi Kasir Kedai Kopi).
 * Menginisialisasi tema FlatLaf lalu menampilkan jendela utama.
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
            MainFrame frame = new MainFrame();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
