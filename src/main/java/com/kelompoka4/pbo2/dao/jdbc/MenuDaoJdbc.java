package com.kelompoka4.pbo2.dao.jdbc;

import com.kelompoka4.pbo2.config.Database;
import com.kelompoka4.pbo2.dao.DataAksesException;
import com.kelompoka4.pbo2.dao.MenuDao;
import com.kelompoka4.pbo2.model.Menu;
import com.kelompoka4.pbo2.model.kategori;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MenuDaoJdbc implements MenuDao {
    private static final String SQL_CARI_SEMUA =
            "SELECT m.id_menu, m.id_kategori, k.nama_kategori, m.nama_menu, m.harga, m.stok, m.aktif "
                    + "FROM menu m LEFT JOIN kategori k ON m.id_kategori = k.id_kategori "
                    + "ORDER BY m.id_menu";
    private static final String SQL_CARI_ID =
            "SELECT m.id_menu, m.id_kategori, k.nama_kategori, m.nama_menu, m.harga, m.stok, m.aktif "
                    + "FROM menu m LEFT JOIN kategori k ON m.id_kategori = k.id_kategori "
                    + "WHERE m.id_menu = ?";
    private static final String SQL_CARI_KATEGORI =
            "SELECT m.id_menu, m.id_kategori, k.nama_kategori, m.nama_menu, m.harga, m.stok, m.aktif "
                    + "FROM menu m LEFT JOIN kategori k ON m.id_kategori = k.id_kategori "
                    + "WHERE m.id_kategori = ? ORDER BY m.id_menu";
    private static final String SQL_SIMPAN =
            "INSERT INTO menu (id_kategori, nama_menu, harga, stok, aktif) VALUES (?, ?, ?, ?, ?)";
    private static final String SQL_UBAH =
            "UPDATE menu SET id_kategori = ?, nama_menu = ?, harga = ?, stok = ?, aktif = ? WHERE id_menu = ?";
    private static final String SQL_HAPUS =
            "DELETE FROM menu WHERE id_menu = ?";

    @Override
    public List<Menu> cariSemua() {
        List<Menu> daftar = new ArrayList<>();
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(SQL_CARI_SEMUA);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                daftar.add(petakanBaris(rs));
            }
            return daftar;
        } catch (SQLException e) {
            throw new DataAksesException("Gagal mengambil daftar menu", e);
        }
    }

    @Override
    public Optional<Menu> cariBerdasarkanId(int idMenu) {
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(SQL_CARI_ID)) {
            ps.setInt(1, idMenu);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(petakanBaris(rs));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari menu id=" + idMenu, e);
        }
    }

    @Override
    public List<Menu> cariBerdasarkanKategori(int idKategori) {
        List<Menu> daftar = new ArrayList<>();
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(SQL_CARI_KATEGORI)) {
            ps.setInt(1, idKategori);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    daftar.add(petakanBaris(rs));
                }
            }
            return daftar;
        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari menu kategori id=" + idKategori, e);
        }
    }

    @Override
    public Menu simpan(Menu item) {
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(
                     SQL_SIMPAN, Statement.RETURN_GENERATED_KEYS)) {
            int idKategori = (item.getKategori() != null) ? item.getKategori().getIdKategori() : 0;
            ps.setInt(1, idKategori);
            ps.setString(2, item.getNamaMenu());
            ps.setDouble(3, item.getHarga());
            ps.setInt(4, item.getStok());
            ps.setBoolean(5, item.isAktif());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    item.setIdMenu(keys.getInt(1));
                }
            }
            return item;
        } catch (SQLException e) {
            throw new DataAksesException("Gagal menyimpan menu", e);
        }
    }

    @Override
    public boolean ubah(Menu item) {
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(SQL_UBAH)) {
            int idKategori = (item.getKategori() != null) ? item.getKategori().getIdKategori() : 0;
            ps.setInt(1, idKategori);
            ps.setString(2, item.getNamaMenu());
            ps.setDouble(3, item.getHarga());
            ps.setInt(4, item.getStok());
            ps.setBoolean(5, item.isAktif());
            ps.setInt(6, item.getIdMenu());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DataAksesException("Gagal mengubah menu", e);
        }
    }

    @Override
    public boolean hapus(int idMenu) {
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(SQL_HAPUS)) {
            ps.setInt(1, idMenu);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DataAksesException("Gagal menghapus menu id=" + idMenu, e);
        }
    }

    private Menu petakanBaris(ResultSet rs) throws SQLException {
        kategori kat = new kategori();
        kat.setIdKategori(rs.getInt("id_kategori"));
        kat.setNamaKategori(rs.getString("nama_kategori"));

        Menu item = new Menu();
        item.setIdMenu(rs.getInt("id_menu"));
        item.setKategori(kat);
        item.setNamaMenu(rs.getString("nama_menu"));
        item.setHarga(rs.getDouble("harga"));
        item.setStok(rs.getInt("stok"));
        item.setAktif(rs.getBoolean("aktif"));
        return item;
    }
}