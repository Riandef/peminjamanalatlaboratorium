package exception;

public class KuotaHabisException extends AturanBisnisException {
    private final String kodeAlat;
    private final int kuota;

    public KuotaHabisException(String kodeAlat, int kuota) {
        super("kuota alat " + kodeAlat + " sudah penuh (kuota " + kuota + ")");
        this.kodeAlat = kodeAlat;
        this.kuota = kuota;
    }

    public String getKodeAlat() {
        return kodeAlat;
    }

    public int getKuota() {
        return kuota;
    }
}