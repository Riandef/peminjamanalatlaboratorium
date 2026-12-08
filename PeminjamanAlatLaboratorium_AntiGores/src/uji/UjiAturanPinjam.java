package uji;

import dao.AlatDao;
import dao.MahasiswaDao;
import dao.PeminjamanDao;
import exception.AppException;
import exception.BatasPinjamException;
import model.Alat;
import model.Mahasiswa;
import model.Peminjaman;
import model.StatusPeminjaman;

import java.util.List;

public class UjiAturanPinjam {
    private static final PeminjamanDao DAO = new PeminjamanDao();

    public static void main(String[] args) {
        try {
            List<Mahasiswa> semuaMhs = new MahasiswaDao().ambilSemua();
            List<Alat> semuaAlat = new AlatDao().ambilSemua();

            // Mengambil 1 mahasiswa dan 3 alat pertama yang ada di database
            Mahasiswa mhs = semuaMhs.get(0);
            Alat alat1 = semuaAlat.get(0);
            Alat alat2 = semuaAlat.get(1);
            Alat alat3 = semuaAlat.get(2);

            // Menghapus riwayat uji mahasiswa ini sebelumnya agar output selalu konsisten
            for (Peminjaman lama : DAO.carinim(mhs.getnim())) {
                DAO.hapus(lama.getId());
            }

            System.out.println("[awal   ] Mahasiswa: " + mhs.getNama() + " (" + mhs.getnim() + ")");

            // 1. Pinjam alat ke-1 dan ke-2 (Harus diterima)
            Peminjaman p1 = pinjam(alat1, mhs);
            Peminjaman p2 = pinjam(alat2, mhs);

            // 2. Pinjam alat ke-3 saat sudah memegang 2 alat (Harus ditolak BatasPinjamException)
            pinjam(alat3, mhs);

            // 3. Kembalikan alat ke-1 (Status berubah menjadi DIKEMBALIKAN)
            DAO.ubahStatus(p1, StatusPeminjaman.DIKEMBALIKAN);
            System.out.println("[kembali] " + alat1.getNama() + " dikembalikan | Pinjaman aktif: " + DAO.jumlahPinjamAktif(mhs.getnim()));

            // 4. Pinjam alat ke-3 lagi setelah kuota pinjam mahasiswa kosong 1 (Harus diterima)
            pinjam(alat3, mhs);

            System.out.println("[akhir  ] Total pinjaman aktif di tabel: " + DAO.jumlahPinjamAktif(mhs.getnim()));
        } catch (AppException e) {
            System.out.println("[error  ] " + e.pesanPengguna());
        }
    }

    private static Peminjaman pinjam(Alat a, Mahasiswa m) throws AppException {
        Peminjaman baru = new Peminjaman(a.getKode(), m.getnim(), "2026-12-08", "2026-12-10");
        try {
            DAO.simpan(baru);
            System.out.println("[pinjam ] " + a.getNama() + " tersimpan | Aktif: " + DAO.jumlahPinjamAktif(m.getnim()));
        } catch (BatasPinjamException e) {
            System.out.println("[ditolak] " + e.pesanPengguna());
        }
        return baru;
    }
}