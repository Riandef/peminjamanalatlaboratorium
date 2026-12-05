//package gui;
//
//import dao.LaboratoriumDAO;
//import dao.impl.LaboratoriumDAOImpl;
//import model.Laboratorium;
//
//import javax.swing.*;
//import javax.swing.table.DefaultTableModel;
//import java.awt.*;
//import java.sql.SQLException;
//import java.util.List;
//
//public class LaboratoriumForm extends JFrame {
//    private final LaboratoriumDAO dao = new LaboratoriumDAOImpl();
//
//    private JTextField fCari;
//    private JTextField fKode;
//    private JTextField fNama;
//    private JTextField fLokasi;
//    private JTextField fKapasitas;
//    private JTextArea fFasilitas;
//    private JTable tabel;
//    private DefaultTableModel model;
//    private int idTerpilih = 0;
//
//    public LaboratoriumForm() {
//        super("Manajemen Data Laboratorium");
//        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        setSize(950, 580);
//        setLocationRelativeTo(null);
//        susunKomponen();
//        muatTabel();
//    }
//
//    private void susunKomponen() {
//        setLayout(new BorderLayout(8, 8));
//
//        JPanel panelAtas = new JPanel(new FlowLayout(FlowLayout.LEFT));
//        fCari = new JTextField(25);
//        JButton btnCari = new JButton("Cari");
//        JButton btnSemua = new JButton("Tampilkan Semua");
//        panelAtas.add(new JLabel("Cari kode/nama/lokasi:"));
//        panelAtas.add(fCari);
//        panelAtas.add(btnCari);
//        panelAtas.add(btnSemua);
//        add(panelAtas, BorderLayout.NORTH);
//
//        String[] kolom = {"ID", "Kode", "Nama Laboratorium", "Lokasi", "Kapasitas", "Fasilitas"};
//        model = new DefaultTableModel(kolom, 0) {
//            @Override public boolean isCellEditable(int row, int column) { return false; }
//        };
//        tabel = new JTable(model);
//        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
//        add(new JScrollPane(tabel), BorderLayout.CENTER);
//
//        JPanel panelForm = new JPanel(new BorderLayout(5, 5));
//        panelForm.setBorder(BorderFactory.createTitledBorder("Form Laboratorium"));
//
//        JPanel label = new JPanel(new GridLayout(5, 1, 5, 8));
//        JPanel input = new JPanel(new GridLayout(5, 1, 5, 8));
//        fKode = new JTextField(18);
//        fNama = new JTextField(18);
//        fLokasi = new JTextField(18);
//        fKapasitas = new JTextField(18);
//        fFasilitas = new JTextArea(4, 18);
//        fFasilitas.setLineWrap(true);
//        fFasilitas.setWrapStyleWord(true);
//
//        String[] labels = {"Kode", "Nama", "Lokasi", "Kapasitas", "Fasilitas"};
//        JComponent[] fields = {fKode, fNama, fLokasi, fKapasitas, new JScrollPane(fFasilitas)};
//        for (int i = 0; i < labels.length; i++) {
//            label.add(new JLabel(labels[i]));
//            input.add(fields[i]);
//        }
//        panelForm.add(label, BorderLayout.WEST);
//        panelForm.add(input, BorderLayout.CENTER);
//
//        JButton btnBaru = new JButton("Baru");
//        JButton btnSimpan = new JButton("Simpan");
//        JButton btnUbah = new JButton("Ubah");
//        JButton btnHapus = new JButton("Hapus");
//        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.CENTER));
//        tombol.add(btnBaru);
//        tombol.add(btnSimpan);
//        tombol.add(btnUbah);
//        tombol.add(btnHapus);
//
//        JPanel sisiKanan = new JPanel(new BorderLayout(5, 8));
//        sisiKanan.setPreferredSize(new Dimension(320, 10));
//        sisiKanan.add(panelForm, BorderLayout.CENTER);
//        sisiKanan.add(tombol, BorderLayout.SOUTH);
//        add(sisiKanan, BorderLayout.EAST);
//
//        btnCari.addActionListener(e -> cariData());
//        btnSemua.addActionListener(e -> muatTabel());
//        btnBaru.addActionListener(e -> bersihkanForm());
//        btnSimpan.addActionListener(e -> simpanData());
//        btnUbah.addActionListener(e -> ubahData());
//        btnHapus.addActionListener(e -> hapusData());
//        tabel.getSelectionModel().addListSelectionListener(e -> {
//            if (!e.getValueIsAdjusting() && tabel.getSelectedRow() >= 0) pilihBaris();
//        });
//    }
//
//    private Laboratorium ambilDariForm() {
//        String kapasitasText = fKapasitas.getText().trim();
//        int kapasitas;
//        try {
//            kapasitas = Integer.parseInt(kapasitasText);
//        } catch (NumberFormatException ex) {
//            throw new IllegalArgumentException("Kapasitas harus berupa angka.");
//        }
//        Laboratorium lab = new Laboratorium(
//                idTerpilih, fKode.getText(), fNama.getText(), fLokasi.getText(),
//                kapasitas, fFasilitas.getText()
//        );
//        lab.validasi();
//        return lab;
//    }
//
//    private void simpanData() {
//        try {
//            Laboratorium lab = ambilDariForm();
//            if (dao.simpan(lab)) {
//                JOptionPane.showMessageDialog(this, "Data laboratorium berhasil disimpan.");
//                bersihkanForm();
//                muatTabel();
//            }
//        } catch (IllegalArgumentException ex) {
//            tampilkanPesan(ex.getMessage());
//        } catch (SQLException ex) {
//            tampilkanPesan("Gagal menyimpan data: " + ex.getMessage());
//        }
//    }
//
//    private void ubahData() {
//        if (idTerpilih == 0) {
//            tampilkanPesan("Pilih data pada tabel yang akan diubah.");
//            return;
//        }
//        try {
//            if (dao.ubah(ambilDariForm())) {
//                JOptionPane.showMessageDialog(this, "Data laboratorium berhasil diubah.");
//                bersihkanForm();
//                muatTabel();
//            } else tampilkanPesan("Data tidak ditemukan.");
//        } catch (IllegalArgumentException ex) {
//            tampilkanPesan(ex.getMessage());
//        } catch (SQLException ex) {
//            tampilkanPesan("Gagal mengubah data: " + ex.getMessage());
//        }
//    }
//
//    private void hapusData() {
//        if (idTerpilih == 0) {
//            tampilkanPesan("Pilih data pada tabel yang akan dihapus.");
//            return;
//        }
//        int jawab = JOptionPane.showConfirmDialog(this, "Hapus data yang dipilih?",
//                "Konfirmasi", JOptionPane.YES_NO_OPTION);
//        if (jawab != JOptionPane.YES_OPTION) return;
//        try {
//            if (dao.hapus(idTerpilih)) {
//                JOptionPane.showMessageDialog(this, "Data berhasil dihapus.");
//                bersihkanForm();
//                muatTabel();
//            } else tampilkanPesan("Data tidak ditemukan.");
//        } catch (SQLException ex) {
//            tampilkanPesan("Gagal menghapus data: " + ex.getMessage());
//        }
//    }
//
//    private void cariData() {
//        try {
//            tampilkanData(dao.cari(fCari.getText()));
//        } catch (SQLException ex) {
//            tampilkanPesan("Pencarian gagal: " + ex.getMessage());
//        }
//    }
//
//    private void muatTabel() {
//        try {
//            tampilkanData(dao.ambilSemua());
//        } catch (SQLException ex) {
//            tampilkanPesan("Gagal memuat data. Periksa koneksi database. " + ex.getMessage());
//        }
//    }
//
//    private void tampilkanData(List<Laboratorium> daftar) {
//        model.setRowCount(0);
//        for (Laboratorium lab : daftar) {
//            model.addRow(new Object[]{lab.getId(), lab.getKodeLaboratorium(),
//                    lab.getNamaLaboratorium(), lab.getLokasi(), lab.getKapasitas(),
//                    lab.getFasilitas()});
//        }
//    }
//
//    private void pilihBaris() {
//        int row = tabel.getSelectedRow();
//        idTerpilih = Integer.parseInt(model.getValueAt(row, 0).toString());
//        fKode.setText(model.getValueAt(row, 1).toString());
//        fNama.setText(model.getValueAt(row, 2).toString());
//        fLokasi.setText(model.getValueAt(row, 3).toString());
//        fKapasitas.setText(model.getValueAt(row, 4).toString());
//        Object fasilitas = model.getValueAt(row, 5);
//        fFasilitas.setText(fasilitas == null ? "" : fasilitas.toString());
//    }
//
//    private void bersihkanForm() {
//        idTerpilih = 0;
//        fKode.setText("");
//        fNama.setText("");
//        fLokasi.setText("");
//        fKapasitas.setText("");
//        fFasilitas.setText("");
//        tabel.clearSelection();
//        fKode.requestFocus();
//    }
//
//    private void tampilkanPesan(String pesan) {
//        JOptionPane.showMessageDialog(this, pesan, "Informasi", JOptionPane.WARNING_MESSAGE);
//    }
//}
