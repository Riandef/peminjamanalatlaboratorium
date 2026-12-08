package konsol;

import exception.AppException;
import model.Peminjaman;

import java.util.List;
import java.util.Scanner;

/** Menu konsol untuk menjalankan keempat operasi tabel peminjaman. */
public class MenuPeminjaman {

    private static final Scanner MASUK = new Scanner(System.in);
    private static final PeminjamanKonsol DATA = new PeminjamanKonsol();

    public static void main(String[] args) {
        boolean jalan = true;
        while (jalan) {
            System.out.println();
            System.out.println("=== Peminjaman Alat Lab - Data Peminjaman ===");
            System.out.println("1. Tambah");
            System.out.println("2. Tampilkan semua");
            System.out.println("3. Cari berdasarkan ID");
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
                e.printStackTrace();
            }
        }
        System.out.println("Selesai.");
    }

    private static void tambah() throws AppException {
        System.out.print("Kode            : ");
        int kode;
        try {
            kode = Integer.parseInt(MASUK.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new exception.ValidationException("Kode", "harus berupa angka");
        }
        System.out.print("nim             : ");
        String nim = MASUK.nextLine().trim();
        System.out.print("Tanggal Pinjam  : ");
        String tanggalPinjam = MASUK.nextLine().trim();
        System.out.print("Tanggal Kembali : ");
        String tglKembali = MASUK.nextLine().trim();
        String tanggalKembali = tglKembali.isEmpty() ? null : tglKembali;

        Peminjaman p = new Peminjaman(kode, nim, tanggalPinjam, tanggalKembali);
        DATA.simpan(p);
        System.out.println("Tersimpan dengan id " + p.getId() + ".");
    }

    private static void tampilkanSemua() throws AppException {
        List<Peminjaman> daftar = DATA.ambilSemua();
        System.out.println("Jumlah baris: " + daftar.size());
        for (Peminjaman p : daftar) {
            System.out.println(p.getId() + " | " + p.label() + " | " + p.getTanggalPinjam() + " | " + p.getTanggalKembali());
        }
    }

    private static void cari() throws AppException {
        System.out.print("ID yang dicari: ");
        Peminjaman p = DATA.cariId(Integer.parseInt(MASUK.nextLine().trim()));
        if (p == null) {
            System.out.println("Tidak ada peminjaman dengan ID itu.");
        } else {
            System.out.println("Ditemukan: id " + p.getId() + ", " + p.label());
        }
    }

    private static void ubah() throws AppException {
        System.out.print("ID yang diubah: ");
        Peminjaman p = DATA.cariId(Integer.parseInt(MASUK.nextLine().trim()));
        if (p == null) {
            System.out.println("Tidak ada peminjaman dengan ID itu.");
            return;
        }
        System.out.print("Tanggal Pinjam baru [" + p.getTanggalPinjam() + "]: ");
        String inputPinjam = MASUK.nextLine().trim();
        String tanggalPinjam = inputPinjam.isEmpty() ? p.getTanggalPinjam() : inputPinjam;

        System.out.print("Tanggal Kembali baru [" + p.getTanggalKembali() + "]: ");
        String inputKembali = MASUK.nextLine().trim();
        String tanggalKembali = inputKembali.isEmpty() ? p.getTanggalKembali() : inputKembali;

        Peminjaman ubahan = new Peminjaman(
                p.getId(),
                p.getKode(),
                p.getnim(),
                tanggalPinjam,
                tanggalKembali,
                p.getStatus()
        );
        System.out.println(DATA.ubah(ubahan) ? "Satu baris diubah." : "Tidak ada baris yang berubah.");
    }

    private static void hapus() throws AppException {
        System.out.print("ID yang dihapus: ");
        Peminjaman p = DATA.cariId(Integer.parseInt(MASUK.nextLine().trim()));
        if (p == null) {
            System.out.println("Tidak ada peminjaman dengan ID itu.");
            return;
        }
        System.out.print("Hapus " + p.label() + "? (y/t): ");
        if ("y".equalsIgnoreCase(MASUK.nextLine().trim())) {
            System.out.println(DATA.hapus(p.getId()) ? "Satu baris dihapus." : "Gagal menghapus.");
        } else {
            System.out.println("Dibatalkan.");
        }
    }
}