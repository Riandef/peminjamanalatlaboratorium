//package uji;
//
//import dao.LaboratoriumDAO;
//import dao.impl.LaboratoriumDAOImpl;
//import model.Laboratorium;
//
//public class UjiCRUD {
//    public static void main(String[] args) {
//        LaboratoriumDAO dao = new LaboratoriumDAOImpl();
//        try {
//            String kode = "LAB-TEST-" + System.currentTimeMillis();
//            Laboratorium lab = new Laboratorium(
//                    kode, "Laboratorium Uji CRUD", "Gedung Pengujian", 15, "Perangkat uji"
//            );
//
//            boolean simpan = dao.simpan(lab);
//            System.out.println("[simpan] " + simpan + ", id=" + lab.getId());
//
//            lab.setNamaLaboratorium("Laboratorium Uji CRUD Diubah");
//            boolean ubah = dao.ubah(lab);
//            System.out.println("[ubah] " + ubah);
//
//            boolean hapus = dao.hapus(lab.getId());
//            System.out.println("[hapus] " + hapus);
//        } catch (Exception ex) {
//            System.err.println("Uji CRUD gagal: " + ex.getMessage());
//            ex.printStackTrace();
//        }
//    }
//}
