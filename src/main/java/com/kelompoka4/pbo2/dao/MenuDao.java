package com.kelompoka4.pbo2.dao;

import com.kelompoka4.pbo2.model.Menu;
import java.util.List;
import java.util.Optional;

public interface MenuDao {
    List<Menu> cariSemua();

    Optional<Menu> cariBerdasarkanId(int idMenu);

    List<Menu> cariBerdasarkanKategori(int idKategori);

    Menu simpan(Menu item);

    boolean ubah(Menu item);

    boolean hapus(int idMenu);
}