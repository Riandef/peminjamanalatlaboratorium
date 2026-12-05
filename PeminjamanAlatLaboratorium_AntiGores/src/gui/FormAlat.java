package gui;

import dao.AlatDao;
import exception.AppException;
import model.Alat;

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
import java.awt.FlowLayout;
import java.util.List;

public class FormAlat extends BaseForm {

    private final AlatDao dao = new AlatDao();

    // Dibuat di dalam susunKomponen(), jangan di baris deklarasi
    private JTextField txtKode;
    private JTextField txtNama;
    private JTextField txtJumlahTotal;
    private JTextField txtJumlahTersedia;
    private JTextField txtCari;
    private GenericTableModel<Alat> model;
    private JTable tabel;
    private int kodeTerpilih;

    public FormAlat() {
        super("Data Alat", 720, 460);
        muatTabel();
    }

    @Override
    protected void susunKomponen() {
        txtKode = new JTextField();
        txtNama = new JTextField();
        txtJumlahTotal = new JTextField();
        txtJumlahTersedia = new JTextField();
        txtCari = new JTextField(18);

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
        JButton btnCari = new JButton("Cari");
        JButton btnTampilkanSemua = new JButton("Tampilkan Semua");

        btnBaru.addActionListener(e -> kosongkan());
        btnSimpan.addActionListener(e -> simpan());
        btnUbah.addActionListener(e -> ubah());
        btnHapus.addActionListener(e -> hapus());
        btnCari.addActionListener(e -> cari());
        btnTampilkanSemua.addActionListener(e -> {
            txtCari.setText("");
            muatTabel();
        });

        JPanel panelTombol = new JPanel();
        panelTombol.add(btnBaru);
        panelTombol.add(btnSimpan);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);

        JPanel panelCari = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelCari.add(new JLabel("Cari Nama:"));
        panelCari.add(txtCari);
        panelCari.add(btnCari);
        panelCari.add(btnTampilkanSemua);

        JPanel atas = new JPanel(new BorderLayout());
        atas.add(panelIsian("Isian Alat", label, isian), BorderLayout.NORTH);
        atas.add(panelTombol, BorderLayout.CENTER);
        atas.add(panelCari, BorderLayout.SOUTH);

        setLayout(new BorderLayout(8, 8));
        add(atas, BorderLayout.NORTH);
        add(new JScrollPane(tabel), BorderLayout.CENTER);
    }

    private void cari() {
        String kataKunci = txtCari.getText().trim();
        if (kataKunci.isEmpty()) {
            muatTabel();
            return;
        }
        try {
            List<Alat> hasil = dao.cariNama(kataKunci);
            model.isiUlang(hasil);
            if (hasil.isEmpty()) {
                pesan("Data alat dengan nama \"" + kataKunci + "\" tidak ditemukan.");
            }
        } catch (AppException e) {
            tampilkanKesalahan(e);
        }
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