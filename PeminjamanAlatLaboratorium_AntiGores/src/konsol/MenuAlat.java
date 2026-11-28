package konsol;

import exception.AppException;
import model.Alat;

import java.util.List;
import java.util.Scanner;

public class MenuAlat {

    private static final Scanner MASUK = new Scanner(System.in);
    private static final AlatKonsol DATA = new AlatKonsol();

    public static void main(String[] args) {
        boolean jalan = true;
        while (jalan) {
            System.out.println();
            System.out.println("=== SiTiket - Data Alat ===");
            System.out.println("1. Tambah");
            System.out.println("2. Tampilkan semua");
            System.out.println("3. Cari berdasarkan Kode");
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
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka.");
            }
        }
        System.out.println("Selesai.");
    }

    private static void tambah() throws AppException {
        System.out.print("Kode           : ");
        int kode = Integer.parseInt(MASUK.nextLine().trim());
        System.out.print("Nama           : ");
        String nama = MASUK.nextLine().trim();
        System.out.print("Jumlah Total   : ");
        int jumlahTotal = Integer.parseInt(MASUK.nextLine().trim());
        System.out.print("Jumlah Tersedia: ");
        int jumlahTersedia = Integer.parseInt(MASUK.nextLine().trim());

        Alat a = new Alat(kode, nama, jumlahTotal, jumlahTersedia);
        DATA.simpan(a);
        System.out.println("Tersimpan dengan Kode: " + a.getKode() + ".");
    }

    private static void tampilkanSemua() throws AppException {
        List<Alat> daftar = DATA.ambilSemua();
        System.out.println("Jumlah baris: " + daftar.size());
        for (Alat a : daftar) {
            System.out.println(a.getKode() + " | " + a.label() + " | Total: " + a.getJumlahTotal() + " | Tersedia: " + a.getJumlahTersedia());
        }
    }

    private static void cari() throws AppException {
        System.out.print("Kode yang dicari: ");
        int kode = Integer.parseInt(MASUK.nextLine().trim());
        Alat a = DATA.cariKode(kode);
        if (a == null) {
            System.out.println("Tidak ada alat dengan kode itu.");
        } else {
            System.out.println("Ditemukan: " + a.label() + ", Total: " + a.getJumlahTotal() + ", Tersedia: " + a.getJumlahTersedia());
        }
    }

    private static void ubah() throws AppException {
        System.out.print("Kode alat yang diubah: ");
        int kode = Integer.parseInt(MASUK.nextLine().trim());
        Alat a = DATA.cariKode(kode);
        if (a == null) {
            System.out.println("Tidak ada alat dengan kode itu.");
            return;
        }

        System.out.print("Nama baru [" + a.getNama() + "]: ");
        String nama = MASUK.nextLine().trim();
        if (!nama.isEmpty()) {
            a.setNama(nama);
        }

        System.out.print("Jumlah Total baru [" + a.getJumlahTotal() + "]: ");
        String totalStr = MASUK.nextLine().trim();
        if (!totalStr.isEmpty()) {
            a.setJumlahTotal(Integer.parseInt(totalStr));
        }

        System.out.print("Jumlah Tersedia baru [" + a.getJumlahTersedia() + "]: ");
        String tersediaStr = MASUK.nextLine().trim();
        if (!tersediaStr.isEmpty()) {
            a.setJumlahTersedia(Integer.parseInt(tersediaStr));
        }

        System.out.println(DATA.ubah(a) ? "Satu baris diubah." : "Tidak ada baris yang berubah.");
    }

    private static void hapus() throws AppException {
        System.out.print("Kode alat yang dihapus: ");
        int kode = Integer.parseInt(MASUK.nextLine().trim());
        Alat a = DATA.cariKode(kode);
        if (a == null) {
            System.out.println("Tidak ada alat dengan kode itu.");
            return;
        }
        System.out.print("Hapus alat " + a.label() + "? (y/t): ");
        if ("y".equalsIgnoreCase(MASUK.nextLine().trim())) {
            System.out.println(DATA.hapus(a.getKode()) ? "Satu baris dihapus." : "Gagal menghapus.");
        } else {
            System.out.println("Dibatalkan.");
        }
    }
}