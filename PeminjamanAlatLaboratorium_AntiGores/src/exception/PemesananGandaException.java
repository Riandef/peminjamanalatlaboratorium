package exception;

public class PemesananGandaException extends AturanBisnisException {
    public PemesananGandaException(String namaMahasiswa, String kodeAlat) {
        super(namaMahasiswa + " sudah punya peminjaman aktif pada alat " + kodeAlat);
    }
}