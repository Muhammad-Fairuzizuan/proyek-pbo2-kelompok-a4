/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kelompoka4.pbo2.model;

/**
 *
 * @author FERDY
 */
public class Menu {

    private int idMenu;
    private kategori kategori; // relasi: Kategori 1 --- 0..* Menu
    private String namaMenu;
    private double harga;
    private int stok;
    private boolean aktif;

    public Menu() {
        this.stok = 0;
        this.aktif = true; // sesuai DEFAULT di database
    }

    public Menu(int idMenu, kategori kategori, String namaMenu, double harga, int stok, boolean aktif) {
        this.idMenu = idMenu;
        this.kategori = kategori;
        this.namaMenu = namaMenu;
        this.harga = harga;
        this.stok = stok;
        this.aktif = aktif;
    }

    public int getIdMenu() {
        return idMenu;
    }

    public void setIdMenu(int idMenu) {
        this.idMenu = idMenu;
    }

    public kategori getKategori() {
        return kategori;
    }

    public void setKategori(kategori kategori) {
        this.kategori = kategori;
    }

    public String getNamaMenu() {
        return namaMenu;
    }

    public void setNamaMenu(String namaMenu) {
        this.namaMenu = namaMenu;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    public boolean isAktif() {
        return aktif;
    }

    public void setAktif(boolean aktif) {
        this.aktif = aktif;
    }

    /**
     * Menu tersedia jika aktif dan stok masih ada (dipakai skenario "menu tidak
     * tersedia").
     */
    public boolean isTersedia() {
        return aktif && stok > 0;
    }

    @Override
    public String toString() {
        return namaMenu;
    }
}
