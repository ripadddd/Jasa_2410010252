package rental;

import static rental.Kolom.teks;

/**
 * CRUD tabel mobil.
 */
public class FrameMobil extends FrameCrud {

    public FrameMobil() {
        super("Frame Mobil", "mobil",
                new Kolom("id_mobil", "Id Mobil", Kolom.Tipe.ANGKA, false, true, true),
                teks("kode_type", "Kode Type", true),
                teks("merk", "Merk", true),
                teks("no_plat", "No Plat", true),
                teks("warna", "Warna", false),
                teks("tahun", "Tahun", false),
                teks("status", "Status", true),
                teks("harga", "Harga", false),
                teks("denda", "Denda", false),
                teks("gambar", "Gambar", false)
        );
    }
}
