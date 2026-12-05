/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kelompoka4.pbo2.controller;

import com.kelompoka4.pbo2.view.LaporanPanel;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * 
 * @author Akmall
 */
public class LaporanController {
    private final LaporanPanel view;

    private static final List<DateTimeFormatter> FORMATTERS = List.of(
        DateTimeFormatter.ISO_LOCAL_DATE,
        DateTimeFormatter.ofPattern("dd-MM-yyyy"),
        DateTimeFormatter.ofPattern("dd/MM/yyyy")
    );

    public LaporanController(LaporanPanel view) {
        this.view = view;
        initListeners();
        view.setRingkasan(0, 0);
    }

    private void initListeners() {
        view.getBtnTampilkan().addActionListener(e -> tampilkanLaporan());
    }

    private LocalDate parseTanggal(String teks) {
        if (teks == null || teks.isBlank()) {
            return null;
        }
        String bersih = teks.trim();
        for (DateTimeFormatter fmt : FORMATTERS) {
            try {
                return LocalDate.parse(bersih, fmt);
            } catch (DateTimeParseException ignored) {
            }
        }
        return null;
    }

    public void tampilkanLaporan() {
        String jenis = (String) view.getCmbJenisLaporan().getSelectedItem();
        LocalDate mulai = parseTanggal(view.getTxtTanggalMulai().getText());
        LocalDate akhir = parseTanggal(view.getTxtTanggalAkhir().getText());

        if (mulai == null || akhir == null) {
            JOptionPane.showMessageDialog(
                    view,
                    "Gunakan format tanggal YYYY-MM-DD (atau DD-MM-YYYY).",
                    "Validasi Tanggal",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        if (mulai.isAfter(akhir)) {
            JOptionPane.showMessageDialog(
                    view,
                    "Tanggal mulai tidak boleh melebihi tanggal akhir.",
                    "Validasi Tanggal",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        double totalPemasukan = 0.0;
        double totalPengeluaran = 0.0;

        // TODO: ambil data transaksi & pengeluaran sesuai `jenis`, `mulai`, `akhir` dari DAO
        // Contoh baris saat data sudah tersedia:
        // model.addRow(new Object[]{tanggal, "Pemasukan", keterangan, String.format("Rp %,.0f", nominal)});

        view.setRingkasan(totalPemasukan, totalPengeluaran);
    }
}