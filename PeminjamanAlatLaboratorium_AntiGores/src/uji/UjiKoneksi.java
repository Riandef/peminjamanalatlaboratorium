//package uji;
//
//import config.DatabaseConnection;
//import java.sql.Connection;
//
//public class UjiKoneksi {
//    public static void main(String[] args) {
//        try (Connection conn = DatabaseConnection.getConnection()) {
//            System.out.println("Koneksi database berhasil: " + conn.getCatalog());
//        } catch (Exception ex) {
//            System.err.println("Koneksi database gagal: " + ex.getMessage());
//            ex.printStackTrace();
//        }
//    }
//}
