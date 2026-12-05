/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kelompoka4.pbo2.controller;

import com.kelompoka4.pbo2.dao.MenuDao;
import com.kelompoka4.pbo2.dao.jdbc.MenuDaoJdbc;
import com.kelompoka4.pbo2.model.DetailPesanan;
import com.kelompoka4.pbo2.model.Menu;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Akmall
 */
public class TransaksiController {
    private final MenuDao menuDao;
    private final List<DetailPesanan> keranjang = new ArrayList<>();

    public TransaksiController() {
        this(new MenuDaoJdbc());
    }

    public TransaksiController(MenuDao menuDao) {
        this.menuDao = menuDao;
    }

    public boolean tambahPesanan(Menu menu, int jumlah) {
        if (menu == null || jumlah <= 0 || !menu.isTersedia() || jumlah > menu.getStok()) {
            return false;
        }
        for (DetailPesanan d : keranjang) {
            if (d.getMenu() != null && d.getMenu().getIdMenu() == menu.getIdMenu()) {
                int totalQty = d.getJumlah() + jumlah;
                if (totalQty > menu.getStok()) {
                    return false;
                }
                d.setJumlah(totalQty);
                return true;
            }
        }
        keranjang.add(new DetailPesanan(menu, jumlah));
        return true;
    }

    public void hapusPesanan(int idMenu) {
        keranjang.removeIf(d -> d.getMenu() != null && d.getMenu().getIdMenu() == idMenu);
    }

    public void resetKeranjang() {
        keranjang.clear();
    }

    public List<DetailPesanan> getKeranjang() {
        return List.copyOf(keranjang);
    }

    public double hitungTotal() {
        double total = 0.0;
        for (DetailPesanan d : keranjang) {
            total += d.hitungSubtotal();
        }
        return total;
    }

    public double hitungKembalian(double bayar) {
        return bayar - hitungTotal();
    }

    public boolean bayar(double uangBayar) {
        double total = hitungTotal();
        if (keranjang.isEmpty() || uangBayar < total) {
            return false;
        }
        for (DetailPesanan d : keranjang) {
            Menu m = d.getMenu();
            if (m != null) {
                int sisa = Math.max(0, m.getStok() - d.getJumlah());
                m.setStok(sisa);
                menuDao.ubah(m);
            }
        }
        resetKeranjang();
        return true;
    }
}
