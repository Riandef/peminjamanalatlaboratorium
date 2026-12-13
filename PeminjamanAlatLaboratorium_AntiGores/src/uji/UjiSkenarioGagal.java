package uji;

import dao.AlatDao;
import dao.MahasiswaDao;
import dao.PeminjamanDao;
import exception.AppException;
import exception.BatasPinjamException;
import exception.DataAccessException;
import exception.KuotaHabisException;
import exception.PemesananGandaException;
import exception.StatusTidakSahException;
import exception.ValidationException;
import model.Alat;
import model.Mahasiswa;
import model.Peminjaman;
import model.StatusPeminjaman;
import util.Catatan;

import java.util.List;
import java.util.concurrent.CountDownLatch;

/** Seluruh skenario gagal modul peminjaman alat. Setiap kasus menyebut apa yang harus terjadi. */
public class UjiSkenarioGagal {
    private static final PeminjamanDao DAO = new PeminjamanDao();

    public static void main(String[] args) throws InterruptedException {
        Penguji uji = new Penguji();
        try {
            ujiIsian(uji);
            ujiAturan(uji);
            ujiPenolakanBasisData(uji);
            ujiBersamaan(uji);
        } catch (AppException e) {
            uji.periksa("Skenario berjalan sampai selesai", false,
                    e.pesanPengguna());
            Catatan.kesalahan(e);
        }

        uji.ringkasan();
    }

    /** Tanpa basis data: cukup entity dan enum. */
    private static void ujiIsian(Penguji uji) {
        // SESUAIKAN: sesuaikan parameter konstruktor Mahasiswa dan Alat jika berbeda di proyekmu
        uji.harusBerhasil("Mahasiswa yang isiannya sah", () ->
                new Mahasiswa("6304250066", "Fauzan Azima", "RPL 3C").validasi());
        uji.harusDitolak("NIM kosong", ValidationException.class, () ->
                new Mahasiswa("", "Fauzan Azima", "RPL 3C").validasi());
        uji.harusDitolak("Nama mahasiswa kosong", ValidationException.class, () ->
                new Mahasiswa("6304250066", "", "RPL 3C").validasi());
        uji.harusDitolak("Jumlah total alat nol", ValidationException.class, () ->
                new Alat(199, "penggaris", 0, 0).validasi());
        uji.harusDitolak("Jumlah tersedia melebihi jumlah total", ValidationException.class, () ->
                new Alat(199, "penggaris", 5, 6).validasi());
        uji.harusDitolak("Kode alat belum dipilih pada Peminjaman", ValidationException.class, () ->
                new Peminjaman(0, "6304250066", "2026-12-13", "2026-12-20").validasi());
        uji.harusDitolak("Status DIKEMBALIKAN kembali menjadi DIPINJAM",
                StatusTidakSahException.class, () -> {
                    Peminjaman p = new Peminjaman(103, "6304250066", "2026-12-13", "2026-12-20");
                    p.ubahStatus(StatusPeminjaman.DIKEMBALIKAN);
                    p.ubahStatus(StatusPeminjaman.DIPINJAM);
                });
    }

    /** Aturan bisnis pada alat 103 (pisau, jumlah_total 3). */
    private static void ujiAturan(Penguji uji) throws AppException {
        Alat pisau = alat(103);
        Mahasiswa fauzan = mahasiswa("6304250066");
        Mahasiswa defrian = mahasiswa("6304250012");
        Mahasiswa arbi = mahasiswa("6304250078");
        Mahasiswa zahra = mahasiswa("6304250045");
        kosongkanAlat(103);

        uji.harusBerhasil("Fauzan meminjam alat 103 (pisau)", () -> pinjam(103, fauzan.getnim()));
        uji.harusDitolak("Fauzan meminjam alat 103 lagi saat masih aktif",
                PemesananGandaException.class, () -> pinjam(103, fauzan.getnim()));
        uji.harusBerhasil("Defrian meminjam alat 103 (pisau)", () -> pinjam(103, defrian.getnim()));
        uji.harusBerhasil("Arbi meminjam alat 103 (pisau)", () -> pinjam(103, arbi.getnim()));
        uji.harusDitolak("Zahra meminjam alat 103 yang sudah penuh",
                KuotaHabisException.class, () -> pinjam(103, zahra.getnim()));

        int terpakai = DAO.alatTerpakai(103);
        int baris = DAO.cariAlat(103).size();
        uji.periksa("Penolakan tidak menambah baris", terpakai == 3 && baris == 3,
                "unit terpakai " + terpakai + ", baris peminjaman " + baris);

        // Uji aturan tema milikmu: maksimal 2 alat aktif per mahasiswa
        kosongkanAlat(100);
        kosongkanAlat(101);
        kosongkanAlat(102);
        uji.harusBerhasil("Fauzan pinjam alat ke-1 (100)", () -> pinjam(100, fauzan.getnim()));
        uji.harusBerhasil("Fauzan pinjam alat ke-2 (101)", () -> pinjam(101, fauzan.getnim()));
        uji.harusDitolak("Fauzan pinjam alat ke-3 (102) melebihi batas 2 aktif",
                BatasPinjamException.class, () -> pinjam(102, fauzan.getnim()));
        kosongkanAlat(100);
        kosongkanAlat(101);
    }

