package dao;

import exception.AppException;
import exception.BatasPinjamException;
import exception.DataAccessException;
import exception.KuotaHabisException;
import exception.PemesananGandaException;
import exception.ValidationException;
import model.Alat;
import model.Mahasiswa;
import model.Peminjaman;
import model.StatusPeminjaman;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class PeminjamanDao extends BaseDao<Peminjaman> {

    private final AlatDao alatDao = new AlatDao();
    private final MahasiswaDao mahasiswaDao = new MahasiswaDao();

    @Override
    protected String namaTabel() {
        return "peminjaman";
    }

    @Override
    protected String[] kolomData() {
        return new String[]{
                "kode",
                "nim",
                "tanggal_pinjam",
                "tanggal_kembali",
                "status"
        };
    }

    @Override
    protected void isiParameter(PreparedStatement ps, Peminjaman p) throws SQLException {
        ps.setInt(1, p.getKode());
        ps.setString(2, p.getnim());
        ps.setString(3, p.getTanggalPinjam());
        ps.setString(4, p.getTanggalKembali());
        ps.setString(5, p.getStatus().name());
    }

    @Override
    protected Peminjaman dariBaris(ResultSet r) throws SQLException {
        return new Peminjaman(
                r.getInt("id"),
                r.getInt("kode"),
                r.getString("nim"),
                r.getString("tanggal_pinjam"),
                r.getString("tanggal_kembali"),
                statusDari(r.getString("status"))
        );
    }

    private StatusPeminjaman statusDari(String teks) throws SQLException {
        try {
            return StatusPeminjaman.valueOf(teks);
        } catch (IllegalArgumentException e) {
            throw new SQLException("status '" + teks + "' tidak dikenal", e);
        }
    }

    public List<Peminjaman> cariAlat(int kode) throws DataAccessException {
        return cariDengan("kode", kode);
    }
    public Peminjaman cariKode(int kode) throws DataAccessException {
        List<Peminjaman> hasil = cariDengan("kode", kode);
        return hasil.isEmpty() ? null : hasil.get(0);
    }

    public List<Peminjaman> carinim(String nim) throws DataAccessException {
        return cariDengan("nim", nim);
    }

    /** Menghitung jumlah unit alat yang sedang dipinjam aktif */
    public int alatTerpakai(int kodeAlat) throws DataAccessException {
        int jumlah = 0;
        for (Peminjaman p : cariAlat(kodeAlat)) {
            if (p.getStatus().aktif()) {
                jumlah++;
            }
        }
        return jumlah;
    }

    /** Menghitung jumlah total alat aktif yang sedang dipinjam oleh 1 mahasiswa */
    public int jumlahPinjamAktif(String nim) throws DataAccessException {
        int jumlah = 0;
        for (Peminjaman p : carinim(nim)) {
            if (p.getStatus().aktif()) {
                jumlah++;
            }
        }
        return jumlah;
    }

    @Override
    public void simpan(Peminjaman p) throws AppException {
        p.validasi();

        // Pastikan alat & mahasiswa ada di tabel master (pakai cariKode milik AlatDao)
        Alat alat = alatDao.cariKode(p.getKode());
        if (alat == null) {
            throw new ValidationException("alat", "tidak ditemukan");
        }

        List<Mahasiswa> daftarMhs = mahasiswaDao.cariDengan("nim", p.getnim());
        if (daftarMhs.isEmpty()) {
            throw new ValidationException("mahasiswa", "tidak ditemukan");
        }
        Mahasiswa mhs = daftarMhs.get(0);

        // Aturan 1 (dari dosen): Mahasiswa tidak boleh meminjam alat yang sama jika masih aktif
        for (Peminjaman lain : carinim(p.getnim())) {
            if (lain.getKode() == p.getKode() && lain.getStatus().aktif()) {
                throw new PemesananGandaException(mhs.getNama(), String.valueOf(alat.getKode()));
            }
        }

        // Aturan 2 (dari dosen): Unit alat yang dipinjam tidak boleh melebihi jumlah total
        if (alatTerpakai(alat.getKode()) >= alat.getJumlahTotal()) {
            throw new KuotaHabisException(String.valueOf(alat.getKode()), alat.getJumlahTotal());
        }

        // Aturan 3 (ATURAN TEMA MILIK SAYA): 1 mahasiswa maksimal meminjam 2 alat aktif sekaligus
        int batasMaksimal = 2;
        if (jumlahPinjamAktif(mhs.getnim()) >= batasMaksimal) {
            throw new BatasPinjamException(mhs.getNama(), batasMaksimal);
        }

        super.simpan(p);
    }
    public void ubahStatus(Peminjaman dariLayar, StatusPeminjaman baru) throws AppException {
        Peminjaman terkini = cariId(dariLayar.getId());
        if (terkini == null) {
            throw new ValidationException("peminjaman", "tidak ditemukan");
        }
        terkini.ubahStatus(baru);
        ubah(terkini);
    }
}