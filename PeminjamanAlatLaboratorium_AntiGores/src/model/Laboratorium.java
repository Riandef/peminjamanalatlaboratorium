
package model;

import exception.ValidationException;

public class Laboratorium extends BaseEntity {

    private String kodeLaboratorium;
    private String namaLaboratorium;
    private String lokasi;

    // Constructor kosong
    public Laboratorium() {
    }

    // Constructor tanpa ID
    public Laboratorium(
            String kodeLaboratorium,
            String namaLaboratorium,
            String lokasi) {

        this(0, kodeLaboratorium, namaLaboratorium, lokasi);
    }

    // Constructor dengan ID
    public Laboratorium(
            int id,
            String kodeLaboratorium,
            String namaLaboratorium,
            String lokasi) {

        setId(id);
        this.kodeLaboratorium = kodeLaboratorium;
        this.namaLaboratorium = namaLaboratorium;
        this.lokasi = lokasi;
    }

    // Validasi data laboratorium
    @Override
    public void validasi() throws ValidationException {

        if (kodeLaboratorium == null
                || kodeLaboratorium.trim().isEmpty()) {

            throw new ValidationException(
                    "Kode Laboratorium",
                    "Kode laboratorium wajib diisi."
            );
        }

        if (namaLaboratorium == null
                || namaLaboratorium.trim().isEmpty()) {

            throw new ValidationException(
                    "Nama Laboratorium",
                    "Nama laboratorium wajib diisi."
            );
        }

        if (lokasi == null || lokasi.trim().isEmpty()) {

            throw new ValidationException(
                    "Lokasi",
                    "Lokasi wajib diisi."
            );
        }
    }

    // Label untuk tampilan
    @Override
    public String label() {
        return namaLaboratorium + " (" + kodeLaboratorium + ")";
    }

    // Getter dan Setter
    public String getKodeLaboratorium() {
        return kodeLaboratorium;
    }

    public void setKodeLaboratorium(String kodeLaboratorium) {
        this.kodeLaboratorium = kodeLaboratorium;
    }

    public String getNamaLaboratorium() {
        return namaLaboratorium;
    }

    public void setNamaLaboratorium(String namaLaboratorium) {
        this.namaLaboratorium = namaLaboratorium;
    }

    public String getLokasi() {
        return lokasi;
    }

    public void setLokasi(String lokasi) {
        this.lokasi = lokasi;
    }

    // toString
    @Override
    public String toString() {
        return label();
    }
}
