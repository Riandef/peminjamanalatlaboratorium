package uji;

import dao.Peminjaman2Dao;
import exception.DataAccessException;
import exception.ValidationException;
import model.Peminjaman2;

import java.util.List;

public class UjiPeminjaman2Dao {
    public static void main(String[] args) throws DataAccessException, ValidationException {
        Peminjaman2Dao dao = new Peminjaman2Dao();

        // 1. Simpan data peminjaman sah
        Peminjaman2 baru = new Peminjaman2("5423", "15235", "2026-11-23", "2026-11-30");
        dao.simpan(baru);
        System.out.println("[simpan    ] id dari AUTO_INCREMENT = " + baru.getId());

        // 2. Cari berdasarkan ID dan Kode
        System.out.println("[cariId    ] " + dao.cariId(baru.getId()));
        System.out.println("[cariKode  ] " + dao.cariKode("5423"));

        // 3. Ubah tanggal kembali
        baru.setTanggalKembali("2026-12-05");
        System.out.println("[ubah      ] berhasil? " + dao.ubah(baru));

        // 4. Ambil semua data
        List<Peminjaman2> daftar = dao.ambilSemua();
        System.out.println("[ambilSemua] jumlah baris = " + daftar.size());
        for (Peminjaman2 p : daftar) {
            System.out.println("  " + p.getId() + ". " + p);
        }

        // 5. Hapus data uji
        System.out.println("[hapus     ] berhasil? " + dao.hapus(baru.getId()));
        System.out.println("[hapus     ] id tak ada, berhasil? " + dao.hapus(999999));

        // 6. Uji validasi (NIM bukan angka harus ditolak)
        try {
            dao.simpan(new Peminjaman2("5499", "ABC", "2026-11-23", "2026-11-30"));
            System.out.println("[validasi  ] TIDAK TERJADI — seharusnya ditolak");
        } catch (ValidationException e) {
            System.out.println("[validasi  ] " + e.getMessage());
        }
    }
}
