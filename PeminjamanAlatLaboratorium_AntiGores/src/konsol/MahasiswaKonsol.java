package konsol;

import db.Koneksi;
import exception.DataAccessException;
import exception.ValidationException;
import model.Mahasiswa;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MahasiswaKonsol {

    public void simpan(Mahasiswa m) throws ValidationException, DataAccessException {
        m.validasi();
        String sql = "INSERT INTO mahasiswa (nim, nama, kelas) VALUES (?, ?, ?)";
        try (Connection c = Koneksi.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, m.getnim());
            ps.setString(2, m.getNama());
            ps.setString(3, m.getKelas());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("gagal menyimpan mahasiswa", e);
        }
    }

    public List<Mahasiswa> ambilSemua() throws DataAccessException {
        String sql = "SELECT nim, nama, kelas FROM mahasiswa ORDER BY nama";
        List<Mahasiswa> hasil = new ArrayList<>();
        try (Connection c = Koneksi.buka();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet r = ps.executeQuery()) {
            while (r.next()) {
                hasil.add(dariBaris(r));
            }
        } catch (SQLException e) {
            throw new DataAccessException("gagal membaca daftar mahasiswa", e);
        }
        return hasil;
    }

    public Mahasiswa carinim(String nim) throws DataAccessException {
        String sql = "SELECT nim, nama, kelas FROM mahasiswa WHERE nim = ?";
        try (Connection c = Koneksi.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, nim);
            try (ResultSet r = ps.executeQuery()) {
                return r.next() ? dariBaris(r) : null;
            }
        } catch (SQLException e) {
            throw new DataAccessException("gagal mencari mahasiswa", e);
        }
    }

    private Mahasiswa dariBaris(ResultSet r) throws SQLException {
        Mahasiswa m = new Mahasiswa();
        m.setnim(r.getString("nim"));
        m.setNama(r.getString("nama"));
        m.setKelas(r.getString("kelas"));
        return m;
    }

    public boolean ubah(Mahasiswa m) throws ValidationException, DataAccessException {
        m.validasi();
        String sql = "UPDATE mahasiswa SET nama = ?, kelas = ? WHERE nim = ?";
        try (Connection c = Koneksi.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, m.getNama());
            ps.setString(2, m.getKelas());
            ps.setString(3, m.getnim());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new DataAccessException("gagal mengubah mahasiswa", e);
        }
    }

    public boolean hapus(String nim) throws DataAccessException {
        String sql = "DELETE FROM mahasiswa WHERE nim = ?";
        try (Connection c = Koneksi.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, nim);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new DataAccessException("gagal menghapus mahasiswa", e);
        }
    }
}