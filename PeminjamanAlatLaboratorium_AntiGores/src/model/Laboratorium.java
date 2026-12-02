package com.laboratorium.model;

public class Laboratorium {
    private String kode;
    private String nama;
    private String lokasi;

    public Laboratorium() {}

    public Laboratorium(String kode, String nama, String lokasi) {
        this.kode = kode;
        this.nama = nama;
        this.lokasi = lokasi;
    }

    public String getKode() { return kode; }
    public void setKode(String kode) { this.kode = kode; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getLokasi() { return lokasi; }
    public void setLokasi(String lokasi) { this.lokasi = lokasi; }

    @Override
    public String toString() {
        return kode + " - " + nama;
    }
}
