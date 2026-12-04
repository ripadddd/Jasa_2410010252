package rental;

import static rental.Kolom.tanggal;
import static rental.Kolom.teks;

/**
 * CRUD tabel transaksi.
 *
 * Tabel transaksi tidak memiliki primary key tunggal, sehingga kunci
 * yang dipakai adalah kombinasi id_rental + id_customer + id_mobil.
 */
public class FrameTransaksi extends FrameCrud {

    public FrameTransaksi() {
        super("Frame Transaksi", "transaksi",
                new Kolom("id_rental", "Id Rental", Kolom.Tipe.ANGKA, true, true, false),
                new Kolom("id_customer", "Id Customer", Kolom.Tipe.ANGKA, true, true, false),
                new Kolom("id_mobil", "Id Mobil", Kolom.Tipe.ANGKA, true, true, false),
                tanggal("tanggal_rental", "Tanggal Rental", true),
                tanggal("tanggal_kembali", "Tanggal Kembali", true),
                teks("harga", "Harga", false),
                teks("denda", "Denda", false),
                teks("total_denda", "Total Denda", false),
                tanggal("tanggal_pengembalian", "Tanggal Pengembalian", false),
                teks("status_pengembalian", "Status Pengembalian", false),
                teks("status_rental", "Status Rental", false),
                teks("bukti_pembayaran", "Bukti Pembayaran", false),
                new Kolom("status_pembayaran", "Status Pembayaran", Kolom.Tipe.ANGKA, false, false, false)
        );
    }
}
