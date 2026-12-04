package rental;

/**
 * Definisi satu kolom pada form CRUD.
 */
public class Kolom {

    public enum Tipe {
        TEKS,
        ANGKA,
        TANGGAL
    }

    public final String nama;      // nama kolom di database
    public final String label;     // label yang tampil di form
    public final Tipe tipe;
    public final boolean wajib;
    public final boolean kunci;
    public final boolean auto;

    public Kolom(String nama, String label, Tipe tipe, boolean wajib,
            boolean kunci, boolean auto) {
        this.nama = nama;
        this.label = label;
        this.tipe = tipe;
        this.wajib = wajib;
        this.kunci = kunci;
        this.auto = auto;
    }

    /** Kolom teks biasa. */
    public static Kolom teks(String nama, String label, boolean wajib) {
        return new Kolom(nama, label, Tipe.TEKS, wajib, false, false);
    }

    /** Kolom angka (int). */
    public static Kolom angka(String nama, String label, boolean wajib) {
        return new Kolom(nama, label, Tipe.ANGKA, wajib, false, false);
    }

    /** Kolom tanggal dengan format yyyy-MM-dd. */
    public static Kolom tanggal(String nama, String label, boolean wajib) {
        return new Kolom(nama, label, Tipe.TANGGAL, wajib, false, false);
    }
}
