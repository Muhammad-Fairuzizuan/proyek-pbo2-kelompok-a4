CREATE DATABASE IF NOT EXISTS kakeko_db;
USE kakeko_db;

CREATE TABLE IF NOT EXISTS kategori (
    id_kategori INT AUTO_INCREMENT PRIMARY KEY,
    nama_kategori VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS menu (
    id_menu INT AUTO_INCREMENT PRIMARY KEY,
    id_kategori INT NOT NULL,
    nama_menu VARCHAR(100) NOT NULL,
    harga DECIMAL(12,2) NOT NULL DEFAULT 0.00 CHECK (harga >= 0),
    stok INT NOT NULL DEFAULT 0 CHECK (stok >= 0),
    aktif BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT fk_menu_kategori FOREIGN KEY (id_kategori)
        REFERENCES kategori(id_kategori) ON DELETE RESTRICT
);

INSERT IGNORE INTO kategori (id_kategori, nama_kategori) VALUES
(1, 'Kopi Hitam'),
(2, 'Kopi Susu'),
(3, 'Non-Kopi'),
(4, 'Snack'),
(5, 'Signature');

INSERT IGNORE INTO menu (id_menu, id_kategori, nama_menu, harga, stok, aktif) VALUES
(1, 1, 'Americano', 18000.00, 25, TRUE),
(2, 1, 'Kopi Tubruk Gayo', 15000.00, 30, TRUE),
(3, 2, 'Kopi Susu Gula Aren', 22000.00, 20, TRUE),
(4, 3, 'Matcha Latte', 24000.00, 15, TRUE),
(5, 4, 'Croissant Butter', 20000.00, 12, TRUE);