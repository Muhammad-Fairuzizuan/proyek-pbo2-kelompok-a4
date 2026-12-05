package com.kelompoka4.pbo2.controller;

import com.kelompoka4.pbo2.dao.KategoriDao;
import com.kelompoka4.pbo2.model.kategori;
import java.util.List;
import java.util.Optional;

public class KategoriController {

    private final KategoriDao kategoriDao;

    public KategoriController(KategoriDao kategoriDao) {
        this.kategoriDao = kategoriDao;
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

    public boolean ubahKategori(int idKategori, String namaKategori) {
        if (namaKategori == null || namaKategori.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama kategori tidak boleh kosong!");
        }
        kategori edit = new kategori(idKategori, namaKategori.trim());
        return kategoriDao.ubah(edit);
    }

    public boolean hapusKategori(int idKategori) {
        return kategoriDao.hapus(idKategori);
    }
}