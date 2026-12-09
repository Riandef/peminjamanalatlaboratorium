package gui;

import dao.PeminjamanDao;
import db.Koneksi;
import exception.AppException;
import exception.DataAccessException;
import exception.KuotaHabisException;
import exception.ValidationException;
import model.Peminjaman;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class FormPeminjaman extends BaseForm {
    private final PeminjamanDao dao = new PeminjamanDao();

    // JANGAN diberi nilai awal di sini — harus di dalam susunKomponen().
    private JTextField txtKode;
    private JTextField txtnim;
    private JTextField txtTanggalPinjam;
    private JTextField txtTanggalKembali;
    private JTextField txtCarinim;

    private GenericTableModel<Peminjaman> model;
    private JTable tabel;
    private int idTerpilih;

    public FormPeminjaman() {
        super("Anti Gores — Data Peminjaman Alat", 720, 440);
        muatTabel();
    }

    @Override
    protected void susunKomponen() {
        txtKode = new JTextField();
        txtnim = new JTextField();
        txtTanggalPinjam = new JTextField();
        txtTanggalKembali = new JTextField();
        txtCarinim = new JTextField(14);

        String[] label = {"Kode", "nim", "Tanggal Pinjam", "Tanggal Kembali"};
        JComponent[] isian = {txtKode, txtnim, txtTanggalPinjam, txtTanggalKembali};

        String[] kolom = {"Kode", "nim", "Tanggal Pinjam", "Tanggal Kembali"};
        model = new GenericTableModel<Peminjaman>(kolom,
                p -> new Object[]{p.getKode(), p.getnim(),
                        p.getTanggalPinjam(), p.getTanggalKembali()});

        tabel = new JTable(model);
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabel.getSelectedRow() >= 0) {
                pilihBaris(model.baris(tabel.getSelectedRow()));
            }
        });

        JButton btnBaru = new JButton("Baru");
        JButton btnSimpan = new JButton("Simpan");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");

        btnBaru.addActionListener(e -> kosongkan());
        btnSimpan.addActionListener(e -> simpan());
        btnUbah.addActionListener(e -> ubah());
        btnHapus.addActionListener(e -> hapus());

        JPanel panelTombol = new JPanel();
        panelTombol.add(btnBaru);
        panelTombol.add(btnSimpan);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);

        JButton btnCari = new JButton("Cari nim");
        JButton btnSemua = new JButton("Tampilkan semua");
        btnCari.addActionListener(e -> carinim());
        btnSemua.addActionListener(e -> {
            txtCarinim.setText("");
            muatTabel();
        });

        JPanel panelCari = new JPanel();
        panelCari.add(new JLabel("nim:"));
        panelCari.add(txtCarinim);
        panelCari.add(btnCari);
        panelCari.add(btnSemua);

        JPanel atas = new JPanel(new BorderLayout());
        atas.add(panelIsian("Isian Peminjaman", label, isian), BorderLayout.CENTER);
        atas.add(panelTombol, BorderLayout.SOUTH);

        setLayout(new BorderLayout(8, 8));
        add(atas, BorderLayout.NORTH);
        add(new JScrollPane(tabel), BorderLayout.CENTER);
        add(panelCari, BorderLayout.SOUTH);
    }

    private void muatTabel() {
        try {
            List<Peminjaman> daftar = dao.ambilSemua();
            model.isiUlang(daftar);
        } catch (AppException e) {
            tampilkanKesalahan(e);
        }
    }

    private void kosongkan() {
        idTerpilih = 0;
        txtKode.setText("");
        txtnim.setText("");
        txtTanggalPinjam.setText("");
        txtTanggalKembali.setText("");
        tabel.clearSelection();
        txtKode.requestFocus();
    }

    private void pilihBaris(Peminjaman p) {
        idTerpilih = p.getId();
        txtKode.setText(String.valueOf(p.getKode()));
        txtnim.setText(p.getnim());
        txtTanggalPinjam.setText(p.getTanggalPinjam());
        txtTanggalKembali.setText(p.getTanggalKembali());
    }

    /** Mengambil isian layar menjadi objek serta menerjemahkan kode menjadi int. */
    private Peminjaman dariIsian() throws ValidationException {
        int kodeAngka;
        try {
            kodeAngka = Integer.parseInt(txtKode.getText().trim());
        } catch (NumberFormatException e) {
            throw new ValidationException("kode", "harus berupa angka");
        }

        Peminjaman p = new Peminjaman(
                kodeAngka,
                txtnim.getText(),
                txtTanggalPinjam.getText(),
                txtTanggalKembali.getText()
        );
        p.setId(idTerpilih);
        return p;
    }

    private void cekStokAlat(int kode) throws AppException {
        String sql = "SELECT jumlah_total, jumlah_tersedia FROM alat WHERE kode = ?";
        try (Connection conn = Koneksi.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, kode);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    throw new ValidationException("kode", "tidak ditemukan di data alat");
                }
                int jumlahTotal = rs.getInt("jumlah_total");
                int jumlahTersedia = rs.getInt("jumlah_tersedia");
                if (jumlahTersedia <= 0) {
                    throw new KuotaHabisException(String.valueOf(kode), jumlahTotal);
                }
            }
        } catch (SQLException e) {
            throw new DataAccessException("gagal mengecek stok alat", e);
        }
    }

    private void kurangiStokAlat(int kode) throws AppException {
        String sql = "UPDATE alat SET jumlah_tersedia = jumlah_tersedia - 1 "
                + "WHERE kode = ? AND jumlah_tersedia > 0";
        try (Connection conn = Koneksi.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, kode);
            int terupdate = ps.executeUpdate();
            if (terupdate == 0) {
                throw new DataAccessException("stok alat dengan kode " + kode + " gagal dikurangi", null);
            }
        } catch (SQLException e) {
            throw new DataAccessException("gagal mengurangi stok alat", e);
        }
    }

    private void tambahStokAlat(int kode) throws AppException {
        String sql = "UPDATE alat SET jumlah_tersedia = jumlah_tersedia + 1 "
                + "WHERE kode = ? AND jumlah_tersedia < jumlah_total";
        try (Connection conn = Koneksi.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, kode);
            int terupdate = ps.executeUpdate();
            if (terupdate == 0) {
                throw new DataAccessException(
                        "stok alat dengan kode " + kode + " gagal dikembalikan", null);
            }
        } catch (SQLException e) {
            throw new DataAccessException("gagal mengembalikan stok alat", e);
        }
    }

    private void simpan() {
        try {
            Peminjaman p = dariIsian();
            p.setId(0);
            cekStokAlat(p.getKode());
            dao.simpan(p);
            kurangiStokAlat(p.getKode());
            pesan("Tersimpan dengan id " + p.getId() + ".");
            kosongkan();
            muatTabel();
        } catch (AppException e) {
            tampilkanKesalahan(e);
        }
    }

    private void ubah() {
        if (idTerpilih == 0) {
            pesan("Pilih dulu satu baris di tabel.");
            return;
        }
        try {
            if (dao.ubah(dariIsian())) {
                pesan("Perubahan disimpan.");
                muatTabel();
            } else {
                pesan("Tidak ada baris yang berubah.");
            }
        } catch (AppException e) {
            tampilkanKesalahan(e);
        }
    }

    private void hapus() {
        int baris = tabel.getSelectedRow();
        if (idTerpilih == 0 || baris < 0) {
            pesan("Pilih dulu satu baris di tabel.");
            return;
        }
        Peminjaman terpilih = model.baris(baris);
        if (!konfirmasi("Hapus peminjaman dengan id " + idTerpilih + "?")) {
            return;
        }
        try {
            if (dao.hapus(idTerpilih)) {
                tambahStokAlat(terpilih.getKode());
                pesan("Satu baris dihapus dan stok alat dikembalikan.");
                kosongkan();
                muatTabel();
            } else {
                pesan("Tidak ada baris yang terhapus.");
            }
        } catch (AppException e) {
            tampilkanKesalahan(e);
        }
    }

    private void carinim() {
        String nim = txtCarinim.getText().trim();
        if (nim.isEmpty()) {
            muatTabel();
            return;
        }
        try {
            List<Peminjaman> hasil = dao.carinim(nim);
            model.isiUlang(hasil);
            if (hasil.isEmpty()) {
                pesan("Tidak ada peminjaman dengan nim " + nim + ".");
            }
        } catch (AppException e) {
            tampilkanKesalahan(e);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new FormPeminjaman().setVisible(true);
            }
        });
    }
}