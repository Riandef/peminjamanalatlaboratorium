//package uji;
//
//import dao.LaboratoriumDAO;
//import dao.impl.LaboratoriumDAOImpl;
//import model.Laboratorium;
//
//public class UjiPencarian {
//    public static void main(String[] args) {
//        LaboratoriumDAO dao = new LaboratoriumDAOImpl();
//        try {
//            System.out.print("Hasil pencarian: ");
//            for (Laboratorium lab : dao.cari("Lab")) {
//                System.out.println(lab.getId() + " - " + lab.getNamaLaboratorium()
//                        + " (" + lab.getKodeLaboratorium() + ")");
//            }
//        } catch (Exception ex) {
//            System.err.println("Pencarian gagal: " + ex.getMessage());
//            ex.printStackTrace();
//        }
//    }
//}
