/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kelompoka4.pbo2.model;

/**
 *
 * @author FERDY
 */
import java.time.LocalDateTime;

public class Pembayaran {

    private int idPembayaran;
    private Pesanan pesanan; // Pesanan 1 --- 0..1 Pembayaran
    private LocalDateTime tanggalBayar;
    private MetodePembayaran metode;
    private double nominalDiterima;
    private double kembalian;

    public Pembayaran() {
        this.tanggalBayar = LocalDateTime.now();
        this.metode = MetodePembayaran.TUNAI; // sesuai DEFAULT di database
    }

    public Pembayaran(int idPembayaran, Pesanan pesanan, LocalDateTime tanggalBayar,
            MetodePembayaran metode, double nominalDiterima, double kembalian) {
        this.idPembayaran = idPembayaran;
        this.pesanan = pesanan;
        this.tanggalBayar = tanggalBayar;
        this.metode = metode;
        this.nominalDiterima = nominalDiterima;
        this.kembalian = kembalian;
    }

    public int getIdPembayaran() {
        return idPembayaran;
    }

    public void setIdPembayaran(int idPembayaran) {
        this.idPembayaran = idPembayaran;
    }

    public Pesanan getPesanan() {
        return pesanan;
    }

    public void setPesanan(Pesanan pesanan) {
        this.pesanan = pesanan;
    }

    public LocalDateTime getTanggalBayar() {
        return tanggalBayar;
    }

    public void setTanggalBayar(LocalDateTime tanggalBayar) {
        this.tanggalBayar = tanggalBayar;
    }

    public MetodePembayaran getMetode() {
        return metode;
    }

    public void setMetode(MetodePembayaran metode) {
        this.metode = metode;
    }

    public double getNominalDiterima() {
        return nominalDiterima;
    }

    public void setNominalDiterima(double nominalDiterima) {
        this.nominalDiterima = nominalDiterima;
    }

    public double getKembalian() {
        return kembalian;
    }

    public void setKembalian(double kembalian) {
        this.kembalian = kembalian;
    }
}
