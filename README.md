# Jasa_2410010252 — Aplikasi Rental Mobil (Database `rental_mobil`)

Project NetBeans: **Jasa_2410010252**

Versi ini memakai **tampilan/pola yang sama** dengan aplikasi sebelumnya
(menu utama + form CRUD, label di kiri, field di kanan, tombol
SIMPAN/UBAH/HAPUS, tabel data di bawah), tetapi data dan kolomnya sudah
disesuaikan dengan database **`rental_mobil`**.

## Konfigurasi database

Konfigurasi ada di `src/rental/Koneksi.java`:

```java
URL      = "jdbc:mysql://localhost:3306/rental_mobil?...";
USER     = "root";
PASSWORD = "";
```

- Port : **3306**
- User : **root**
- Password : kosong (XAMPP/Laragon default)
- Database : **rental_mobil**

Jika MySQL Anda memakai password, ubah nilai `PASSWORD` di file tersebut.

## Cara menjalankan

1. Pastikan MySQL sudah berjalan dan database `rental_mobil` sudah ada.
2. Buka project ini di NetBeans.
3. Tekan **F6** (Run Project), atau klik kanan project → **Run**.
4. Main class yang dipakai: `rental.RentalMobil` (sudah diatur di
   `nbproject/project.properties`).

Driver JDBC yang dipakai: `lib/mysql-connector-java-5.1.23-bin.jar`
(sudah disalin ke dalam project).

## Frame yang tersedia

| Frame | Tabel | Keterangan |
|---|---|---|
| `FrameUtamaRental` | - | Halaman utama / menu |
| `FrameTypeMobil` | `type` | CRUD jenis/tipe mobil |
| `FrameMobil` | `mobil` | CRUD data mobil |
| `FrameRental` | `rental` | CRUD transaksi rental |
| `FrameTransaksi` | `transaksi` | CRUD transaksi pembayaran/pengembalian |

Total: **1 frame utama + 4 frame CRUD = 5 frame**.

## Fitur

- Menampilkan seluruh data tabel saat frame dibuka.
- Simpan, ubah, dan hapus data.
- Validasi field wajib, angka, dan tanggal (`yyyy-MM-dd`).
- Pencarian otomatis: ketik ID di field kunci, data lain terisi otomatis.
- Klik baris tabel untuk mengisi form.
- Deteksi data duplikat berdasarkan kunci.
- Konfirmasi sebelum menghapus.
- ID auto increment boleh dikosongkan saat menambah data baru
  (database akan membuat ID otomatis).

## Catatan

- Untuk `mobil.kode_type`, isi dengan `kode_type` yang ada di tabel `type`
  (contoh: `SDN`, `MPV`, `SUV`).
- Untuk `rental.id_customer` dan `transaksi.id_customer`, isi dengan ID
  customer yang valid.
- Untuk `transaksi`, kunci yang dipakai adalah kombinasi
  `id_rental + id_customer + id_mobil`.
- Package `frame` lama sudah dihapus. Package `crud` lama masih ada
  sebagai arsip, tetapi aplikasi yang dijalankan adalah `rental.RentalMobil`.
- Frame `FrameAdmin` dan `FrameCustomer` sudah dihapus dari menu.
