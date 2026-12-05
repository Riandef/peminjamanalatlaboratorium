package gui;

import dao.AlatDao;
import exception.AppException;
import model.Alat;
import db.Koneksi;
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

public class FormAlat extends BaseForm {

    private final AlatDao dao = new AlatDao();

    // Dibuat di dalam susunKomponen(), jangan di baris deklarasi
    private JTextField txtKode;
    private JTextField txtNama;
    private JTextField txtJumlahTotal;
    private JTextField txtJumlahTersedia;
    private GenericTableModel<Alat> model;
    private JTable tabel;
    private int kodeTerpilih;

    public FormAlat() {
        super("Data Alat", 720, 440);
        muatTabel();
    }

    @Override
    protected void susunKomponen() {
        txtKode = new JTextField();
        txtNama = new JTextField();
        txtJumlahTotal = new JTextField();
        txtJumlahTersedia = new JTextField();

        String[] label = {"Kode", "Nama", "Jumlah Total", "Jumlah Tersedia"};
        JComponent[] isian = {txtKode, txtNama, txtJumlahTotal, txtJumlahTersedia};
        String[] kolom = {"Kode", "Nama", "Jumlah Total", "Jumlah Tersedia"};

        model = new GenericTableModel<Alat>(
                kolom,
                a -> new Object[]{a.getKode(), a.getNama(), a.getJumlahTotal(), a.getJumlahTersedia()}
        );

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
        atas.add(panelIsian("Isian Alat", label, isian), BorderLayout.CENTER);
        atas.add(panelTombol, BorderLayout.SOUTH);

        setLayout(new BorderLayout(8, 8));
        add(atas, BorderLayout.NORTH);
        add(new JScrollPane(tabel), BorderLayout.CENTER);
    }

    private void muatTabel() {
        try {
            List<Alat> daftar = dao.ambilSemua();
            model.isiUlang(daftar);
        } catch (AppException e) {
            tampilkanKesalahan(e);
        }
    }

    private void kosongkan() {
        kodeTerpilih = 0;
        txtKode.setText("");
        txtNama.setText("");
        txtJumlahTotal.setText("");
        txtJumlahTersedia.setText("");
        tabel.clearSelection();
        txtKode.requestFocus();
    }

    private void pilihBaris(Alat a) {
        kodeTerpilih = a.getKode();
        txtKode.setText(String.valueOf(a.getKode()));
        txtNama.setText(a.getNama());
        txtJumlahTotal.setText(String.valueOf(a.getJumlahTotal()));
        txtJumlahTersedia.setText(String.valueOf(a.getJumlahTersedia()));
    }

    private int parseAngka(String teks, String namaField) {
        try {
            return Integer.parseInt(teks.trim());
        } catch (NumberFormatException ex) {
            pesan("Isian " + namaField + " harus berupa angka bulat.");
            throw ex;
        }
    }

    private Alat dariIsian() {
        int kode = parseAngka(txtKode.getText(), "Kode");
        String nama = txtNama.getText();
        int total = parseAngka(txtJumlahTotal.getText(), "Jumlah Total");
        int tersedia = parseAngka(txtJumlahTersedia.getText(), "Jumlah Tersedia");
        return new Alat(kode, nama, total, tersedia);
    }

    private void simpan() {
        try {
            Alat a = dariIsian();
            dao.simpan(a);
            pesan("Data alat dengan kode " + a.getKode() + " berhasil disimpan.");
            kosongkan();
            muatTabel();
        } catch (NumberFormatException ignored) {
            // Pesan sudah ditampilkan di parseAngka
        } catch (AppException e) {
            tampilkanKesalahan(e);
        }
    }

    private void ubah() {
        if (kodeTerpilih == 0) {
            pesan("Pilih dulu satu baris di tabel.");
            return;
        }
        try {
            Alat a = dariIsian();
            if (dao.ubah(a)) {
                pesan("Perubahan data alat disimpan.");
                kosongkan();
                muatTabel();
            } else {
                pesan("Tidak ada baris yang berubah.");
            }
        } catch (NumberFormatException ignored) {
            // Pesan sudah ditampilkan di parseAngka
        } catch (AppException e) {
            tampilkanKesalahan(e);
        }
    }

    private void hapus() {
        if (kodeTerpilih == 0) {
            pesan("Pilih dulu satu baris di tabel.");
            return;
        }
        if (!konfirmasi("Hapus alat dengan kode " + kodeTerpilih + "?")) {
            return;
        }
        try {
            if (dao.hapus(kodeTerpilih)) {
                pesan("Satu baris alat dihapus.");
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
                new FormAlat().setVisible(true);
            }
        });
    }
}