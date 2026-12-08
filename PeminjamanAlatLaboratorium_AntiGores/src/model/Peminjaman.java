package model;

import exception.StatusTidakSahException;
import exception.ValidationException;

public class Peminjaman extends BaseEntity {
    private final int kode;
    private final String nim;
    private final String tanggalPinjam;
    private final String tanggalKembali;
    private StatusPeminjaman status;

    /** Peminjaman baru: status otomatis dimulai dari DIPINJAM */
    public Peminjaman(int kode, String nim, String tanggalPinjam, String tanggalKembali) {
        this(0, kode, nim, tanggalPinjam, tanggalKembali, StatusPeminjaman.DIPINJAM);
    }

    /** Dipakai DAO saat membaca baris dari database */
    public Peminjaman(int id, int kode, String nim, String tanggalPinjam, String tanggalKembali, StatusPeminjaman status) {
        setId(id);
        this.kode = kode;
        this.nim = nim;
        this.tanggalPinjam = tanggalPinjam;
        this.tanggalKembali = tanggalKembali;
        this.status = status;
    }

    public int getKode() {
        return kode;
    }

    public String getnim() {
        return nim;
    }

    public String getTanggalPinjam() {
        return tanggalPinjam;
    }

    public String getTanggalKembali() {
        return tanggalKembali;
    }

    public StatusPeminjaman getStatus() {
        return status;
    }

    public void ubahStatus(StatusPeminjaman baru) throws StatusTidakSahException {
        if (baru == null || !status.bolehMenjadi(baru)) {
            throw new StatusTidakSahException(String.valueOf(status), String.valueOf(baru));
        }
        this.status = baru;
    }

    @Override
    public void validasi() throws ValidationException {
        if (kode <= 0) {
            throw new ValidationException("alat", "belum dipilih");
        }
        if (nim == null || nim.trim().isEmpty()) {
            throw new ValidationException("mahasiswa", "belum dipilih");
        }
        if (tanggalPinjam == null || tanggalPinjam.trim().isEmpty()) {
            throw new ValidationException("tanggal pinjam", "tidak boleh kosong");
        }
        if (status == null) {
            throw new ValidationException("status", "tidak boleh kosong");
        }
    }

    @Override
    public String label() {
        return "Peminjaman #" + getId() + " (" + kode + " - " + nim + " | " + status + ")";
    }
}