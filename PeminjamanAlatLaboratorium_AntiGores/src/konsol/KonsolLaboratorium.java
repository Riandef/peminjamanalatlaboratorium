//package konsol;
//
//import dao.LaboratoriumDAO;
//import dao.impl.LaboratoriumDAOImpl;
//import model.Laboratorium;
//
//import java.sql.SQLException;
//import java.util.List;
//import java.util.Scanner;
//
//public class KonsolLaboratorium {
//    private final LaboratoriumDAO dao = new LaboratoriumDAOImpl();
//    private final Scanner input = new Scanner(System.in);
//
//    public static void main(String[] args) {
//        new KonsolLaboratorium().jalankan();
//    }
//
//    private void jalankan() {
//        boolean berjalan = true;
//        while (berjalan) {
//            System.out.println("\n=== MENU DATA LABORATORIUM ===");
//            System.out.println("1. Tampilkan semua");
//            System.out.println("2. Cari data");
//            System.out.println("3. Tambah data");
//            System.out.println("4. Ubah data");
//            System.out.println("5. Hapus data");
//            System.out.println("0. Keluar");
//            System.out.print("Pilih: ");
//            String pilihan = input.nextLine();
//            try {
//                switch (pilihan) {
//                    case "1": tampilkan(dao.ambilSemua()); break;
//                    case "2":
//                        System.out.print("Masukkan kata kunci: ");
//                        tampilkan(dao.cari(input.nextLine()));
//                        break;
//                    case "3": tambah(); break;
//                    case "4": ubah(); break;
//                    case "5": hapus(); break;
//                    case "0": berjalan = false; break;
//                    default: System.out.println("Pilihan tidak tersedia.");
//                }
//            } catch (Exception ex) {
//                System.out.println("Terjadi kesalahan: " + ex.getMessage());
//            }
//        }
//        System.out.println("Program selesai.");
//    }
//
//    private void tambah() throws SQLException {
//        Laboratorium lab = bacaForm(0);
//        System.out.println(dao.simpan(lab) ? "Data berhasil disimpan. ID: " + lab.getId() : "Data gagal disimpan.");
//    }
//
//    private void ubah() throws SQLException {
//        System.out.print("ID yang akan diubah: ");
//        int id = Integer.parseInt(input.nextLine());
//        Laboratorium lama = dao.cariId(id);
//        if (lama == null) {
//            System.out.println("Data tidak ditemukan.");
//            return;
//        }
//        Laboratorium baru = bacaForm(id);
//        System.out.println(dao.ubah(baru) ? "Data berhasil diubah." : "Data gagal diubah.");
//    }
//
//    private void hapus() throws SQLException {
//        System.out.print("ID yang akan dihapus: ");
//        int id = Integer.parseInt(input.nextLine());
//        System.out.println(dao.hapus(id) ? "Data berhasil dihapus." : "Data tidak ditemukan.");
//    }
//
//    private Laboratorium bacaForm(int id) {
//        System.out.print("Kode laboratorium: ");
//        String kode = input.nextLine();
//        System.out.print("Nama laboratorium: ");
//        String nama = input.nextLine();
//        System.out.print("Lokasi: ");
//        String lokasi = input.nextLine();
//        System.out.print("Kapasitas: ");
//        int kapasitas = Integer.parseInt(input.nextLine());
//        System.out.print("Fasilitas: ");
//        String fasilitas = input.nextLine();
//        return new Laboratorium(id, kode, nama, lokasi, kapasitas, fasilitas);
//    }
//
//    private void tampilkan(List<Laboratorium> daftar) {
//        if (daftar.isEmpty()) {
//            System.out.println("Belum ada data.");
//            return;
//        }
//        for (Laboratorium lab : daftar) {
//            System.out.println(lab.getId() + " | " + lab.getKodeLaboratorium() + " | " +
//                    lab.getNamaLaboratorium() + " | " + lab.getLokasi() + " | " +
//                    lab.getKapasitas() + " | " + lab.getFasilitas());
//        }
//    }
//}
