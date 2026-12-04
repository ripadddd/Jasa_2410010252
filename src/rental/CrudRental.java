package rental;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Operasi CRUD generik untuk database rental_mobil.
 */
public class CrudRental {

    public void simpan(String tabel, String[] kolom, String[] nilai) throws SQLException {
        StringBuilder daftarKolom = new StringBuilder();
        StringBuilder daftarNilai = new StringBuilder();
        for (int i = 0; i < kolom.length; i++) {
            if (i > 0) {
                daftarKolom.append(", ");
                daftarNilai.append(", ");
            }
            daftarKolom.append(quote(kolom[i]));
            daftarNilai.append("?");
        }

        String sql = "INSERT INTO " + quote(tabel)
                + " (" + daftarKolom + ") VALUES (" + daftarNilai + ")";

        try (PreparedStatement ps = Koneksi.get().prepareStatement(sql)) {
            for (int i = 0; i < nilai.length; i++) {
                ps.setString(i + 1, nilai[i]);
            }
            ps.executeUpdate();
        }
    }

    public void ubah(String tabel, String[] kolom, String[] nilai,
            String[] kunci, String[] nilaiKunci) throws SQLException {
        StringBuilder set = new StringBuilder();
        for (int i = 0; i < kolom.length; i++) {
            if (i > 0) {
                set.append(", ");
            }
            set.append(quote(kolom[i])).append(" = ?");
        }

        String sql = "UPDATE " + quote(tabel)
                + " SET " + set
                + " WHERE " + where(kunci);

        try (PreparedStatement ps = Koneksi.get().prepareStatement(sql)) {
            int index = 1;
            for (String value : nilai) {
                ps.setString(index++, value);
            }
            for (String value : nilaiKunci) {
                ps.setString(index++, value);
            }
            ps.executeUpdate();
        }
    }

    public void hapus(String tabel, String[] kunci, String[] nilaiKunci) throws SQLException {
        String sql = "DELETE FROM " + quote(tabel) + " WHERE " + where(kunci);
        try (PreparedStatement ps = Koneksi.get().prepareStatement(sql)) {
            for (int i = 0; i < nilaiKunci.length; i++) {
                ps.setString(i + 1, nilaiKunci[i]);
            }
            ps.executeUpdate();
        }
    }

    public boolean ada(String tabel, String[] kunci, String[] nilaiKunci) throws SQLException {
        String sql = "SELECT 1 FROM " + quote(tabel)
                + " WHERE " + where(kunci) + " LIMIT 1";
        try (PreparedStatement ps = Koneksi.get().prepareStatement(sql)) {
            for (int i = 0; i < nilaiKunci.length; i++) {
                ps.setString(i + 1, nilaiKunci[i]);
            }
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    /**
     * Mengambil satu baris berdasarkan kunci. Hasil berisi pasangan
     * nama kolom -> nilai (String), atau null bila tidak ditemukan.
     */
    public Map<String, String> cariSatu(String tabel, String[] kolom,
            String[] kunci, String[] nilaiKunci) throws SQLException {
        StringBuilder pilih = new StringBuilder();
        for (int i = 0; i < kolom.length; i++) {
            if (i > 0) {
                pilih.append(", ");
            }
            pilih.append(quote(kolom[i]));
        }

        String sql = "SELECT " + pilih + " FROM " + quote(tabel)
                + " WHERE " + where(kunci) + " LIMIT 1";

        try (PreparedStatement ps = Koneksi.get().prepareStatement(sql)) {
            for (int i = 0; i < nilaiKunci.length; i++) {
                ps.setString(i + 1, nilaiKunci[i]);
            }
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                Map<String, String> hasil = new LinkedHashMap<>();
                for (String namaKolom : kolom) {
                    hasil.put(namaKolom, rs.getString(namaKolom));
                }
                return hasil;
            }
        }
    }

    private String where(String[] kunci) {
        StringBuilder where = new StringBuilder();
        for (int i = 0; i < kunci.length; i++) {
            if (i > 0) {
                where.append(" AND ");
            }
            where.append(quote(kunci[i])).append(" = ?");
        }
        return where.toString();
    }

    private String quote(String nama) {
        return "`" + nama.replace("`", "``") + "`";
    }
}
