//package uji;
//
//import exception.AppException;
//import konsol.PeminjamanKonsol;
//import model.Peminjaman;
//
//public class UjiSimpan {
//
//    public static void main(String[] args) {
//        PeminjamanKonsol data = new PeminjamanKonsol();
//
//
//        try {
//            data.simpan(new Peminjaman("", "220001", "2026-11-09", null));
//        } catch (AppException e) {
//            System.out.println(e.pesanPengguna());
//        }
//
//
//        try {
//            Peminjaman p = new Peminjaman("ALT-001", "220001", "2026-11-09", null);
//            data.simpan(p);
//            System.out.println("Tersimpan dengan id " + p.getId() + ".");
//        } catch (AppException e) {
//            System.out.println(e.pesanPengguna());
//        }
//    }
//}