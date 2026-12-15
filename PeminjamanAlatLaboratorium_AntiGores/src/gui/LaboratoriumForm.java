
package gui;

import dao.LaboratoriumDAO;
import exception.AppException;
import model.Laboratorium;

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

public class LaboratoriumForm extends BaseForm {

    private final LaboratoriumDAO dao = new LaboratoriumDAO();

    private JTextField txtId;
    private JTextField txtKode;
    private JTextField txtNama;
    private JTextField txtLokasi;
    private JTextField txtKapasitas;
    private JTextField txtFasilitas;
    private JTextField txtCari;

    private GenericTableModel<Laboratorium> model;
    private JTable tabel;

    private int idTerpilih = 0;

    public LaboratoriumForm() {
        super("Data Laboratorium", 850, 550);
        muatTabel();
    }

    @Override
    protected void susunKomponen() {

        txtId = new JTextField();
        txtKode = new JTextField();
        txtNama = new JTextField();
        txtLokasi = new JTextField();
        txtKapasitas = new JTextField();
        txtFasilitas = new JTextField();
        txtCari = new JTextField(18);

        txtId.setEditable(false);

        String[] label = {
                "ID", "Kode", "Nama Laboratorium",
                "Lokasi", "Kapasitas", "Fasilitas"
        };

        JComponent[] isian = {
                txtId, txtKode, txtNama,
                txtLokasi, txtKapasitas, txtFasilitas
        };

        String[] kolom = {
                "ID", "Kode", "Nama Laboratorium",
                "Lokasi", "Kapasitas", "Fasilitas"
        };

        model = new GenericTableModel<Laboratorium>(
                kolom,
                lab -> new Object[]{
                        lab.getId(),
                        lab.getKodeLaboratorium(),
                        lab.getNamaLaboratorium(),
                        lab.getLokasi(),
                        lab.getKapasitas(),
                        lab.getFasilitas()
                }
        );

        tabel = new JTable(model);

        tabel.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        tabel.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()
                    && tabel.getSelectedRow() >= 0) {

                pilihBaris(
                        model.baris(tabel.getSelectedRow())
                );
            }
        });

        JButton btnBaru = new JButton("Baru");
        JButton btnSimpan = new JButton("Simpan");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnCari = new JButton("Cari");
        JButton btnSemua = new JButton("Tampilkan Semua");

        btnBaru.addActionListener(e -> kosongkan());
        btnSimpan.addActionListener(e -> simpan());
        btnUbah.addActionListener(e -> ubah());
        btnHapus.addActionListener(e -> hapus());
        btnCari.addActionListener(e -> cari());

        btnSemua.addActionListener(e -> {
            txtCari.setText("");
            muatTabel();
        });

        JPanel panelTombol = new JPanel();

        panelTombol.add(btnBaru);
        panelTombol.add(btnSimpan);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);

        JPanel panelCari =
                new JPanel(new FlowLayout(FlowLayout.LEFT));

        panelCari.add(new JLabel("Cari Laboratorium:"));
        panelCari.add(txtCari);
        panelCari.add(btnCari);
        panelCari.add(btnSemua);

        JPanel atas = new JPanel(new BorderLayout());

        atas.add(
                panelIsian("Isian Laboratorium", label, isian),
                BorderLayout.NORTH
        );

        atas.add(panelTombol, BorderLayout.CENTER);
        atas.add(panelCari, BorderLayout.SOUTH);

        setLayout(new BorderLayout(8, 8));

        add(atas, BorderLayout.NORTH);
        add(new JScrollPane(tabel), BorderLayout.CENTER);
    }

    // Mencari data laboratorium
    private void cari() {

        String kataKunci = txtCari.getText().trim();

        if (kataKunci.isEmpty()) {
            muatTabel();
            return;
        }

        try {
            List<Laboratorium> hasil = dao.cari(kataKunci);

            model.isiUlang(hasil);

            if (hasil.isEmpty()) {
                pesan("Data laboratorium tidak ditemukan.");
            }

        } catch (AppException e) {
            tampilkanKesalahan(e);
        }
    }

    // Memuat seluruh data laboratorium
    private void muatTabel() {

        try {
            List<Laboratorium> daftar = dao.ambilSemua();

            model.isiUlang(daftar);

        } catch (AppException e) {
            tampilkanKesalahan(e);
        }
    }

    // Mengosongkan seluruh isian
    private void kosongkan() {

        idTerpilih = 0;

        txtId.setText("");
        txtKode.setText("");
        txtNama.setText("");
        txtLokasi.setText("");
        txtKapasitas.setText("");
        txtFasilitas.setText("");

        tabel.clearSelection();
        txtKode.requestFocus();
    }

    // Memilih data dari tabel
    private void pilihBaris(Laboratorium lab) {

        idTerpilih = lab.getId();

        txtId.setText(String.valueOf(lab.getId()));
        txtKode.setText(lab.getKodeLaboratorium());
        txtNama.setText(lab.getNamaLaboratorium());
        txtLokasi.setText(lab.getLokasi());
        txtKapasitas.setText(
                String.valueOf(lab.getKapasitas())
        );
        txtFasilitas.setText(lab.getFasilitas());
    }

    // Mengubah teks menjadi angka
    private int parseAngka(String teks, String namaField) {

        try {
            return Integer.parseInt(teks.trim());

        } catch (NumberFormatException ex) {
            pesan("Isian " + namaField
                    + " harus berupa angka bulat.");
            throw ex;
        }
    }

    // Mengambil data dari form
    private Laboratorium dariIsian() {

        int kapasitas = parseAngka(
                txtKapasitas.getText(), "Kapasitas"
        );

        Laboratorium lab = new Laboratorium(
                idTerpilih,
                txtKode.getText().trim(),
                txtNama.getText().trim(),
                txtLokasi.getText().trim(),
                kapasitas,
                txtFasilitas.getText().trim()
        );

        return lab;
    }

    // Menyimpan data laboratorium
    private void simpan() {

        try {
            Laboratorium lab = dariIsian();

            dao.simpan(lab);

            pesan("Data laboratorium berhasil disimpan.");

            kosongkan();
            muatTabel();

        } catch (NumberFormatException ignored) {
            // Pesan kesalahan sudah ditampilkan.

        } catch (AppException e) {
            tampilkanKesalahan(e);
        }
    }

    // Mengubah data laboratorium
    private void ubah() {

        if (idTerpilih == 0) {
            pesan("Pilih dulu satu baris di tabel.");
            return;
        }

        try {
            Laboratorium lab = dariIsian();

            if (dao.ubah(lab)) {

                pesan("Data laboratorium berhasil diubah.");

                kosongkan();
                muatTabel();

            } else {
                pesan("Tidak ada data yang berubah.");
            }

        } catch (NumberFormatException ignored) {
            // Pesan kesalahan sudah ditampilkan.

        } catch (AppException e) {
            tampilkanKesalahan(e);
        }
    }

    // Menghapus data laboratorium
    private void hapus() {

        if (idTerpilih == 0) {
            pesan("Pilih dulu satu baris di tabel.");
            return;
        }

        if (!konfirmasi(
                "Hapus laboratorium dengan ID "
                        + idTerpilih + "?")) {
            return;
        }

        try {
            if (dao.hapus(idTerpilih)) {

                pesan("Data laboratorium berhasil dihapus.");

                kosongkan();
                muatTabel();

            } else {
                pesan("Tidak ada data yang terhapus.");
            }

        } catch (AppException e) {
            tampilkanKesalahan(e);
        }
    }

    // Menjalankan form
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new LaboratoriumForm().setVisible(true);
        });
    }
}
