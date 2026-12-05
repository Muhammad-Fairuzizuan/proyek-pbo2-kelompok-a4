/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kelompoka4.pbo2.model;

/**
 *
 * @author FERDY
 */
public class DetailPesanan {

    private int idDetail;
    private Menu menu;          // relasi: Menu 1 --- 0..* DetailPesanan
    private int jumlah;
    private double hargaSatuan; // disalin dari menu saat transaksi, agar riwayat tidak berubah
    private double subtotal;

    public DetailPesanan() {
    }

    /**
     * Membuat detail dari menu; harga satuan diambil dari harga menu saat ini.
     */
    public DetailPesanan(Menu menu, int jumlah) {
        this.menu = menu;
        this.jumlah = jumlah;
        this.hargaSatuan = menu.getHarga();
        hitungSubtotal();
    }

    public DetailPesanan(int idDetail, Menu menu, int jumlah, double hargaSatuan, double subtotal) {
        this.idDetail = idDetail;
        this.menu = menu;
        this.jumlah = jumlah;
        this.hargaSatuan = hargaSatuan;
        this.subtotal = subtotal;
    }

    public double hitungSubtotal() {
        this.subtotal = hargaSatuan * jumlah;
        return subtotal;
    }

    public int getIdDetail() {
        return idDetail;
    }

    public void setIdDetail(int idDetail) {
        this.idDetail = idDetail;
    }

    public Menu getMenu() {
        return menu;
    }

    public void setMenu(Menu menu) {
        this.menu = menu;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
        hitungSubtotal();
    }

    public double getHargaSatuan() {
        return hargaSatuan;
    }

    public void setHargaSatuan(double hargaSatuan) {
        this.hargaSatuan = hargaSatuan;
        hitungSubtotal();
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }
}
