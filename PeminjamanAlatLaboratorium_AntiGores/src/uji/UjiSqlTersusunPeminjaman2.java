package uji;

import dao.PeminjamanDao;

public class UjiSqlTersusunPeminjaman2 {
    public static void main(String[] args) {
        PeminjamanDao dao = new PeminjamanDao();
        System.out.println("INSERT :");
        System.out.println("  " + dao.lihatSqlInsert());
        System.out.println("UPDATE :");
        System.out.println("  " + dao.lihatSqlUpdate());
    }
}