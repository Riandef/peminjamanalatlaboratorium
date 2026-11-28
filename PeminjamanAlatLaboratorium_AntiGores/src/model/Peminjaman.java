package model;

import exception.ValidationException;

/** MODUL TRANSAKSI. Entitas peminjaman alat laboratorium. */
public class Peminjaman extends BaseEntity {
    private String kode;
    private String nim;
    private String tanggalPinjam;
    private String tanggalKembali;

    public Peminjaman() {
    }

    public Peminjaman(String kode, String nim, String tanggalPinjam, String tanggalKembali) {
        this.kode = kode;
        this.nim = nim;
        this.tanggalPinjam = tanggalPinjam;
        this.tanggalKembali = tanggalKembali;
    }

    public String getKode() { return kode; }
    public void setKode(String kode) { this.kode = kode; }

    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }

    public String getTanggalPinjam() { return tanggalPinjam; }
    public void setTanggalPinjam(String tanggalPinjam) { this.tanggalPinjam = tanggalPinjam; }

    public String getTanggalKembali() { return tanggalKembali; }
    public void setTanggalKembali(String tanggalKembali) { this.tanggalKembali = tanggalKembali; }

    @Override
    public void validasi() throws ValidationException {
        if (kode == null || kode.trim().isEmpty()) {
            throw new ValidationException("Kode Alat", "tidak boleh kosong");
        }
        if (nim == null || nim.trim().isEmpty()) {
            throw new ValidationException("NIM", "tidak boleh kosong");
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