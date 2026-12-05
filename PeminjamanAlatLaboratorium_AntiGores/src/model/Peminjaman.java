package model;

import exception.ValidationException;

/** MODUL TRANSAKSI. Entitas peminjaman alat laboratorium. */
public class Peminjaman extends BaseEntity {
    private int kode;
    private String nim;
    private String tanggalPinjam;
    private String tanggalKembali;

    public Peminjaman() {
    }

    public Peminjaman(int kode, String nim, String tanggalPinjam, String tanggalKembali) {
        this.kode = kode;
        this.nim = nim;
        this.tanggalPinjam = tanggalPinjam;
        this.tanggalKembali = tanggalKembali;
    }

    public int getKode() { return kode; }
    public void setKode(int kode) { this.kode = kode; }

    public String getnim() { return nim; }
    public void setnim(String nim) { this.nim = nim; }

    public String getTanggalPinjam() { return tanggalPinjam; }
    public void setTanggalPinjam(String tanggalPinjam) { this.tanggalPinjam = tanggalPinjam; }

    public String getTanggalKembali() { return tanggalKembali; }
    public void setTanggalKembali(String tanggalKembali) { this.tanggalKembali = tanggalKembali; }

    @Override
    public void validasi() throws ValidationException {
        if (kode <= 0) {
            throw new ValidationException("Kode", "harus lebih besar dari 0");
        }
        if (nim == null || nim.trim().isEmpty()) {
            throw new ValidationException("nim", "tidak boleh kosong");
        }
        if (tanggalPinjam == null || tanggalPinjam.trim().isEmpty()) {
            throw new ValidationException("Tanggal Pinjam", "tidak boleh kosong");
        }
        if (!tanggalPinjam.matches("\\d{4}-\\d{2}-\\d{2}")) {
            throw new ValidationException("Tanggal Pinjam", "harus berformat YYYY-MM-DD");
        }
        if (tanggalKembali != null && !tanggalKembali.trim().isEmpty()) {
            if (!tanggalKembali.matches("\\d{4}-\\d{2}-\\d{2}")) {
                throw new ValidationException("Tanggal Kembali", "harus berformat YYYY-MM-DD");
            }
            if (tanggalKembali.trim().compareTo(tanggalPinjam) < 0) {
                throw new ValidationException("Tanggal Kembali", "tidak boleh mendahului tanggal pinjam");
            }
        }
    }

    @Override
    public String label() {
        return "Peminjaman " + kode + " oleh " + nim;
    }
}