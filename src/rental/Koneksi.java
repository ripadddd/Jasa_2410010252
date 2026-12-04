package rental;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Koneksi database untuk aplikasi Rental Mobil.
 *
 * Ubah URL/USER/PASSWORD di bawah ini bila konfigurasi MySQL berbeda.
 */
public final class Koneksi {

    public static final String URL =
            "jdbc:mysql://localhost:3306/rental_mobil"
            + "?useSSL=false"
            + "&characterEncoding=UTF-8"
            + "&serverTimezone=Asia/Jakarta";
    public static final String USER = "root";
    public static final String PASSWORD = "";

    private static Connection connection;

    private Koneksi() {
    }

    public static synchronized Connection get() throws SQLException {
        if (connection == null || connection.isClosed() || !connection.isValid(2)) {
            connection = bukaKoneksi();
        }
        return connection;
    }

    private static Connection bukaKoneksi() throws SQLException {
        // Dukung connector baru (8.x) maupun lama (5.1.x).
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            try {
                Class.forName("com.mysql.jdbc.Driver");
            } catch (ClassNotFoundException ignored) {
                // Biarkan DriverManager mencari driver lewat classpath.
            }
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
