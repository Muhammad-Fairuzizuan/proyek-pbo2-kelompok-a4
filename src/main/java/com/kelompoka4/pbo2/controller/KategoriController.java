package com.kelompoka4.pbo2.controller;

import com.kelompoka4.pbo2.dao.DataAksesException;
import com.kelompoka4.pbo2.dao.KategoriDao;
import com.kelompoka4.pbo2.dao.memori.KategoriDaoMemori;
import com.kelompoka4.pbo2.model.kategori;
import com.kelompoka4.pbo2.view.KategoriPanel;
import java.util.List;
import java.util.Optional;
import javax.swing.table.DefaultTableModel;

public class KategoriController {

    private final KategoriDao kategoriDao;
    private final KategoriPanel view;

    public KategoriController(KategoriDao kategoriDao) {
        this.kategoriDao = kategoriDao;
        this.view = null;
    }

    public KategoriController(KategoriPanel view) {
        this(view, new KategoriDaoMemori());
    }

    public KategoriController(KategoriPanel view, KategoriDao kategoriDao) {
        this.view = view;
        this.kategoriDao = kategoriDao;
        if (this.view != null) {
            initListeners();
            muatData();
        }
    }

    private void initListeners() {
        view.getBtnTambah().addActionListener(e -> tambahKategori());
        view.getBtnUbah().addActionListener(e -> ubahKategori());
        view.getBtnHapus().addActionListener(e -> hapusKategori());
        view.getBtnReset().addActionListener(e -> view.resetForm());
    }

    public void muatData() {
        if (view == null) {
            return;
        }
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);
        try {
            for (kategori item : kategoriDao.cariSemua()) {
                model.addRow(new Object[]{
                    item.getIdKategori(),
                    item.getNamaKategori()
                });
            }
        } catch (DataAksesException ex) {
            view.tampilkanError(ex.getMessage());
        }
    }

    public List<kategori> ambilSemuaKategori() {
        return kategoriDao.cariSemua();
    }

    public Optional<kategori> cariKategori(int idKategori) {
        return kategoriDao.cariBerdasarkanId(idKategori);
    }

    public kategori tambahKategori(String namaKategori) {
        if (namaKategori == null || namaKategori.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama kategori tidak boleh kosong!");
        }
        kategori baru = new kategori(0, namaKategori.trim());
        return kategoriDao.simpan(baru);
    }

    public void tambahKategori() {
        if (view == null) {
            return;
        }
        String nama = view.getTxtNamaKategori().getText().trim();
        try {
            tambahKategori(nama);
            view.tampilkanPesan("Kategori berhasil ditambahkan.");
            view.resetForm();
            muatData();
        } catch (IllegalArgumentException | DataAksesException ex) {
            view.tampilkanError(ex.getMessage());
        }
    }

    public boolean ubahKategori(int idKategori, String namaKategori) {
        if (namaKategori == null || namaKategori.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama kategori tidak boleh kosong!");
        }
        kategori edit = new kategori(idKategori, namaKategori.trim());
        return kategoriDao.ubah(edit);
    }

    public void ubahKategori() {
        if (view == null) {
            return;
        }
        int id = view.getSelectedKategoriId();
        if (id <= 0) {
            view.tampilkanError("Pilih baris kategori yang ingin diubah.");
            return;
        }
        String nama = view.getTxtNamaKategori().getText().trim();
        try {
            if (ubahKategori(id, nama)) {
                view.tampilkanPesan("Kategori berhasil diubah.");
                view.resetForm();
                muatData();
            } else {
                view.tampilkanError("Data kategori tidak ditemukan.");
            }
        } catch (IllegalArgumentException | DataAksesException ex) {
            view.tampilkanError(ex.getMessage());
        }
    }

    public boolean hapusKategori(int idKategori) {
        return kategoriDao.hapus(idKategori);
    }

    public void hapusKategori() {
        if (view == null) {
            return;
        }
        int id = view.getSelectedKategoriId();
        if (id <= 0) {
            view.tampilkanError("Pilih baris kategori yang ingin dihapus.");
            return;
        }
        try {
            if (hapusKategori(id)) {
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