/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kelompoka4.pbo2.controller;

import com.kelompoka4.pbo2.dao.DataAksesException;
import com.kelompoka4.pbo2.dao.KategoriDao;
import com.kelompoka4.pbo2.dao.jdbc.KategoriDaoJdbc;
import com.kelompoka4.pbo2.model.kategori;
import com.kelompoka4.pbo2.view.KategoriPanel;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 * 
 * @author Akmall
 */
public class KategoriController {
    private final KategoriDao kategoriDao;
    private final KategoriPanel view;

    public KategoriController(KategoriPanel view) {
        this(view, new KategoriDaoJdbc());
    }

    public KategoriController(KategoriPanel view, KategoriDao kategoriDao) {
        this.view = view;
        this.kategoriDao = kategoriDao;
        initListeners();
        muatData();
    }

    private void initListeners() {
        view.getBtnTambah().addActionListener(e -> tambahKategori());
        view.getBtnUbah().addActionListener(e -> ubahKategori());
        view.getBtnHapus().addActionListener(e -> hapusKategori());
        view.getBtnReset().addActionListener(e -> view.resetForm());
    }

    public void muatData() {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);
        try {
            List<kategori> daftar = kategoriDao.cariSemua();
            for (kategori item : daftar) {
                model.addRow(new Object[]{
                    item.getIdKategori(),
                    item.getNamaKategori()
                });
            }
        } catch (DataAksesException ex) {
            view.tampilkanError(ex.getMessage());
        }
    }

    public void tambahKategori() {
        String nama = view.getTxtNamaKategori().getText().trim();
        if (nama.isEmpty()) {
            view.tampilkanError("Nama kategori wajib diisi.");
            return;
        }
        try {
            kategori baru = new kategori();
            baru.setNamaKategori(nama);
            kategoriDao.simpan(baru);
            view.tampilkanPesan("Kategori berhasil ditambahkan.");
            view.resetForm();
            muatData();
        } catch (DataAksesException ex) {
            view.tampilkanError(ex.getMessage());
        }
    }

    public void ubahKategori() {
        int id = view.getSelectedKategoriId();
        if (id <= 0) {
            view.tampilkanError("Pilih baris kategori yang ingin diubah.");
            return;
        }
        String nama = view.getTxtNamaKategori().getText().trim();
        if (nama.isEmpty()) {
            view.tampilkanError("Nama kategori wajib diisi.");
            return;
        }
        try {
            boolean berhasil = kategoriDao.ubah(new kategori(id, nama));
            if (berhasil) {
                view.tampilkanPesan("Kategori berhasil diubah.");
                view.resetForm();
                muatData();
            } else {
                view.tampilkanError("Data kategori tidak ditemukan.");
            }
        } catch (DataAksesException ex) {
            view.tampilkanError(ex.getMessage());
        }
    }

    public void hapusKategori() {
        int id = view.getSelectedKategoriId();
        if (id <= 0) {
            view.tampilkanError("Pilih baris kategori yang ingin dihapus.");
            return;
        }
        try {
            boolean berhasil = kategoriDao.hapus(id);
            if (berhasil) {
                view.tampilkanPesan("Kategori berhasil dihapus.");
                view.resetForm();
                muatData();
            } else {
                view.tampilkanError("Kategori gagal dihapus.");
            }
        } catch (DataAksesException ex) {
            view.tampilkanError(ex.getMessage());
        }
    }
}