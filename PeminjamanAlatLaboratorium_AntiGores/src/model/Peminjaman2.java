package model;

import exception.ValidationException;

public class Peminjaman2 extends BaseEntity {
    private String kode;
    private String nim;
    private String tanggalPinjam;
    private String tanggalKembali;

    public Peminjaman2() {
    }

    public Peminjaman2(String kode, String nim, String tanggalPinjam, String tanggalKembali) {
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
            throw new ValidationException("Kode", "tidak boleh kosong");
        }
        if (nim == null || !nim.matches("\\d{4,15}")) {
            throw new ValidationException("NIM", "harus berupa 4-15 angka");
        }
        if (tanggalPinjam == null || !tanggalPinjam.matches("\\d{4}-\\d{2}-\\d{2}")) {
            throw new ValidationException("Tanggal Pinjam", "harus berformat YYYY-MM-DD");
        }
        if (tanggalKembali == null || !tanggalKembali.matches("\\d{4}-\\d{2}-\\d{2}")) {
            throw new ValidationException("Tanggal Kembali", "harus berformat YYYY-MM-DD");
        }
    }

    @Override
    public String label() {
        return kode + " - NIM " + nim + " (" + tanggalPinjam + " s/d " + tanggalKembali + ")";
    }
}