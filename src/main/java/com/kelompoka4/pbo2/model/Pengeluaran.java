/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kelompoka4.pbo2.model;

/**
 *
 * @author FERDY
 */
import java.time.LocalDate;

public class Pengeluaran {

    private int idPengeluaran;
    private Pengguna pengguna; // Pengguna 1 --- 0..* Pengeluaran (dicatat oleh)
    private LocalDate tanggal;
    private String keterangan;
    private double nominal;

    public Pengeluaran() {
        this.tanggal = LocalDate.now();
    }

    public Pengeluaran(int idPengeluaran, Pengguna pengguna, LocalDate tanggal,
            String keterangan, double nominal) {
        this.idPengeluaran = idPengeluaran;
        this.pengguna = pengguna;
        this.tanggal = tanggal;
        this.keterangan = keterangan;
        this.nominal = nominal;
    }

    public int getIdPengeluaran() {
        return idPengeluaran;
    }

    public void setIdPengeluaran(int idPengeluaran) {
        this.idPengeluaran = idPengeluaran;
    }

    public Pengguna getPengguna() {
        return pengguna;
    }

    public void setPengguna(Pengguna pengguna) {
        this.pengguna = pengguna;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public void setTanggal(LocalDate tanggal) {
        this.tanggal = tanggal;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    public double getNominal() {
        return nominal;
    }

    public void setNominal(double nominal) {
        this.nominal = nominal;
    }
}
