package gui;

import dao.Peminjaman2Dao;
import exception.AppException;
import model.Peminjaman2;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.util.List;

public class FormPeminjaman2 extends BaseForm {
    private final Peminjaman2Dao dao = new Peminjaman2Dao();

    // JANGAN diberi nilai awal di sini — harus di dalam susunKomponen().
    private JTextField txtKode;
    private JTextField txtNim;
    private JTextField txtTanggalPinjam;
    private JTextField txtTanggalKembali;

    private GenericTableModel<Peminjaman2> model;
    private JTable tabel;
    private int idTerpilih;

    public FormPeminjaman2() {
        super("Anti Gores — Data Peminjaman Alat", 720, 440);
        muatTabel();
    }

    @Override
    protected void susunKomponen() {
        txtKode = new JTextField();
        txtNim = new JTextField();
        txtTanggalPinjam = new JTextField();
        txtTanggalKembali = new JTextField();

        String[] label = {"Kode", "NIM", "Tanggal Pinjam", "Tanggal Kembali"};
        JComponent[] isian = {txtKode, txtNim, txtTanggalPinjam, txtTanggalKembali};

        String[] kolom = {"Kode", "NIM", "Tanggal Pinjam", "Tanggal Kembali"};
        model = new GenericTableModel<Peminjaman2>(kolom,
                p -> new Object[]{p.getKode(), p.getNim(),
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

        JPanel atas = new JPanel(new BorderLayout());
        atas.add(panelIsian("Isian Peminjaman", label, isian), BorderLayout.CENTER);
        atas.add(panelTombol, BorderLayout.SOUTH);

        setLayout(new BorderLayout(8, 8));
        add(atas, BorderLayout.NORTH);
        add(new JScrollPane(tabel), BorderLayout.CENTER);
    }

    private void muatTabel() {
        try {
            List<Peminjaman2> daftar = dao.ambilSemua();
            model.isiUlang(daftar);
        } catch (AppException e) {
            tampilkanKesalahan(e);
        }
    }

    private void kosongkan() {
        idTerpilih = 0;
        txtKode.setText("");
        txtNim.setText("");
        txtTanggalPinjam.setText("");
        txtTanggalKembali.setText("");
        tabel.clearSelection();
        txtKode.requestFocus();
    }

    private void pilihBaris(Peminjaman2 p) {
        idTerpilih = p.getId();
        txtKode.setText(p.getKode());
        txtNim.setText(p.getNim());
        txtTanggalPinjam.setText(p.getTanggalPinjam());
        txtTanggalKembali.setText(p.getTanggalKembali());
    }

    /** Mengambil isian layar menjadi objek. Belum divalidasi di sini. */
    private Peminjaman2 dariIsian() {
        Peminjaman2 p = new Peminjaman2(
                txtKode.getText(),
                txtNim.getText(),
                txtTanggalPinjam.getText(),
                txtTanggalKembali.getText()
        );
        p.setId(idTerpilih);
        return p;
    }

    private void simpan() {
        try {
            Peminjaman2 p = dariIsian();
            p.setId(0);
            dao.simpan(p);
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
        if (idTerpilih == 0) {
            pesan("Pilih dulu satu baris di tabel.");
            return;
        }
        if (!konfirmasi("Hapus peminjaman dengan id " + idTerpilih + "?")) {
            return;
        }
        try {
            if (dao.hapus(idTerpilih)) {
                pesan("Satu baris dihapus.");
                kosongkan();
                muatTabel();
            } else {
                pesan("Tidak ada baris yang terhapus.");
            }
        } catch (AppException e) {
            tampilkanKesalahan(e);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new FormPeminjaman2().setVisible(true);
            }
        });
    }
}