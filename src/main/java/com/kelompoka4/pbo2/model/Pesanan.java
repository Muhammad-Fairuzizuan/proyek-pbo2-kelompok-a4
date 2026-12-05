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
import java.util.ArrayList;
import java.util.List;

public class Pesanan {

    private int idPesanan;
    private Pengguna pengguna;               // kasir yang mencatat
    private LocalDateTime tanggal;
    private double totalBayar;
    private StatusPesanan status;
    private List<DetailPesanan> daftarDetail; // Pesanan 1 --- 1..* DetailPesanan

    public Pesanan() {
        this.tanggal = LocalDateTime.now();
        this.status = StatusPesanan.DISIMPAN; // sesuai DEFAULT di database
        this.daftarDetail = new ArrayList<>();
    }

    public Pesanan(int idPesanan, Pengguna pengguna, LocalDateTime tanggal,
            double totalBayar, StatusPesanan status) {
        this.idPesanan = idPesanan;
        this.pengguna = pengguna;
        this.tanggal = tanggal;
        this.totalBayar = totalBayar;
        this.status = status;
        this.daftarDetail = new ArrayList<>();
    }

    public void tambahDetail(DetailPesanan detail) {
        daftarDetail.add(detail);
    }

    public double hitungTotal() {
        double total = 0;
        for (DetailPesanan d : daftarDetail) {
            total += d.getSubtotal();
        }
        this.totalBayar = total;
        return total;
    }

    public int getIdPesanan() {
        return idPesanan;
    }

    public void setIdPesanan(int idPesanan) {
        this.idPesanan = idPesanan;
    }

    public Pengguna getPengguna() {
        return pengguna;
    }

    public void setPengguna(Pengguna pengguna) {
        this.pengguna = pengguna;
    }

    public LocalDateTime getTanggal() {
        return tanggal;
    }

    public void setTanggal(LocalDateTime tanggal) {
        this.tanggal = tanggal;
    }

    public double getTotalBayar() {
        return totalBayar;
    }

    public void setTotalBayar(double totalBayar) {
        this.totalBayar = totalBayar;
    }

    public StatusPesanan getStatus() {
        return status;
    }

    public void setStatus(StatusPesanan status) {
        this.status = status;
    }

    public List<DetailPesanan> getDaftarDetail() {
        return daftarDetail;
    }

    public void setDaftarDetail(List<DetailPesanan> daftarDetail) {
        this.daftarDetail = daftarDetail;
    }
}
