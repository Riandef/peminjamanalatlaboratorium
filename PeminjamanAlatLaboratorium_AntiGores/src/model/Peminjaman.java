package model;

import exception.ValidationException;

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

    public int getKode() {
        return kode;
    }

    public void setKode(int kode) {
        this.kode = kode;
    }

    public String getnim() {
        return nim;
    }

    public void setnim(String nim) {
        this.nim = nim;
    }

    public String getTanggalPinjam() {
        return tanggalPinjam;
    }

    public void setTanggalPinjam(String tanggalPinjam) {
        this.tanggalPinjam = tanggalPinjam;
    }

    public String getTanggalKembali() {
        return tanggalKembali;
    }

    public void setTanggalKembali(String tanggalKembali) {
        this.tanggalKembali = tanggalKembali;
    }

    @Override
    public void validasi() throws ValidationException {
    }

    @Override
    public String label() {
        return "Peminjaman #" + getId() + " (" + kode + " - " + nim + ")";
    }
}