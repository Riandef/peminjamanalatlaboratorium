
package uji;

import exception.ValidationException;
import model.Laboratorium;

public class UjiLaboratorium {

    public static void main(String[] args) {

        // Data valid
        coba("lengkap dan benar",
                new Laboratorium(
                        1, "LAB01",
                        "Laboratorium Komputer",
                        "Gedung A"
                ));

        // Kode laboratorium kosong
        coba("kode laboratorium kosong",
                new Laboratorium(
                        2, " ",
                        "Laboratorium Komputer",
                        "Gedung A"
                ));

        // Nama laboratorium kosong
        coba("nama laboratorium kosong",
                new Laboratorium(
                        3, "LAB02",
                        " ",
                        "Gedung B"
                ));

        // Lokasi kosong
        coba("lokasi kosong",
                new Laboratorium(
                        4, "LAB03",
                        "Laboratorium Listrik",
                        " "
                ));
    }

    // Menguji validasi data laboratorium
    private static void coba(
            String keterangan,
            Laboratorium lab) {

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
