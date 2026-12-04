package rental;

import static rental.Kolom.teks;

/**
 * CRUD tabel type (jenis mobil).
 */
public class FrameTypeMobil extends FrameCrud {

    public FrameTypeMobil() {
        super("Frame Type Mobil", "type",
                new Kolom("id_type", "Id Type", Kolom.Tipe.ANGKA, false, true, true),
                teks("kode_type", "Kode Type", true),
                teks("nama_type", "Nama Type", true)
        );
    }
}
