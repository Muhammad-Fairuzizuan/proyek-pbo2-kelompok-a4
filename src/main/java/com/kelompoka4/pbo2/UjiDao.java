package com.kelompoka4.pbo2;

import com.kelompoka4.pbo2.dao.KategoriDao;
import com.kelompoka4.pbo2.dao.MenuDao;
import com.kelompoka4.pbo2.dao.jdbc.KategoriDaoJdbc;
import com.kelompoka4.pbo2.dao.jdbc.MenuDaoJdbc;
import com.kelompoka4.pbo2.model.Menu;
import com.kelompoka4.pbo2.model.kategori;
import java.util.List;

public class UjiDao {
    public static void main(String[] args) {
        KategoriDao kategoriDao = new KategoriDaoJdbc();
        MenuDao menuDao = new MenuDaoJdbc();

        List<kategori> daftarKategori = kategoriDao.cariSemua();
        System.out.println("=== DAFTAR KATEGORI (" + daftarKategori.size() + ") ===");
        for (kategori k : daftarKategori) {
            System.out.println(k.getIdKategori() + " - " + k.getNamaKategori());
        }

        List<Menu> daftarMenu = menuDao.cariSemua();
        System.out.println("\n=== DAFTAR MENU (" + daftarMenu.size() + ") ===");
        for (Menu m : daftarMenu) {
            String namaKat = (m.getKategori() != null) ? m.getKategori().getNamaKategori() : "-";
            System.out.println(
                    m.getIdMenu() + " | " + m.getNamaMenu()
                            + " | Kategori: " + namaKat
                            + " | Harga: " + m.getHarga()
                            + " | Stok: " + m.getStok()
            );
        }
    }
}