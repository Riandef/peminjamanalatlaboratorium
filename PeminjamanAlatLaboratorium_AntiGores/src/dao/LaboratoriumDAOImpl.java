//package dao.impl;
//
//import config.DatabaseConnection;
//import dao.LaboratoriumDAO;
//import model.Laboratorium;
//
//import java.sql.*;
//import java.util.ArrayList;
//import java.util.List;
//
//public class LaboratoriumDAOImpl implements LaboratoriumDAO {
//
//    private static final String KOLOM =
//            "kode_laboratorium, nama_laboratorium, lokasi, kapasitas, fasilitas";
//
//    @Override
//    public boolean simpan(Laboratorium lab) throws SQLException {
//        lab.validasi();
//        String sql = "INSERT INTO laboratorium (" + KOLOM + ") VALUES (?, ?, ?, ?, ?)";
//        try (Connection conn = DatabaseConnection.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
//            isiParameter(ps, lab);
//            int affected = ps.executeUpdate();
//            if (affected == 1) {
//                try (ResultSet keys = ps.getGeneratedKeys()) {
//                    if (keys.next()) lab.setId(keys.getInt(1));
//                }
//                return true;
//            }
//            return false;
//        }
//    }
//
//    @Override
//    public boolean ubah(Laboratorium lab) throws SQLException {
//        lab.validasi();
//        String sql = "UPDATE laboratorium SET kode_laboratorium=?, nama_laboratorium=?, " +
//                "lokasi=?, kapasitas=?, fasilitas=? WHERE id=?";
//        try (Connection conn = DatabaseConnection.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//            isiParameter(ps, lab);
//            ps.setInt(6, lab.getId());
//            return ps.executeUpdate() == 1;
//        }
//    }
//
//    @Override
//    public boolean hapus(int id) throws SQLException {
//        String sql = "DELETE FROM laboratorium WHERE id=?";
//        try (Connection conn = DatabaseConnection.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//            ps.setInt(1, id);
//            return ps.executeUpdate() == 1;
//        }
//    }
//
//    @Override
//    public Laboratorium cariId(int id) throws SQLException {
//        String sql = "SELECT * FROM laboratorium WHERE id=?";
//        try (Connection conn = DatabaseConnection.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//            ps.setInt(1, id);
//            try (ResultSet rs = ps.executeQuery()) {
//                return rs.next() ? dariBaris(rs) : null;
//            }
//        }
//    }
//
//    @Override
//    public List<Laboratorium> ambilSemua() throws SQLException {
//        String sql = "SELECT * FROM laboratorium ORDER BY id DESC";
//        List<Laboratorium> hasil = new ArrayList<Laboratorium>();
//        try (Connection conn = DatabaseConnection.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql);
//             ResultSet rs = ps.executeQuery()) {
//            while (rs.next()) hasil.add(dariBaris(rs));
//        }
//        return hasil;
//    }
//
//    @Override
//    public List<Laboratorium> cari(String kataKunci) throws SQLException {
//        String sql = "SELECT * FROM laboratorium WHERE kode_laboratorium LIKE ? " +
//                "OR nama_laboratorium LIKE ? OR lokasi LIKE ? ORDER BY id DESC";
//        List<Laboratorium> hasil = new ArrayList<Laboratorium>();
//        String pola = "%" + (kataKunci == null ? "" : kataKunci.trim()) + "%";
//        try (Connection conn = DatabaseConnection.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//            ps.setString(1, pola);
//            ps.setString(2, pola);
//            ps.setString(3, pola);
//            try (ResultSet rs = ps.executeQuery()) {
//                while (rs.next()) hasil.add(dariBaris(rs));
//            }
//        }
//        return hasil;
//    }
//
//    private void isiParameter(PreparedStatement ps, Laboratorium lab) throws SQLException {
//        ps.setString(1, lab.getKodeLaboratorium().trim());
//        ps.setString(2, lab.getNamaLaboratorium().trim());
//        ps.setString(3, lab.getLokasi().trim());
//        ps.setInt(4, lab.getKapasitas());
//        ps.setString(5, lab.getFasilitas() == null ? "" : lab.getFasilitas().trim());
//    }
//
//    private Laboratorium dariBaris(ResultSet rs) throws SQLException {
//        return new Laboratorium(
//                rs.getInt("id"),
//                rs.getString("kode_laboratorium"),
//                rs.getString("nama_laboratorium"),
//                rs.getString("lokasi"),
//                rs.getInt("kapasitas"),
//                rs.getString("fasilitas")
//        );
//    }
//}
