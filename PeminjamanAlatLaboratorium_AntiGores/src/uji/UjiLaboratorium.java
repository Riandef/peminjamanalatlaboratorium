
package uji;

import exception.ValidationException;
import model.Laboratorium;

public class UjiLaboratorium {

    public static void main(String[] args) {

        // Data valid
        coba("lengkap dan benar",
                new Laboratorium(1, "LAB01",
                        "Laboratorium Komputer",
                        "Gedung A", 30, "Komputer, Proyektor"));

        // Kode laboratorium kosong
        coba("kode laboratorium kosong",
                new Laboratorium(2, " ",
                        "Laboratorium Komputer",
                        "Gedung A", 30, "Komputer"));

        // Nama laboratorium kosong
        coba("nama laboratorium kosong",
                new Laboratorium(3, "LAB02",
                        " ",
                        "Gedung B", 25, "Komputer"));

        // Lokasi kosong
        coba("lokasi kosong",
                new Laboratorium(4, "LAB03",
                        "Laboratorium Listrik",
                        " ", 20, "Panel listrik"));

        // Kapasitas negatif
        coba("kapasitas negatif",
                new Laboratorium(5, "LAB04",
                        "Laboratorium Elektronika",
                        "Gedung C", -5, "Multimeter"));

        // Kapasitas nol
        coba("kapasitas nol",
                new Laboratorium(6, "LAB05",
                        "Laboratorium Teknik",
                        "Gedung D", 0, "Peralatan teknik"));

        // Fasilitas kosong
        coba("fasilitas kosong",
                new Laboratorium(7, "LAB06",
                        "Laboratorium Mesin",
                        "Gedung E", 20, " "));
    }

    private static void coba(String keterangan, Laboratorium lab) {

        try {

            lab.validasi();

            System.out.println(
                    "DITERIMA : " + keterangan
                            + " -> " + lab.getNamaLaboratorium()
            );

        } catch (ValidationException e) {

            System.out.println(
                    "DITOLAK : " + keterangan
                            + " -> " + e.pesanPengguna()
            );
        }
    }
}

