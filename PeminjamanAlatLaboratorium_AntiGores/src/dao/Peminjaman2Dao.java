package dao;

import db.Koneksi;
import exception.DataAccessException;
import model.Peminjaman2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Peminjaman2Dao extends BaseDao<Peminjaman2> {

    @Override
    protected String namaTabel() {
        return "peminjaman";
    }

    @Override
    protected String[] kolomData() {
        return new String[]{
                "Kode",
                "NIM",
                "tanggal_pinjam",
                "tanggal_kembali"
        };
    }

    @Override
    protected void isiParameter(PreparedStatement ps, Peminjaman2 p) throws SQLException {
        ps.setString(1, p.getKode());
        ps.setString(2, p.getNim());
        ps.setString(3, p.getTanggalPinjam());
        ps.setString(4, p.getTanggalKembali());
    }

    @Override
    protected Peminjaman2 dariBaris(ResultSet r) throws SQLException {
        Peminjaman2 p = new Peminjaman2();
        p.setId(r.getInt("id"));
        p.setKode(r.getString("Kode"));
        p.setNim(r.getString("NIM"));
        p.setTanggalPinjam(r.getString("tanggal_pinjam"));
        p.setTanggalKembali(r.getString("tanggal_kembali"));
        return p;
    }

    /** Method pencarian khas modul Peminjaman2 (pengganti cariNik). */
    public Peminjaman2 cariKode(String kode) throws DataAccessException {
        String sql = "SELECT * FROM peminjaman WHERE Kode = ?";
        try (Connection c = Koneksi.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, kode);
            try (ResultSet r = ps.executeQuery()) {
                return r.next() ? dariBaris(r) : null;
            }
        } catch (SQLException e) {
            throw new DataAccessException("gagal mencari kode peminjaman", e);
        }
    }
}