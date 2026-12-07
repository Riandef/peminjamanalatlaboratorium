package gui;
import db.Koneksi;
import javax.swing.*;
import java.awt.*;

public class FormBeranda extends JFrame {
    public FormBeranda() {
        super("Beranda - Peminjaman Alat Laboratorium");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        susunKomponen();
    }

    private void susunKomponen() {
        setLayout(new BorderLayout(8, 8));

        JLabel judul = new JLabel("Sistem Peminjaman Alat Laboratorium — Tim Antigores", JLabel.CENTER);
        judul.setBorder(BorderFactory.createEmptyBorder(12, 0, 0, 0));

        JButton btnAlat = new JButton("Menu Detail Alat");
        JButton btnMahasiswa = new JButton("Menu Mahasiswa");
        JButton btnLab = new JButton("Menu Laboratorium");
        JButton btnPeminjaman = new JButton("Menu Peminjaman");
        JButton btnKeluar = new JButton("Keluar");

        btnAlat.addActionListener(e -> new FormAlat().setVisible(true));
        btnMahasiswa.addActionListener(e -> new FormMahasiswa().setVisible(true));
        btnPeminjaman.addActionListener(e -> new FormPeminjaman().setVisible(true));
<<<<<<< Updated upstream

        // Sambungkan tombol teman timmu (buka komentar '//' jika file form mereka sudah digabung ke project)


        //komentar yang bawah ni bi
         btnAlat.addActionListener(e -> new FormAlat().setVisible(true));
         btnMahasiswa.addActionListener(e -> new FormMahasiswa().setVisible(true));
=======
>>>>>>> Stashed changes
        // btnLab.addActionListener(e -> new FormLaboratorium().setVisible(true));

        btnKeluar.addActionListener(e -> System.exit(0));

        JPanel panelTombol = new JPanel(new GridLayout(5, 1, 8, 8));
        panelTombol.setBorder(BorderFactory.createEmptyBorder(16, 40, 16, 40));
        panelTombol.add(btnAlat);
        panelTombol.add(btnMahasiswa);
        panelTombol.add(btnLab);
        panelTombol.add(btnPeminjaman);
        panelTombol.add(btnKeluar);

        add(judul, BorderLayout.NORTH);
        add(panelTombol, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormBeranda().setVisible(true));
    }
}