package uji;

import dao.Peminjaman2Dao;

public class UjiSqlTersusunPeminjaman2 {
    public static void main(String[] args) {
        Peminjaman2Dao dao = new Peminjaman2Dao();
        System.out.println("INSERT :");
        System.out.println("  " + dao.lihatSqlInsert());
        System.out.println("UPDATE :");
        System.out.println("  " + dao.lihatSqlUpdate());
    }
}