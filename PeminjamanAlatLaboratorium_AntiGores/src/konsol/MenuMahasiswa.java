package konsol;

import exception.AppException;
import model.Mahasiswa;
import java.util.List;
import java.util.Scanner;

/** Menu konsol untuk menjalankan keempat operasi tabel penumpang. */
public class MenuMahasiswa {

    private static final Scanner MASUK = new Scanner(System.in);
    private static final MahasiswaKonsol DATA = new MahasiswaKonsol();

    public static void main(String[] args) {
        boolean jalan = true;
        while (jalan) {
            System.out.println();
            System.out.println("=== PEMINJAMAN ALAT LABORATORIUM - Data Mahasiswa ===");
            System.out.println("1. Tambah");
            System.out.println("2. Tampilkan semua");
            System.out.println("3. Cari berdasarkan NIM");
            System.out.println("4. Ubah");
            System.out.println("5. Hapus");
            System.out.println("0. Keluar");
            System.out.print("Pilihan: ");
            String pilihan = MASUK.nextLine().trim();

            try {
                if ("1".equals(pilihan)) {
                    tambah();
                } else if ("2".equals(pilihan)) {
                    tampilkanSemua();
                } else if ("3".equals(pilihan)) {
                    cari();
                } else if ("4".equals(pilihan)) {
                    ubah();
                } else if ("5".equals(pilihan)) {
                    hapus();
                } else if ("0".equals(pilihan)) {
                    jalan = false;
                } else {
                    System.out.println("Pilihan tidak dikenal.");
                }
            } catch (AppException e) {
                System.out.println(e.pesanPengguna());
            }
        }
        System.out.println("Selesai.");
    }

    private static void tambah() throws AppException {
        Mahasiswa m = new Mahasiswa();
        System.out.print("NIM      : ");
        m.setnim(MASUK.nextLine().trim());
        System.out.print("Nama     : ");
        m.setNama(MASUK.nextLine().trim());
        System.out.print("Kelas  : ");
        m.setKelas(MASUK.nextLine().trim());
        DATA.simpan(m);
        System.out.println("Tersimpan dengan nim " + m.getnim() + ".");
    }

    private static void tampilkanSemua() throws AppException {
        List<Mahasiswa> daftar = DATA.ambilSemua();
        System.out.println("Jumlah baris: " + daftar.size());
        for (Mahasiswa m : daftar) {
            System.out.println(  m.label() + " | " + m.getKelas());
        }
    }

    private static void cari() throws AppException {
        System.out.print("NIM yang dicari: ");
        Mahasiswa m = DATA.carinim(MASUK.nextLine().trim());
        if (m == null) {
            System.out.println("Tidak ada mahasiswa dengan NIM itu.");
        } else {
            System.out.println("Ditemukan: nim " + m.getnim() + ", " + m.label());
        }
    }

    private static void ubah() throws AppException {
        System.out.print("NIM yang diubah: ");
        Mahasiswa m = DATA.carinim(MASUK.nextLine().trim());
        if (m == null) {
            System.out.println("Tidak ada mahasiswa dengan NIM itu.");
            return;
        }
        System.out.print("Nama baru [" + m.getNama() + "]: ");
        String nama = MASUK.nextLine().trim();
        if (!nama.isEmpty()) {
            m.setNama(nama);
        }
        System.out.print("Kelas baru [" + m.getKelas() + "]: ");
        String kelas = MASUK.nextLine().trim();
        if (!kelas.isEmpty()) {
            m.setKelas(kelas);
        }
        System.out.println(DATA.ubah(m) ? "Satu baris diubah." : "Tidak ada baris yang berubah.");
    }

    private static void hapus() throws AppException {
        System.out.print("NIM yang dihapus: ");
        Mahasiswa m = DATA.carinim(MASUK.nextLine().trim());
        if (m == null) {
            System.out.println("Tidak ada Mahasiswa dengan NIM itu.");
            return;
        }
        System.out.print("Hapus " + m.label() + "? (y/t): ");
        if ("y".equalsIgnoreCase(MASUK.nextLine().trim())) {
            System.out.println(DATA.hapus(m.getnim()) ? "Satu baris dihapus." : "Gagal menghapus.");
        } else {
            System.out.println("Dibatalkan.");
        }
    }
}
