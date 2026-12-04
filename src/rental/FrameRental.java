package rental;

import static rental.Kolom.tanggal;
import static rental.Kolom.teks;

/**
 * CRUD tabel rental.
 */
public class FrameRental extends FrameCrud {

    public FrameRental() {
        super("Frame Rental", "rental",
                new Kolom("id_rental", "Id Rental", Kolom.Tipe.ANGKA, false, true, true),
                new Kolom("id_customer", "Id Customer", Kolom.Tipe.ANGKA, true, false, false),
                tanggal("tanggal_rental", "Tanggal Rental", true),
                tanggal("tanggal_kembali", "Tanggal Kembali", true),
                tanggal("tanggal_pengembalian", "Tanggal Pengembalian", false),
                teks("status_rental", "Status Rental", true),
                teks("status_pengembalian", "Status Pengembalian", false)
        );
    }
}
