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

---

## Cara Menjalankan Proyek

### 1. Melalui Apache NetBeans (Disarankan)
1. Pilih **File → Open Project...** lalu arahkan ke folder repository `proyek-pbo2-kelompok-a4`.
2. Tunggu NetBeans mengunduh dependensi Maven (`flatlaf`).
3. Klik kanan proyek → **Build** (atau `F11`), lalu klik **Run** (atau `F6`).

### 2. Melalui Terminal (Maven CLI)
```bash
mvn clean compile
mvn exec:java
```

---

## Alur Pengerjaan Bertahap (Checkpoint 2)

Setiap anggota mengerjakan bagiannya pada branch masing-masing agar seluruh anggota memiliki kontribusi commit yang tercatat rapi:

1. **Tahap 1 (Muhammad Fairuzizuan)**: Setup `pom.xml` (Maven + FlatLaf), paket `dao.memori`, `App.java`, `MainFrame`, dan `README.md`.
2. **Tahap 2 (Fachri Albar)**: Implementasi model `Kategori` & `Menu` serta interface `KategoriDAO` & `MenuDAO`.
3. **Tahap 3 (Muhammad Rifaldi)**: Implementasi `KategoriDAOMemori`, `MenuDAOMemori`, dan `MenuController`.
4. **Tahap 4 (Akmal Adi Rizky)**: Pembuatan `MenuPanel` (`JPanel Form` NetBeans) dan integrasi penuh dengan `MainFrame` menggunakan DAO memori.
