package uji;
import dao.MahasiswaDao;
import exception.AppException;
import model.Mahasiswa;
import java.util.List;
public class UjiMahasiswaDao {
    public static void main(String[] args) {
        MahasiswaDao dao = new MahasiswaDao();
        try {
            Mahasiswa baru = new Mahasiswa("6304250099", "Siti Aminah",
                    "RPL 5C ");
            dao.simpan(baru);
            System.out.println("[simpan ] id dari AUTO_INCREMENT = "
                    + baru.getId());

            Mahasiswa dibaca = dao.cariId(baru.getId());
            System.out.println("[cariId ] " + dibaca.label());

            Mahasiswa lewatnim= dao.carinim("6304250099");
            System.out.println("[cariNim ] " + lewatnim.label());

            dibaca.setKelas("RPL 5D ");
            System.out.println("[ubah ] berhasil? " + dao.ubah(dibaca));

            List<Mahasiswa> semua = dao.ambilSemua();
            System.out.println("[ambilSemua] jumlah baris = " + semua.size());
            for (Mahasiswa m : semua) {
                System.out.println(" " + m.getId() + ". " + m.label());
            }
            System.out.println("[hapus ] berhasil? "
                    + dao.hapus(baru.getId()));
            System.out.println("[hapus ] id tak ada, berhasil? "
                    + dao.hapus(999999));

        } catch (AppException e) {
            System.out.println(e.pesanPengguna());
        }


        // data yang ditolak sebelum menyentuh basis data
        try {
            dao.simpan(new Mahasiswa("123", "Nim pendek",
                    "RPL 5C"));
            System.out.println("[validasi ] TIDAK TERJADI - seharusnya ditolak");
        } catch (AppException e) {
            System.out.println("[validasi ] " + e.pesanPengguna());
        }
    }
}