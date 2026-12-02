
package uji;

import exception.ValidationException;
import model.Alat;

public class UjiAlat {

    public static void main(String[] args) {

        // Data valid
        coba("lengkap dan benar",
                new Alat(100, "pensil", 10, 5));

        // Kode tidak valid
        coba("kode kosong",
                new Alat(0, "pensil", 10, 5));

        // Nama tidak valid
        coba("nama kosong",
                new Alat(101, " ", 10, 6));

        // Jumlah total tidak valid
        coba("jumlah total negatif",
                new Alat(102, "gelas_kaca", -5, 2));

        // Jumlah tersedia melebihi jumlah total
        coba("jumlah tersedia melebihi total",
                new Alat(103, "pisau", 3, 5));

        // Jumlah tersedia tidak valid
        coba("jumlah tersedia negatif",
                new Alat(104, "pena", 10, -1));
    }

    private static void coba(String keterangan, Alat a) {

        try {

            a.validasi();

            System.out.println(
                    "DITERIMA : " + keterangan
                            + " -> " + a.label()
            );

        } catch (ValidationException e) {

            System.out.println(
                    "DITOLAK : " + keterangan
                            + " -> " + e.pesanPengguna()
            );
        }
    }
}
