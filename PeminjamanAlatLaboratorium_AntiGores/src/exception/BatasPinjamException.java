package exception;

public class BatasPinjamException extends AturanBisnisException {
    private final String namaMahasiswa;
    private final int batasMaksimal;

    public BatasPinjamException(String namaMahasiswa, int batasMaksimal) {
        super(namaMahasiswa + " sudah mencapai batas maksimal peminjaman aktif (maksimal " + batasMaksimal + " alat)");
        this.namaMahasiswa = namaMahasiswa;
        this.batasMaksimal = batasMaksimal;
    }

    public String getNamaMahasiswa() {
        return namaMahasiswa;
    }

    public int getBatasMaksimal() {
        return batasMaksimal;
    }
}