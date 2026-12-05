package dao;

import exception.DataAccessException;
import model.Peminjaman;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class PeminjamanDao extends BaseDao<Peminjaman> {

    @Override
    protected String namaTabel() {
        return "peminjaman";
    }

    @Override
    protected String[] kolomData() {
        return new String[]{
                "kode",
                "nim",
                "tanggal_pinjam",
                "tanggal_kembali"
        };
    }

    @Override
    protected void isiParameter(PreparedStatement ps, Peminjaman p) throws SQLException {
        ps.setInt(1, p.getKode());
        ps.setString(2, p.getnim());
        ps.setString(3, p.getTanggalPinjam());
        ps.setString(4, p.getTanggalKembali());
    }

    @Override
    protected Peminjaman dariBaris(ResultSet r) throws SQLException {
        Peminjaman p = new Peminjaman();
        p.setId(r.getInt("id"));
        p.setKode(r.getInt("kode"));
        p.setNim(r.getString("nim"));
        p.setTanggalPinjam(r.getString("tanggal_pinjam"));
        p.setTanggalKembali(r.getString("tanggal_kembali"));
        return p;
    }

    /** Method pencarian khas modul Peminjaman. */
    public Peminjaman cariKode(int kode) throws DataAccessException {
        List<Peminjaman> hasil = cariDengan("kode", kode);
        return hasil.isEmpty() ? null : hasil.get(0);
    }

    public List<Peminjaman> carinim(String nim) throws DataAccessException {
        return cariDengan("nim", nim);
    }
}
