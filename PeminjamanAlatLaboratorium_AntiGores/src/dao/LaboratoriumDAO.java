
package dao;

import db.Koneksi;
import exception.DataAccessException;
import exception.ValidationException;
import model.Laboratorium;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LaboratoriumDAO extends BaseDao<Laboratorium> {

    @Override
    protected String namaTabel() {
        return "laboratorium";
    }

    @Override
    protected String[] kolomData() {
        return new String[]{
                "kode_laboratorium",
                "nama_laboratorium",
                "lokasi",
                "kapasitas",
                "fasilitas"
        };
    }

    @Override
    protected void isiParameter(
            PreparedStatement ps,
            Laboratorium lab
    ) throws SQLException {

        ps.setString(1, lab.getKodeLaboratorium());
        ps.setString(2, lab.getNamaLaboratorium());
        ps.setString(3, lab.getLokasi());
        ps.setInt(4, lab.getKapasitas());
        ps.setString(5, lab.getFasilitas());
    }

    @Override
    protected Laboratorium dariBaris(ResultSet r)
            throws SQLException {

        return new Laboratorium(
                r.getInt("id"),
                r.getString("kode_laboratorium"),
                r.getString("nama_laboratorium"),
                r.getString("lokasi"),
                r.getInt("kapasitas"),
                r.getString("fasilitas")
        );
    }

    // Menampilkan seluruh data laboratorium
    @Override
    public List<Laboratorium> ambilSemua()
            throws DataAccessException {

        String sql = "SELECT id, kode_laboratorium, "
                + "nama_laboratorium, lokasi, kapasitas, fasilitas "
                + "FROM laboratorium "
                + "ORDER BY nama_laboratorium";

        List<Laboratorium> hasil = new ArrayList<>();

        try (Connection c = Koneksi.buka();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet r = ps.executeQuery()) {

            while (r.next()) {
                hasil.add(dariBaris(r));
            }

        } catch (SQLException e) {
            throw new DataAccessException(
                    "Gagal mengambil data laboratorium", e
            );
        }

        return hasil;
    }

    // Mengubah data laboratorium
    @Override
    public boolean ubah(Laboratorium lab)
            throws ValidationException, DataAccessException {

        lab.validasi();

        String sql = "UPDATE laboratorium SET "
                + "kode_laboratorium = ?, "
                + "nama_laboratorium = ?, "
                + "lokasi = ?, "
                + "kapasitas = ?, "
                + "fasilitas = ? "
                + "WHERE id = ?";

        try (Connection c = Koneksi.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {

            isiParameter(ps, lab);
            ps.setInt(6, lab.getId());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            throw new DataAccessException(
                    "Gagal mengubah data laboratorium", e
            );
        }
    }

    // Menghapus data laboratorium
    @Override
    public boolean hapus(int id)
            throws DataAccessException {

        String sql = "DELETE FROM laboratorium WHERE id = ?";

        try (Connection c = Koneksi.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            throw new DataAccessException(
                    "Gagal menghapus data laboratorium", e
            );
        }
    }

    // Mencari laboratorium berdasarkan ID
    @Override
    public Laboratorium cariId(int id)
            throws DataAccessException {

        String sql = "SELECT id, kode_laboratorium, "
                + "nama_laboratorium, lokasi, kapasitas, fasilitas "
                + "FROM laboratorium WHERE id = ?";

        try (Connection c = Koneksi.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet r = ps.executeQuery()) {
                if (r.next()) {
                    return dariBaris(r);
                }
            }

        } catch (SQLException e) {
            throw new DataAccessException(
                    "Gagal mencari data laboratorium", e
            );
        }

        return null;
    }

    // Mencari berdasarkan kode, nama, atau lokasi
    public List<Laboratorium> cari(String kataKunci)
            throws DataAccessException {

        String sql = "SELECT id, kode_laboratorium, "
                + "nama_laboratorium, lokasi, kapasitas, fasilitas "
                + "FROM laboratorium "
                + "WHERE kode_laboratorium LIKE ? "
                + "OR nama_laboratorium LIKE ? "
                + "OR lokasi LIKE ? "
                + "ORDER BY nama_laboratorium";

        List<Laboratorium> hasil = new ArrayList<>();
        String keyword = "%" + kataKunci.trim() + "%";

        try (Connection c = Koneksi.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, keyword);
            ps.setString(2, keyword);
            ps.setString(3, keyword);

            try (ResultSet r = ps.executeQuery()) {
                while (r.next()) {
                    hasil.add(dariBaris(r));
                }
            }

        } catch (SQLException e) {
            throw new DataAccessException(
                    "Gagal mencari data laboratorium", e
            );
        }

        return hasil;
    }
}
