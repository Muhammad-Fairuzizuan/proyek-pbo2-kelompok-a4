package com.kelompoka4.pbo2.dao;

import com.kelompoka4.pbo2.model.kategori;
import java.util.List;
import java.util.Optional;

public interface KategoriDao {
    List<kategori> cariSemua();

    Optional<kategori> cariBerdasarkanId(int idKategori);

    kategori simpan(kategori item);

    boolean ubah(kategori item);

    boolean hapus(int idKategori);
}