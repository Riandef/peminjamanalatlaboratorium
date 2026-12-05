package dao;

import db.Koneksi;
import exception.DataAccessException;
import exception.ValidationException;
import model.Alat;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AlatDao extends BaseDao<Alat> {

    @Override
    protected String namaTabel() {
        return "alat";
    }

    @Override
    protected String[] kolomData() {
        return new String[]{"kode", "nama", "jumlah_total", "jumlah_tersedia"};
    }

    @Override
    protected void isiParameter(PreparedStatement ps, Alat a) throws SQLException {
        // Urutan WAJIB sama dengan kolomData()
        ps.setInt(1, a.getKode());
        ps.setString(2, a.getNama());
        ps.setInt(3, a.getJumlahTotal());
        ps.setInt(4, a.getJumlahTersedia());
    }

    @Override
    protected Alat dariBaris(ResultSet r) throws SQLException {
        return new Alat(
                r.getInt("kode"),
                r.getString("nama"),
                r.getInt("jumlah_total"),
                r.getInt("jumlah_tersedia")
        );
    }

    @Override
    public List<Alat> ambilSemua() throws DataAccessException {
        String sql = "SELECT kode, nama, jumlah_total, jumlah_tersedia FROM alat ORDER BY nama";
        List<Alat> hasil = new ArrayList<>();
        try (Connection c = Koneksi.buka();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet r = ps.executeQuery()) {
            while (r.next()) {
                hasil.add(dariBaris(r));
            }
        } catch (SQLException e) {
            throw new DataAccessException("gagal membaca daftar alat", e);
        }
        return hasil;
    }

    @Override
    public boolean ubah(Alat a) throws ValidationException, DataAccessException {
        a.validasi();
        String sql = "UPDATE alat SET nama = ?, jumlah_total = ?, jumlah_tersedia = ? WHERE kode = ?";
        try (Connection c = Koneksi.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, a.getNama());
            ps.setInt(2, a.getJumlahTotal());
            ps.setInt(3, a.getJumlahTersedia());
            ps.setInt(4, a.getKode());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new DataAccessException("gagal mengubah alat", e);
        }
    }

    @Override
    public boolean hapus(int kode) throws DataAccessException {
        String sql = "DELETE FROM alat WHERE kode = ?";
        try (Connection c = Koneksi.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, kode);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new DataAccessException("gagal menghapus alat", e);
        }
    }

    public Alat cariKode(int kode) throws DataAccessException {
        String sql = "SELECT kode, nama, jumlah_total, jumlah_tersedia FROM alat WHERE kode = ?";
        try (Connection c = Koneksi.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, kode);
            try (ResultSet r = ps.executeQuery()) {
                return r.next() ? dariBaris(r) : null;
            }
        } catch (SQLException e) {
            throw new DataAccessException("gagal mencari alat", e);
        }
    }

    public List<Alat> cariNama(String kataKunci) throws DataAccessException {
        String sql = "SELECT kode, nama, jumlah_total, jumlah_tersedia FROM alat WHERE nama LIKE ? ORDER BY nama";
        List<Alat> hasil = new ArrayList<>();
        try (Connection c = Koneksi.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, "%" + kataKunci.trim() + "%");
            try (ResultSet r = ps.executeQuery()) {
                while (r.next()) {
                    hasil.add(dariBaris(r));
                }
            }
        } catch (SQLException e) {
            throw new DataAccessException("gagal mencari alat berdasarkan nama", e);
        }
        return hasil;
    }
}