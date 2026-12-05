package com.kelompoka4.pbo2.model;

public class Menu {
    private int idMenu;
    private kategori kategori;
    private String namaMenu;
    private double harga;
    private int stok;
    private boolean aktif;

    public Menu() {
        this.stok = 0;
        this.aktif = true;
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

    public boolean isTersedia() {
        return aktif && stok > 0;
    }

    @Override
    public String toString() {
        return namaMenu;
    }
}