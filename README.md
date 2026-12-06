<img width="1408" height="768" alt="image" src="https://github.com/user-attachments/assets/574e3096-5f9e-4f0f-9dc3-ab781d0a8009" />

# KaKeKo — Aplikasi Kasir Kedai Kopi

Proyek Kelompok **A4** mata kuliah **Pemrograman Berbasis Objek 2 (PBO 2)** — Program Studi Teknik Informatika, Fakultas Teknologi Informasi, UNISKA Banjarmasin.

**KaKeKo** adalah aplikasi desktop kasir kedai kopi berbasis Java Swing + FlatLaf yang mencatat pesanan pelanggan, mengelola data master (menu, kategori, pengguna), memproses pembayaran, serta menyusun laporan penjualan dan keuangan dalam satu tempat.

---

## Anggota Kelompok A4

| No | Nama | NPM | Peran / Fokus Checkpoint 2 |
| --- | --- | --- | --- |
| 1 | Muhammad Fairuzizuan | 2510010490 | Ketua Kelompok — Setup Maven, FlatLaf, struktur paket, `App` & `MainFrame`, README |
| 2 | Fachri Albar | 2410010211 | Model (`Kategori`, `Menu`) & Interface DAO (`KategoriDAO`, `MenuDAO`) |
| 3 | Muhammad Rifaldi | 2410010153 | Implementasi DAO di memori (`dao.memori`) & `MenuController` |
| 4 | Akmal Adi Rizky | 2410010420 | Halaman Master `MenuPanel` (`JPanel Form` NetBeans) & integrasi ke `MainFrame` |

---

## Teknologi & Dependensi

- **Java**: JDK 17+ (dikonfigurasi via `maven.compiler.release` = 17)
- **Build Tool**: Apache Maven
- **GUI**: Java Swing (NetBeans GUI Builder) + **FlatLaf 3.7.2** (`com.formdev:flatlaf`)
- **Database (tahap berikutnya)**: MySQL (`database/nama_database.sql`, konfigurasi lokal melalui `config.properties` — lihat `config.example.properties`)

---

## Struktur Paket

```text
src/main/java/com/kelompoka4/pbo2/
├── App.java               # Entry point aplikasi & inisialisasi FlatLaf
├── model/                 # Kelas entitas domain (Kategori, Menu, dll.)
├── dao/                   # Interface Data Access Object (KategoriDAO, MenuDAO, dll.)
│   ├── memori/            # Implementasi DAO di memori untuk prototipe Checkpoint 2
│   └── jdbc/              # Implementasi DAO JDBC/MySQL (Checkpoint berikutnya)
├── service/               # Logika bisnis (tahap transaksi & laporan)
├── controller/            # Penghubung antara View dan DAO/Service
├── view/                  # Komponen Swing / NetBeans Form (MainFrame, MenuPanel, dll.)
├── config/                # Konfigurasi koneksi database & sesi
└── util/                  # Utilitas pendukung (format mata uang, cetak struk, dll.)
```
