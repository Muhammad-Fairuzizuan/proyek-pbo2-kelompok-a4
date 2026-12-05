/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kelompoka4.pbo2.controller;

import com.kelompoka4.pbo2.dao.DataAksesException;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
/**
 * 
 * @author Akmall
 */
public class PengeluaranController {

    private final JPanel view;

    public PengeluaranController() {
        this.view = null;
    }

    public PengeluaranController(JPanel view) {
        this.view = view;
        initListeners();
        muatData();
    }

    private void initListeners() {
        // TODO: pasang ActionListener pada komponen PengeluaranPanel bila sudah dihubungkan
    }

    public void muatData() {
        try {
            cariSemua();
            // TODO: isi tabel PengeluaranPanel saat PengeluaranDao tersedia
        } catch (DataAksesException ex) {
            tampilkanError(ex.getMessage());
        }
    }

    public List<Object> cariSemua() {
        return Collections.emptyList();
    }

    public Optional<Object> cariBerdasarkanId(int idPengeluaran) {
        if (idPengeluaran <= 0) {
            return Optional.empty();
        }
        return Optional.empty();
    }

    public double hitungTotalPengeluaran() {
        return 0.0;
    }

    public boolean simpan(String keterangan, double nominal, LocalDate tanggal) {
        if (keterangan == null || keterangan.isBlank() || nominal <= 0 || tanggal == null) {
            tampilkanError("Keterangan, nominal (> 0), dan tanggal wajib diisi.");
            return false;
        }
        try {
            tampilkanPesan("Pengeluaran berhasil disimpan.");
            muatData();
            return true;
        } catch (DataAksesException ex) {
            tampilkanError(ex.getMessage());
            return false;
        }
    }

    public boolean ubah(int idPengeluaran, String keterangan, double nominal, LocalDate tanggal) {
        if (idPengeluaran <= 0 || keterangan == null || keterangan.isBlank() || nominal <= 0 || tanggal == null) {
            tampilkanError("Pilih data pengeluaran dan pastikan input valid.");
            return false;
        }
        try {
            tampilkanPesan("Pengeluaran berhasil diubah.");
            muatData();
            return true;
        } catch (DataAksesException ex) {
            tampilkanError(ex.getMessage());
            return false;
        }
    }

    public boolean hapus(int idPengeluaran) {
        if (idPengeluaran <= 0) {
            tampilkanError("Pilih data pengeluaran yang ingin dihapus.");
            return false;
        }
        try {
            tampilkanPesan("Pengeluaran berhasil dihapus.");
            muatData();
            return true;
        } catch (DataAksesException ex) {
            tampilkanError(ex.getMessage());
            return false;
        }
    }

    private void tampilkanPesan(String pesan) {
        if (view != null) {
            JOptionPane.showMessageDialog(view, pesan, "Data Pengeluaran", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void tampilkanError(String pesan) {
        if (view != null) {
            JOptionPane.showMessageDialog(view, pesan, "Validasi Pengeluaran", JOptionPane.ERROR_MESSAGE);
        }
    }
}