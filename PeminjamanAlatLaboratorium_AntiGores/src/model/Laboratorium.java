
package model;

import exception.ValidationException;

public class Laboratorium extends BaseEntity {

    private String kodeLaboratorium;
    private String namaLaboratorium;
    private String lokasi;
    private int kapasitas;
    private String fasilitas;

    // Constructor kosong
    public Laboratorium() {
    }

    // Constructor tanpa ID
    public Laboratorium(String kodeLaboratorium,
                        String namaLaboratorium,
                        String lokasi,
                        int kapasitas,
                        String fasilitas) {

        this(0, kodeLaboratorium, namaLaboratorium,
                lokasi, kapasitas, fasilitas);
    }

    // Constructor dengan ID
    public Laboratorium(int id,
                        String kodeLaboratorium,
                        String namaLaboratorium,
                        String lokasi,
                        int kapasitas,
                        String fasilitas) {

        setId(id);
        this.kodeLaboratorium = kodeLaboratorium;
        this.namaLaboratorium = namaLaboratorium;
        this.lokasi = lokasi;
        this.kapasitas = kapasitas;
        this.fasilitas = fasilitas;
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

        if (kapasitas <= 0) {

            throw new ValidationException(
                    "Kapasitas",
                    "Kapasitas harus lebih dari 0."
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

    public int getKapasitas() {
        return kapasitas;
    }

    public void setKapasitas(int kapasitas) {
        this.kapasitas = kapasitas;
    }

    public String getFasilitas() {
        return fasilitas;
    }

    public void setFasilitas(String fasilitas) {
        this.fasilitas = fasilitas;
    }

    // toString
    @Override
    public String toString() {
        return label();
    }
}
