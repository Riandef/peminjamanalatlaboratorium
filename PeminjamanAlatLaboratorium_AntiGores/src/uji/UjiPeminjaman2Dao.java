package uji;

import dao.AlatDao;
import dao.MahasiswaDao;
import dao.PeminjamanDao;
import exception.AppException;
import exception.ValidationException;
import model.Alat;
import model.Mahasiswa;
import model.Peminjaman;

import java.util.List;

public class UjiPeminjaman2Dao {
    public static void main(String[] args) throws AppException {
        PeminjamanDao dao = new PeminjamanDao();

        // Ambil 1 alat & 1 mahasiswa yang benar-benar ada di database
        Alat alat = new AlatDao().ambilSemua().get(0);
        Mahasiswa mhs = new MahasiswaDao().ambilSemua().get(0);

        // Bersihkan riwayat uji mahasiswa ini sebelumnya agar tidak kena aturan batas pinjam
        for (Peminjaman lama : dao.carinim(mhs.getnim())) {
            dao.hapus(lama.getId());
        }

        // 1. Simpan data peminjaman sah
        Peminjaman baru = new Peminjaman(alat.getKode(), mhs.getnim(), "2026-11-23", "2026-11-30");
        dao.simpan(baru);
        System.out.println("[simpan    ] id dari AUTO_INCREMENT = " + baru.getId());

        // 2. Cari berdasarkan ID dan Kode
        System.out.println("[cariId    ] " + dao.cariId(baru.getId()));
        System.out.println("[cariKode  ] " + dao.cariKode(alat.getKode()));

        // 3. Ubah tanggal kembali
        Peminjaman ubahan = new Peminjaman(
                baru.getId(),
                baru.getKode(),
                baru.getnim(),
                baru.getTanggalPinjam(),
                "2026-12-05",
                baru.getStatus()
        );
        System.out.println("[ubah      ] berhasil? " + dao.ubah(ubahan));

        // 4. Ambil semua data
        List<Peminjaman> daftar = dao.ambilSemua();
        System.out.println("[ambilSemua] jumlah baris = " + daftar.size());
        for (Peminjaman p : daftar) {
            System.out.println("  " + p.getId() + ". " + p);
        }

        // 5. Hapus data uji
        System.out.println("[hapus     ] berhasil? " + dao.hapus(baru.getId()));
        System.out.println("[hapus     ] id tak ada, berhasil? " + dao.hapus(999999));

        // 6. Uji validasi (Alat/NIM tidak ditemukan harus ditolak)
        try {
            dao.simpan(new Peminjaman(99999, "ABC", "2026-11-23", "2026-11-30"));
            System.out.println("[validasi  ] TIDAK TERJADI — seharusnya ditolak");
        } catch (ValidationException e) {
            System.out.println("[validasi  ] " + e.getMessage());
        }
    }
}