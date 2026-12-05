/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kelompoka4.pbo2.dao.memori;
import com.kelompoka4.pbo2.dao.KategoriDao;
import com.kelompoka4.pbo2.model.kategori;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
/**
 *
 * @author Fachri Albar (2410010211)
 */

public class KategoriDaoMemori implements KategoriDao {
private final List<kategori> daftarKategori = new ArrayList<>();
    private int autoIncrementId = 1;

    public KategoriDaoMemori() {
        simpan(new kategori(0, "Kopi Espresso"));
        simpan(new kategori(0, "Non-Kopi"));
        simpan(new kategori(0, "Makanan Ringan"));
    }

    @Override
    public List<kategori> cariSemua() {
        return new ArrayList<>(daftarKategori);
    }

    @Override
    public Optional<kategori> cariBerdasarkanId(int idKategori) {
        for (kategori k : daftarKategori) {
            if (k.getIdKategori() == idKategori) {
                return Optional.of(k);
            }
        }
        return Optional.empty();
    }

    @Override
    public kategori simpan(kategori item) {
        if (item.getIdKategori() <= 0) {
            item.setIdKategori(autoIncrementId++);
        }
        daftarKategori.add(item);
        return item;
    }

    @Override
    public boolean ubah(kategori item) {
        for (int i = 0; i < daftarKategori.size(); i++) {
            if (daftarKategori.get(i).getIdKategori() == item.getIdKategori()) {
                daftarKategori.set(i, item);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean hapus(int idKategori) {
        return daftarKategori.removeIf(k -> k.getIdKategori() == idKategori);
    }
}
