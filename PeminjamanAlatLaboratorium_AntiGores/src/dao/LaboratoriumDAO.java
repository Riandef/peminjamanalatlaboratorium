package dao;

import model.Laboratorium;
import java.sql.SQLException;
import java.util.List;

public interface LaboratoriumDAO {
    boolean simpan(Laboratorium laboratorium) throws SQLException;
    boolean ubah(Laboratorium laboratorium) throws SQLException;
    boolean hapus(int id) throws SQLException;
    Laboratorium cariId(int id) throws SQLException;
    List<Laboratorium> ambilSemua() throws SQLException;
    List<Laboratorium> cari(String kataKunci) throws SQLException;
}
