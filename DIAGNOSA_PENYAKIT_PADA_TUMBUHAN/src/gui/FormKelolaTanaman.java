package gui;

import database.TanamanDAO;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.net.URL;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import model.Tanaman;

public class FormKelolaTanaman extends JFrame {

    private static final Color HIJAU_TUA = new Color(27, 94, 32);
    private static final Color HIJAU = new Color(46, 125, 50);
    private static final Color KREM = new Color(245, 248, 243);
    private static final Color PUTIH = Color.WHITE;

    private final TanamanDAO tanamanDAO = new TanamanDAO();
    private int idTerpilih = 0;

    private JTextField txtNama;
    private JTextArea txtDeskripsi;
    private JTable tabelTanaman;
    private DefaultTableModel modelTabel;

    public FormKelolaTanaman() {
        setTitle("Kelola Data Tanaman");
        setSize(800, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        buatTampilan();
        tampilkanData();
    }

    private void buatTampilan() {
        JPanel utama = new JPanel(new BorderLayout(0, 12));
        utama.setBackground(KREM);
        utama.setBorder(new EmptyBorder(14, 16, 14, 16));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HIJAU_TUA);
        header.setBorder(new EmptyBorder(12, 16, 12, 16));

        JPanel teksHeader = new JPanel();
        teksHeader.setLayout(new BoxLayout(teksHeader, BoxLayout.Y_AXIS));
        teksHeader.setOpaque(false);

        JLabel judul = new JLabel("KELOLA DATA TANAMAN");
        judul.setFont(new Font("Arial", Font.BOLD, 18));
        judul.setForeground(PUTIH);

        JLabel subjudul = new JLabel("Sistem Pakar Diagnosis Penyakit pada Tumbuhan");
        subjudul.setFont(new Font("Arial", Font.PLAIN, 12));
        subjudul.setForeground(new Color(220, 237, 222));

        teksHeader.add(judul);
        teksHeader.add(Box.createVerticalStrut(3));
        teksHeader.add(subjudul);
        header.add(teksHeader, BorderLayout.WEST);

        JPanel bagianForm = new JPanel(new BorderLayout(0, 8));
        bagianForm.setOpaque(false);

        JPanel panelInput = new JPanel(new GridBagLayout());
        panelInput.setBackground(PUTIH);
        panelInput.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(HIJAU),
                new EmptyBorder(12, 14, 12, 14)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel labelForm = new JLabel("INFORMASI TANAMAN");
        labelForm.setFont(new Font("Arial", Font.BOLD, 12));
        labelForm.setForeground(HIJAU_TUA);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panelInput.add(labelForm, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.weightx = 0;
        JLabel labelNama = new JLabel("Nama Tanaman");
        labelNama.setFont(new Font("Arial", Font.BOLD, 12));
        panelInput.add(labelNama, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        txtNama = new JTextField();
        txtNama.setFont(new Font("Arial", Font.PLAIN, 13));
        panelInput.add(txtNama, gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        JLabel labelDeskripsi = new JLabel("Deskripsi");
        labelDeskripsi.setFont(new Font("Arial", Font.BOLD, 12));
        panelInput.add(labelDeskripsi, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.anchor = GridBagConstraints.CENTER;
        txtDeskripsi = new JTextArea(3, 20);
        txtDeskripsi.setFont(new Font("Arial", Font.PLAIN, 13));
        txtDeskripsi.setLineWrap(true);
        txtDeskripsi.setWrapStyleWord(true);
        JScrollPane scrollDeskripsi = new JScrollPane(txtDeskripsi);
        panelInput.add(scrollDeskripsi, gbc);

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        panelTombol.setOpaque(false);

        JButton btnSimpan = buatTombol("Simpan", "simpan.png");
        JButton btnUbah = buatTombol("Ubah", "ubah.png");
        JButton btnHapus = buatTombol("Hapus", "hapus.png");
        JButton btnReset = buatTombol("Reset", "restart.png");

        btnSimpan.addActionListener(e -> simpanTanaman());
        btnUbah.addActionListener(e -> ubahTanaman());
        btnHapus.addActionListener(e -> hapusTanaman());
        btnReset.addActionListener(e -> resetForm());

        panelTombol.add(btnSimpan);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);
        panelTombol.add(btnReset);

        bagianForm.add(panelInput, BorderLayout.CENTER);
        bagianForm.add(panelTombol, BorderLayout.SOUTH);

        JPanel panelTabel = new JPanel(new BorderLayout(0, 6));
        panelTabel.setOpaque(false);

        JLabel judulTabel = new JLabel("DAFTAR DATA TANAMAN");
        judulTabel.setFont(new Font("Arial", Font.BOLD, 12));
        judulTabel.setForeground(HIJAU_TUA);

        String[] kolom = {"ID", "NAMA TANAMAN", "DESKRIPSI"};
        modelTabel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelTanaman = new JTable(modelTabel);
        tabelTanaman.setRowHeight(26);
        tabelTanaman.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelTanaman.setSelectionBackground(new Color(200, 230, 201));
        tabelTanaman.setSelectionForeground(Color.BLACK);
        tabelTanaman.setShowGrid(true);
        tabelTanaman.setGridColor(new Color(220, 220, 220));
        tabelTanaman.getTableHeader().setPreferredSize(new Dimension(0, 28));
        tabelTanaman.getColumnModel().getColumn(0).setPreferredWidth(50);
        tabelTanaman.getColumnModel().getColumn(1).setPreferredWidth(200);
        tabelTanaman.getColumnModel().getColumn(2).setPreferredWidth(450);

        tabelTanaman.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int baris = tabelTanaman.getSelectedRow();
                if (baris >= 0) {
                    idTerpilih = Integer.parseInt(modelTabel.getValueAt(baris, 0).toString());
                    Object valNama = modelTabel.getValueAt(baris, 1);
                    Object valDesk = modelTabel.getValueAt(baris, 2);
                    txtNama.setText(valNama != null ? valNama.toString() : "");
                    txtDeskripsi.setText(valDesk != null ? valDesk.toString() : "");
                }
            }
        });

        JScrollPane scrollTabel = new JScrollPane(tabelTanaman);
        panelTabel.add(judulTabel, BorderLayout.NORTH);
        panelTabel.add(scrollTabel, BorderLayout.CENTER);

        JPanel tengah = new JPanel(new BorderLayout(0, 10));
        tengah.setOpaque(false);
        tengah.add(bagianForm, BorderLayout.NORTH);
        tengah.add(panelTabel, BorderLayout.CENTER);

        utama.add(header, BorderLayout.NORTH);
        utama.add(tengah, BorderLayout.CENTER);
        setContentPane(utama);
    }

