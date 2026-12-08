package dao;
import db.Koneksi;
import exception.DataAccessException;
import model.Mahasiswa;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.sql.SQLException;
import java.util.List;

public class MahasiswaDao extends BaseDao<Mahasiswa> {
    @Override
    protected String namaTabel() {
        return "mahasiswa";
    }
    @Override
    protected String[] kolomData() {
        return new String[]{"nim", "nama", "kelas"};
    }
    @Override
    protected void isiParameter(PreparedStatement ps, Mahasiswa m)
            throws SQLException {
        // Urutan di sini WAJIB sama dengan urutan di kolomData().
        ps.setString(1, m.getnim());
        ps.setString(2, m.getNama());
        ps.setString(3, m.getKelas());

    }
    @Override
    protected Mahasiswa dariBaris(ResultSet r) throws SQLException {
        Mahasiswa m = new Mahasiswa();
        m.setId(r.getInt("id"));
        m.setnim(r.getString("nim"));
        m.setNama(r.getString("nama"));
        m.setKelas(r.getString("kelas"));
        return m;
    }

    public Mahasiswa carinim(String nim) throws DataAccessException {
        String sql = "SELECT * FROM mahasiswa WHERE nim = ?";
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

    public List<Mahasiswa> cariNama(String nama) throws DataAccessException {
        return cariDengan("nama", nama);
    }

    public List<Mahasiswa> carikelas(String kelas) throws DataAccessException {
        return cariDengan("kelas", kelas);


    }

}
