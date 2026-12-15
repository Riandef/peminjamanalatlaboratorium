package db;
import exception.DataAccessException;
import exception.KoneksiGagalException;
import util.Catatan;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
/**
 * Satu-satunya tempat pengaturan basis data dibaca. Nilainya diambil dari
/**
 * Satu-satunya tempat alamat, nama pengguna, dan kata sandi basis data ditulis.
 * Pemilik: Koordinator Basis Data. Anggota lain memakai, tidak mengubah.

 * sitiket.properties di folder tempat aplikasi dijalankan; bila berkas itu
 * tidak ada, dipakai nilai bawaan XAMPP. Pemilik: Koordinator Basis Data.
 */
public final class Koneksi {

//    private static final String URL = "jdbc:mysql://localhost:3306/db_peminjaman_lab"
//            + "?useSSL=false&serverTimezone=Asia/Jakarta";
//    private static final String PENGGUNA = "root";
//    private static final String SANDI = "";
//
//    private Koneksi() {
//    }
//
//    /** Membuka satu koneksi baru. Pemanggil wajib menutupnya. */
//    public static Connection buka() throws DataAccessException {
//        try {
//            return DriverManager.getConnection(URL, PENGGUNA, SANDI);
//        } catch (SQLException e) {
//            throw new DataAccessException("koneksi ke basis data gagal dibuka", e);
//        }
//    }
//}
public static final String BERKAS = "db_peminjaman_lab.properties";
    private static final Properties ATUR = muatPengaturan();
    private Koneksi() {
    }
    private static Properties muatPengaturan() {
        Properties bawaan = new Properties();
        bawaan.setProperty("url", "jdbc:mysql://localhost:3306/db_peminjaman_lab"
                + "?useSSL=false&serverTimezone=Asia/Jakarta");
        bawaan.setProperty("pengguna", "root");
        bawaan.setProperty("sandi", "");
        Properties atur = new Properties(bawaan); // yang kosong memakai bawaan
        try (InputStream masuk = new FileInputStream(BERKAS)) {
            atur.load(masuk);
            Catatan.log().info("pengaturan dibaca dari " + BERKAS);
        } catch (FileNotFoundException e) {
            Catatan.log().info(BERKAS + " tidak ada; dipakai pengaturan bawaan");
        } catch (IOException e) {
            Catatan.log().warning(BERKAS + " tidak terbaca: " + e.getMessage());
        }
        return atur;
    }
    /** Membuka satu koneksi baru. Pemanggil wajib menutupnya. */
    public static Connection buka() throws DataAccessException {
        String url = ATUR.getProperty("url");
        try {
            return DriverManager.getConnection(url, ATUR.getProperty("pengguna"),
                    ATUR.getProperty("sandi"));
        } catch (SQLException e) {
            String alamat = url.split("\\?")[0]; // tanpa parameter tambahan
            throw new KoneksiGagalException(alamat, e);
        }
    }
}