    private JButton buatTombol(String teks, String namaIkon) {
        JButton tombol = new JButton(teks);
        tombol.setFont(new Font("Arial", Font.BOLD, 12));
        tombol.setBackground(HIJAU);
        tombol.setForeground(PUTIH);
        tombol.setFocusPainted(false);
        tombol.setCursor(new Cursor(Cursor.HAND_CURSOR));

        URL lokasi = getClass().getResource("/resources/" + namaIkon);
        if (lokasi != null) {
            ImageIcon ikon = new ImageIcon(lokasi);
            Image gambar = ikon.getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH);
            tombol.setIcon(new ImageIcon(gambar));
        }
        return tombol;
    }

    private void tampilkanData() {
        modelTabel.setRowCount(0);
        List<Tanaman> daftar = tanamanDAO.getSemuaTanaman();
        for (Tanaman t : daftar) {
            modelTabel.addRow(new Object[]{
                t.getIdTanaman(),
                t.getNamaTanaman(),
                t.getDeskripsi()
            });
        }
    }

    private void simpanTanaman() {
        String nama = txtNama.getText().trim();
        String deskripsi = txtDeskripsi.getText().trim();

        if (nama.isEmpty() || deskripsi.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama dan deskripsi harus diisi!");
            return;
        }

        if (tanamanDAO.tambahTanaman(nama, deskripsi)) {
            JOptionPane.showMessageDialog(this, "Data tanaman berhasil disimpan!");
            resetForm();
            tampilkanData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan data tanaman!");
        }
    }

    private void ubahTanaman() {
        if (idTerpilih <= 0) {
            JOptionPane.showMessageDialog(this, "Pilih data tanaman terlebih dahulu!");
            return;
        }

        String nama = txtNama.getText().trim();
        String deskripsi = txtDeskripsi.getText().trim();

        if (nama.isEmpty() || deskripsi.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama dan deskripsi harus diisi!");
            return;
        }

        if (tanamanDAO.ubahTanaman(idTerpilih, nama, deskripsi)) {
            JOptionPane.showMessageDialog(this, "Data tanaman berhasil diubah!");
            resetForm();
            tampilkanData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal mengubah data tanaman!");
        }
    }

    private void hapusTanaman() {
        if (idTerpilih <= 0) {
            JOptionPane.showMessageDialog(this, "Pilih data tanaman terlebih dahulu!");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Apakah kamu yakin ingin menghapus tanaman ini?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            if (tanamanDAO.hapusTanaman(idTerpilih)) {
                JOptionPane.showMessageDialog(this, "Data tanaman berhasil dihapus!");
                resetForm();
                tampilkanData();
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Gagal menghapus data. Tanaman mungkin masih digunakan dalam aturan diagnosis."
                );
            }
        }
    }

    private void resetForm() {
        idTerpilih = 0;
        txtNama.setText("");
        txtDeskripsi.setText("");
        tabelTanaman.clearSelection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormKelolaTanaman().setVisible(true));
    }
}