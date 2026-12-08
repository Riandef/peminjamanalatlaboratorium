package konsol;
import model.StatusPeminjaman;
import db.Koneksi;
import exception.DataAccessException;
import exception.ValidationException;
import model.Peminjaman;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PeminjamanKonsol {

    public void simpan(Peminjaman p) throws ValidationException, DataAccessException {
        p.validasi();
        String sql = "INSERT INTO peminjaman (Kode, NIM, tanggal_pinjam, tanggal_kembali) VALUES (?, ?, ?, ?)";
        try (Connection c = Koneksi.buka();
             PreparedStatement ps = c.prepareStatement(sql,
                     Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, p.getKode());
            ps.setString(2, p.getnim());
            ps.setString(3, p.getTanggalPinjam());
            ps.setString(4, p.getTanggalKembali());
            ps.executeUpdate();
            try (ResultSet kunci = ps.getGeneratedKeys()) {
                if (kunci.next()) {
                    p.setId(kunci.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new DataAccessException("gagal menyimpan peminjaman", e);
        }
    }

    public List<Peminjaman> ambilSemua() throws DataAccessException {
        String sql = "SELECT id, Kode, NIM, tanggal_pinjam, tanggal_kembali FROM peminjaman ORDER BY id";
        List<Peminjaman> hasil = new ArrayList<Peminjaman>();
        try (Connection c = Koneksi.buka();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet r = ps.executeQuery()) {
            while (r.next()) {
                hasil.add(dariBaris(r));
            }
        } catch (SQLException e) {
            throw new DataAccessException("gagal membaca daftar peminjaman", e);
        }
        return hasil;
    }

    public Peminjaman cariId(int id) throws DataAccessException {
        String sql = "SELECT id, Kode, NIM, tanggal_pinjam, tanggal_kembali FROM peminjaman WHERE id = ?";
        try (Connection c = Koneksi.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet r = ps.executeQuery()) {
                return r.next() ? dariBaris(r) : null;
            }
        } catch (SQLException e) {
            throw new DataAccessException("gagal mencari peminjaman", e);
        }
    }

    /** Satu baris ResultSet menjadi satu objek Peminjaman. */
    private Peminjaman dariBaris(ResultSet r) throws SQLException {
        return new Peminjaman(
                r.getInt("id"),
                r.getInt("kode"),
                r.getString("NIM"),
                r.getString("tanggal_pinjam"),
                r.getString("tanggal_kembali"),
                StatusPeminjaman.valueOf(r.getString("status"))
        );
    }

    public boolean ubah(Peminjaman p) throws ValidationException, DataAccessException {
        p.validasi();
        String sql = "UPDATE peminjaman SET Kode = ?, NIM = ?, tanggal_pinjam = ?, tanggal_kembali = ? WHERE id = ?";
        try (Connection c = Koneksi.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, p.getKode());
            ps.setString(2, p.getnim());
            ps.setString(3, p.getTanggalPinjam());
            ps.setString(4, p.getTanggalKembali());
            ps.setInt(5, p.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new DataAccessException("gagal mengubah peminjaman", e);
        }
    }

    public boolean hapus(int id) throws DataAccessException {
        String sql = "DELETE FROM peminjaman WHERE id = ?";
        try (Connection c = Koneksi.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new DataAccessException("gagal menghapus peminjaman", e);
        }
    }
}