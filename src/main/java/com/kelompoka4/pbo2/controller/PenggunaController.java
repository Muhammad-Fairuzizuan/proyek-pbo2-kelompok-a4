/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kelompoka4.pbo2.controller;

import com.kelompoka4.pbo2.dao.DataAksesException;
import com.kelompoka4.pbo2.model.Role;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
/**
 * 
 * @author Akmall
 */
public class PenggunaController {

    private final JPanel view;

    public PenggunaController() {
        this.view = null;
    }

    public PenggunaController(JPanel view) {
        this.view = view;
        initListeners();
        muatData();
    }

    private void initListeners() {
        // TODO: pasang ActionListener pada komponen PenggunaPanel bila sudah dihubungkan
    }

    public void muatData() {
        try {
            cariSemua();
            // TODO: isi tabel PenggunaPanel saat PenggunaDao tersedia
        } catch (DataAksesException ex) {
            tampilkanError(ex.getMessage());
        }
    }

    public List<Object> cariSemua() {
        return Collections.emptyList();
    }

    public Optional<Object> cariBerdasarkanId(int idPengguna) {
        if (idPengguna <= 0) {
            return Optional.empty();
        }
        return Optional.empty();
    }

    public boolean simpan(String namaLengkap, String username, String password, Role role, boolean aktif) {
        if (namaLengkap == null || namaLengkap.isBlank()
                || username == null || username.isBlank()
                || password == null || password.isBlank()
                || role == null) {
            tampilkanError("Nama lengkap, username, password, dan role wajib diisi.");
            return false;
        }
        try {
            tampilkanPesan("Data pengguna berhasil disimpan.");
            muatData();
            return true;
        } catch (DataAksesException ex) {
            tampilkanError(ex.getMessage());
            return false;
        }
    }

    public boolean ubah(int idPengguna, String namaLengkap, String username, String passwordOpsional, Role role, boolean aktif) {
        if (idPengguna <= 0
                || namaLengkap == null || namaLengkap.isBlank()
                || username == null || username.isBlank()
                || role == null) {
            tampilkanError("Pilih data pengguna dan pastikan field wajib terisi.");
            return false;
        }
        try {
            tampilkanPesan("Data pengguna berhasil diubah.");
            muatData();
            return true;
        } catch (DataAksesException ex) {
            tampilkanError(ex.getMessage());
            return false;
        }
    }

    public boolean hapus(int idPengguna) {
        if (idPengguna <= 0) {
            tampilkanError("Pilih data pengguna yang ingin dihapus.");
            return false;
        }
        try {
            tampilkanPesan("Data pengguna berhasil dihapus.");
            muatData();
            return true;
        } catch (DataAksesException ex) {
            tampilkanError(ex.getMessage());
            return false;
        }
    }

    private void tampilkanPesan(String pesan) {
        if (view != null) {
            JOptionPane.showMessageDialog(view, pesan, "Data Pengguna", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void tampilkanError(String pesan) {
        if (view != null) {
            JOptionPane.showMessageDialog(view, pesan, "Validasi Pengguna", JOptionPane.ERROR_MESSAGE);
        }
    }
}