    // ---------- pembantu ----------
    /** Penolakan dari MySQL harus sampai sebagai exception aplikasi yang tepat. */
    private static void ujiPenolakanBasisData(Penguji uji) throws AppException {
        AlatDao alatDao = new AlatDao();
        MahasiswaDao mahasiswaDao = new MahasiswaDao();
        Alat pensil = alat(100);
        Mahasiswa fauzan = mahasiswa("6304250066");

        // Pastikan ada minimal 1 baris peminjaman untuk pensil & Fauzan agar terikat relasi/data
        if (DAO.cariAlat(100).isEmpty()) {
            pinjam(100, fauzan.getnim());
        }

        uji.harusDitolak("Hapus alat 100 (pensil) yang sudah dipakai di peminjaman",
                DataAccessException.class, () -> alatDao.hapus(pensil.getId()));
        uji.harusDitolak("Hapus mahasiswa Fauzan yang sudah meminjam",
                DataAccessException.class, () -> mahasiswaDao.hapus(fauzan.getId()));

        boolean masihAda = alatDao.cariId(pensil.getId()) != null;
        uji.periksa("Alat 100 masih ada sesudah ditolak", masihAda,
                masihAda ? "baris alat 100 ditemukan" : "baris alat 100 hilang");
    }

    private static Alat alat(int kode) throws AppException {
        Alat a = new AlatDao().cariKode(kode);
        if (a == null) {
            throw new ValidationException("alat", "kode " + kode + " tidak ditemukan");
        }
        return a;
    }

    private static Mahasiswa mahasiswa(String nim) throws AppException {
        Mahasiswa m = new MahasiswaDao().carinim(nim);
        if (m == null) {
            throw new ValidationException("mahasiswa", "NIM " + nim + " tidak ditemukan");
        }
        return m;
    }

    private static void pinjam(int kodeAlat, String nim) throws AppException {
        DAO.simpan(new Peminjaman(kodeAlat, nim, "2026-12-13", "2026-12-20"));
    }

    /** Sisa uji sebelumnya dihapus supaya hasilnya selalu sama. */
    private static void kosongkanAlat(int kodeAlat) throws AppException {
        for (Peminjaman lama : DAO.cariAlat(kodeAlat)) {
            DAO.hapus(lama.getId());
        }
    }

    /** Dua petugas menekan Pinjam untuk unit terakhir alat 103 bersamaan. */
    private static void ujiBersamaan(Penguji uji)
            throws AppException, InterruptedException {
        kosongkanAlat(103);
        pinjam(103, "6304250066");
        pinjam(103, "6304250012"); // tersisa 1 unit dari 3

        String[] hasil = pinjamBersamaan(103, "6304250078", "6304250045");
        int tersimpan = 0;
        for (String h : hasil) {
            if (h.equals("tersimpan")) {
                tersimpan++;
            }
        }
        int terpakai = DAO.alatTerpakai(103);
        uji.periksa("Dua petugas, satu unit terakhir",
                tersimpan == 1 && terpakai == 3,
                tersimpan + " tersimpan, " + (hasil.length - tersimpan)
                        + " ditolak, unit " + terpakai + " dari 3");
        kosongkanAlat(103);
    }

    /** Setiap mahasiswa diproses oleh satu thread; semuanya dilepas bersamaan. */
    private static String[] pinjamBersamaan(int kodeAlat, String... daftarNim)
            throws InterruptedException {
        CountDownLatch aba = new CountDownLatch(1);
        String[] hasil = new String[daftarNim.length];
        Thread[] petugas = new Thread[daftarNim.length];
        for (int i = 0; i < daftarNim.length; i++) {
            final int k = i;
            petugas[i] = new Thread(() -> {
                try {
                    aba.await();
                    pinjam(kodeAlat, daftarNim[k]);
                    hasil[k] = "tersimpan";
                } catch (Exception e) {
                    hasil[k] = e.getClass().getSimpleName();
                }
            });
            petugas[i].start();
        }
        aba.countDown();
        for (Thread t : petugas) {
            t.join();
        }
        return hasil;
    }
}