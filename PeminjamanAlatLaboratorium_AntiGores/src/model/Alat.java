package model;

import exception.ValidationException;

// Pemilik: MODUL MASTER 1
public class Alat extends BaseEntity implements Identifiable {

    private int kode;
    private String nama;
    private int jumlahTotal;
    private int jumlahTersedia;

    public Alat(int kode, String nama, int jumlahTotal, int jumlahTersedia) {
        this.kode = kode;
        this.nama = nama;
        this.jumlahTotal = jumlahTotal;
        this.jumlahTersedia = jumlahTersedia;
    }

    public int getKode() {
        return kode;
    }

    public void setKode(int kode) {
        this.kode = kode;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getJumlahTotal() {
        return jumlahTotal;
    }

    public void setJumlahTotal(int jumlahTotal) {
        this.jumlahTotal = jumlahTotal;
    }

    public int getJumlahTersedia() {
        return jumlahTersedia;
    }

    public void setJumlahTersedia(int jumlahTersedia) {
        this.jumlahTersedia = jumlahTersedia;
    }

    @Override
    public void validasi() throws ValidationException {
        if (kode <= 0) {
            throw new ValidationException("Kode", "harus lebih dari 0");
        }
        if (nama == null || nama.trim().isEmpty()) {
            throw new ValidationException("Nama", "tidak boleh kosong");
        }
        if (jumlahTotal < 0) {
            throw new ValidationException("Jumlah Total", "tidak boleh negatif");
        }
        if (jumlahTersedia < 0) {
            throw new ValidationException("Jumlah Tersedia", "tidak boleh negatif");
        }
        if (jumlahTersedia > jumlahTotal) {
            throw new ValidationException("Jumlah Tersedia", "tidak boleh melebihi jumlah total");
        }
    }

    @Override
    public String label() {
        return nama + " (" + kode + ")";
    }
}