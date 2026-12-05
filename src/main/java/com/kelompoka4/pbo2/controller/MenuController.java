/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kelompoka4.pbo2.controller;

import com.kelompoka4.pbo2.dao.DataAksesException;
import com.kelompoka4.pbo2.dao.KategoriDao;
import com.kelompoka4.pbo2.dao.MenuDao;
import com.kelompoka4.pbo2.dao.jdbc.MenuDaoJdbc;
import com.kelompoka4.pbo2.dao.memori.KategoriDaoMemori;
import com.kelompoka4.pbo2.model.Menu;
import com.kelompoka4.pbo2.model.kategori;
import com.kelompoka4.pbo2.view.MenuPanel;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import javax.swing.DefaultComboBoxModel;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Akmall
 */
public class MenuController {
    private final MenuDao menuDao;
    private final KategoriDao kategoriDao;
    private final MenuPanel view;

    public MenuController(MenuPanel view) {
        this(view, new MenuDaoJdbc(), new KategoriDaoMemori());
    }

    public MenuController(MenuPanel view, MenuDao menuDao, KategoriDao kategoriDao) {
        this.view = view;
        this.menuDao = menuDao;
        this.kategoriDao = kategoriDao;
        initListeners();
        muatKategoriCombo();
        muatData();
    }

    private void initListeners() {
        view.getBtnTambah().addActionListener(e -> tambahMenu());
        view.getBtnUbah().addActionListener(e -> ubahMenu());
        view.getBtnHapus().addActionListener(e -> nonaktifkanMenu());
        view.getBtnReset().addActionListener(e -> view.resetForm());
        view.getBtnCari().addActionListener(e -> cariMenu());
        view.getTxtCari().addActionListener(e -> cariMenu());
    }

    public void muatKategoriCombo() {
        DefaultComboBoxModel<Object> comboModel = (DefaultComboBoxModel<Object>) view.getCmbKategori().getModel();
        comboModel.removeAllElements();
        try {
            for (kategori kat : kategoriDao.cariSemua()) {
                comboModel.addElement(kat);
            }
        } catch (DataAksesException ex) {
            view.tampilkanError(ex.getMessage());
        }
    }

    public void muatData() {
        try {
            tampilkanKeTabel(menuDao.cariSemua());
        } catch (DataAksesException ex) {
            tampilkanKeTabel(Collections.emptyList());
        }
    }

    public void cariMenu() {
        String keyword = view.getTxtCari().getText().trim().toLowerCase();
        try {
            List<Menu> semua = menuDao.cariSemua();
            if (keyword.isEmpty()) {
                tampilkanKeTabel(semua);
                return;
            }
            List<Menu> hasil = semua.stream()
                    .filter(m -> m.getNamaMenu() != null && m.getNamaMenu().toLowerCase().contains(keyword))
                    .toList();
            tampilkanKeTabel(hasil);
        } catch (DataAksesException ex) {
            view.tampilkanError(ex.getMessage());
        }
    }

    private void tampilkanKeTabel(List<Menu> daftar) {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);
        for (Menu m : daftar) {
            String namaKat = (m.getKategori() != null && m.getKategori().getNamaKategori() != null)
                    ? m.getKategori().getNamaKategori()
                    : "-";
            String statusText = m.isAktif() ? "Aktif" : "Nonaktif";
            model.addRow(new Object[]{
                m.getIdMenu(),
                m.getNamaMenu(),
                namaKat,
                String.format("Rp %,.0f", m.getHarga()),
                m.getStok(),
                statusText
            });
        }
    }

    private kategori ambilKategoriTerpilih() {
        Object selected = view.getCmbKategori().getSelectedItem();
        if (selected instanceof kategori kat) {
            return kat;
        }
        if (selected != null) {
            String namaDipilih = selected.toString();
            for (kategori kat : kategoriDao.cariSemua()) {
                if (namaDipilih.equalsIgnoreCase(kat.getNamaKategori())) {
                    return kat;
                }
            }
        }
        return null;
    }

    public void tambahMenu() {
        String nama = view.getTxtNamaMenu().getText().trim();
        kategori kat = ambilKategoriTerpilih();
        if (nama.isEmpty() || kat == null) {
            view.tampilkanError("Nama menu dan kategori wajib diisi.");
            return;
        }
        try {
            double harga = Double.parseDouble(view.getTxtHarga().getText().trim());
            int stok = Integer.parseInt(view.getTxtStok().getText().trim());
            if (harga < 0 || stok < 0) {
                view.tampilkanError("Harga dan stok tidak boleh negatif.");
                return;
            }
            Menu baru = new Menu();
            baru.setNamaMenu(nama);
            baru.setKategori(kat);
            baru.setHarga(harga);
            baru.setStok(stok);
            baru.setAktif(view.getChkAktif().isSelected());

            menuDao.simpan(baru);
            view.tampilkanPesan("Menu berhasil ditambahkan.");
            view.resetForm();
            muatData();
        } catch (NumberFormatException ex) {
            view.tampilkanError("Format harga atau stok harus berupa angka.");
        } catch (DataAksesException ex) {
            view.tampilkanError(ex.getMessage());
        }
    }

    public void ubahMenu() {
        int id = view.getSelectedMenuId();
        if (id <= 0) {
            view.tampilkanError("Pilih baris menu yang ingin diubah.");
            return;
        }
        String nama = view.getTxtNamaMenu().getText().trim();
        kategori kat = ambilKategoriTerpilih();
        if (nama.isEmpty() || kat == null) {
            view.tampilkanError("Nama menu dan kategori wajib diisi.");
            return;
        }
        try {
            double harga = Double.parseDouble(view.getTxtHarga().getText().trim());
            int stok = Integer.parseInt(view.getTxtStok().getText().trim());
            if (harga < 0 || stok < 0) {
                view.tampilkanError("Harga dan stok tidak boleh negatif.");
                return;
            }
            Menu diubah = new Menu(id, kat, nama, harga, stok, view.getChkAktif().isSelected());
            if (menuDao.ubah(diubah)) {
                view.tampilkanPesan("Menu berhasil diubah.");
                view.resetForm();
                muatData();
            } else {
                view.tampilkanError("Menu tidak ditemukan.");
            }
        } catch (NumberFormatException ex) {
            view.tampilkanError("Format harga atau stok harus berupa angka.");
        } catch (DataAksesException ex) {
            view.tampilkanError(ex.getMessage());
        }
    }

    public void nonaktifkanMenu() {
        int id = view.getSelectedMenuId();
        if (id <= 0) {
            view.tampilkanError("Pilih baris menu yang ingin dinonaktifkan.");
            return;
        }
        try {
            Optional<Menu> opt = menuDao.cariBerdasarkanId(id);
            if (opt.isEmpty()) {
                view.tampilkanError("Menu tidak ditemukan.");
                return;
            }
            Menu menu = opt.get();
            menu.setAktif(false);
            if (menuDao.ubah(menu)) {
                view.tampilkanPesan("Menu berhasil dinonaktifkan.");
                view.resetForm();
                muatData();
            }
        } catch (DataAksesException ex) {
            view.tampilkanError(ex.getMessage());
        }
    }
}