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
//    private JTextField fCari, fKode, fNama, fLokasi, fKapasitas, fFasilitas;
//    private JTable tabel;
//    private DefaultTableModel model;
//    private int idTerpilih = 0;
//
//    public LaboratoriumForm() {
//        super("Manajemen Data Laboratorium");
//        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        setSize(950, 650);
//        setMinimumSize(new Dimension(800, 550));
//        setLocationRelativeTo(null);
//        susunKomponen();
//        muatTabel();
//    }
//
//    private void susunKomponen() {
//        setLayout(new BorderLayout(8, 8));
//
//        // Bagian atas: form berjajar seperti contoh FormJadwal.
//        JPanel bagianAtas = new JPanel(new BorderLayout(5, 5));
//        bagianAtas.setBorder(BorderFactory.createTitledBorder("Isian Laboratorium"));
//
//        JPanel form = new JPanel(new GridBagLayout());
//        GridBagConstraints gbc = new GridBagConstraints();
//        gbc.insets = new Insets(3, 6, 3, 6);
//        gbc.fill = GridBagConstraints.HORIZONTAL;
//        gbc.weightx = 0;
//
//        fKode = new JTextField();
//        fNama = new JTextField();
//        fLokasi = new JTextField();
//        fKapasitas = new JTextField();
//        fFasilitas = new JTextField();
//
//        String[] labels = {"Kode", "Nama", "Lokasi", "Kapasitas", "Fasilitas"};
//        JTextField[] fields = {fKode, fNama, fLokasi, fKapasitas, fFasilitas};
//        for (int i = 0; i < labels.length; i++) {
//            gbc.gridx = 0;
//            gbc.gridy = i;
//            gbc.weightx = 0;
//            form.add(new JLabel(labels[i]), gbc);
//
//            gbc.gridx = 1;
//            gbc.weightx = 1;
//            form.add(fields[i], gbc);
//        }
//        bagianAtas.add(form, BorderLayout.CENTER);
//
//        JButton btnBaru = new JButton("Baru");
//        JButton btnSimpan = new JButton("Simpan");
//        JButton btnUbah = new JButton("Ubah");
//        JButton btnHapus = new JButton("Hapus");
//        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 3));
//        tombol.add(btnBaru);
//        tombol.add(btnSimpan);
//        tombol.add(btnUbah);
//        tombol.add(btnHapus);
//        bagianAtas.add(tombol, BorderLayout.SOUTH);
//
//        add(bagianAtas, BorderLayout.NORTH);
//
//        // Tabel memenuhi area tengah, seperti contoh.
//        String[] kolom = {"ID", "Kode", "Nama Laboratorium", "Lokasi", "Kapasitas", "Fasilitas"};
//        model = new DefaultTableModel(kolom, 0) {
//            @Override public boolean isCellEditable(int row, int column) { return false; }
//        };
//        tabel = new JTable(model);
//        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
//        tabel.setRowHeight(22);
//        tabel.getTableHeader().setReorderingAllowed(false);
//        tabel.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
//        add(new JScrollPane(tabel), BorderLayout.CENTER);
//
//        // Pencarian dipindahkan ke bagian bawah.
//        JPanel panelCari = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 5));
//        fCari = new JTextField(22);
//        JButton btnCari = new JButton("Cari");
//        JButton btnSemua = new JButton("Tampilkan Semua");
//        panelCari.add(new JLabel("Cari kode/nama/lokasi:"));
//        panelCari.add(fCari);
//        panelCari.add(btnCari);
//        panelCari.add(btnSemua);
//        add(panelCari, BorderLayout.SOUTH);
//
//        btnCari.addActionListener(e -> cariData());
//        fCari.addActionListener(e -> cariData());
//        btnSemua.addActionListener(e -> {
//            fCari.setText("");
//            muatTabel();
//        });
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
//        int kapasitas;
//        try {
//            kapasitas = Integer.parseInt(fKapasitas.getText().trim());
//        } catch (NumberFormatException ex) {
//            throw new IllegalArgumentException("Kapasitas harus berupa angka.");
//        }
//        Laboratorium lab = new Laboratorium(idTerpilih, fKode.getText(), fNama.getText(),
//                fLokasi.getText(), kapasitas, fFasilitas.getText());
//        lab.validasi();
//        return lab;
//    }
//
//    private void simpanData() {
//        try {
//            if (dao.simpan(ambilDariForm())) {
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
