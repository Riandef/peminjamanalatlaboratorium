package model;

public enum StatusPeminjaman {
    DIPINJAM, DIKEMBALIKAN, BATAL;

    public boolean bolehMenjadi(StatusPeminjaman baru) {
        if (this == DIPINJAM) {
            return baru == DIKEMBALIKAN || baru == BATAL;
        }
        return false;
    }

    public boolean aktif() {
        return this == DIPINJAM;
    }
}