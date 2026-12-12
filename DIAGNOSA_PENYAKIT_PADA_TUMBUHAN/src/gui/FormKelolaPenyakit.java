package gui;

import database.PenyakitDAO;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.RenderingHints;
import java.net.URL;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import model.Penyakit;

public class FormKelolaPenyakit extends JFrame {

    private static final Color HIJAU_TUA = new Color(27, 94, 32);
    private static final Color HIJAU = new Color(46, 125, 50);
    private static final Color KREM = new Color(245, 248, 243);
    private static final Color PUTIH = Color.WHITE;

    private final PenyakitDAO dao = new PenyakitDAO();
    private int idTerpilih = 0;

    private JTextField txtKode;
    private JTextField txtNama;
    private JTextArea txtPenyebab;
    private JTextArea txtSolusi;
    private JTextArea txtDeskripsi;
    private JTable tabel;
    private DefaultTableModel model;

    public FormKelolaPenyakit() {
        setTitle("Kelola Data Penyakit");
        setMinimumSize(new Dimension(860, 660));
        setSize(940, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        BackgroundPanel utama = new BackgroundPanel();
        utama.setLayout(new BorderLayout(0, 10));
        utama.setBorder(new EmptyBorder(12, 14, 12, 14));

        HeaderPanel header = new HeaderPanel();
        header.setLayout(new BorderLayout());
        header.setPreferredSize(new Dimension(0, 72));
        header.setBorder(new EmptyBorder(10, 16, 10, 16));

        JPanel teksHeader = new JPanel();
        teksHeader.setLayout(new BoxLayout(teksHeader, BoxLayout.Y_AXIS));
        teksHeader.setOpaque(false);

        JLabel judul = new JLabel("KELOLA DATA PENYAKIT");
        judul.setFont(new Font("Arial", Font.BOLD, 18));
        judul.setForeground(PUTIH);

        JLabel subJudul = new JLabel("Sistem Pakar Diagnosis Penyakit pada Tumbuhan");
        subJudul.setFont(new Font("Arial", Font.PLAIN, 12));
        subJudul.setForeground(new Color(220, 237, 222));

        teksHeader.add(judul);
        teksHeader.add(Box.createVerticalStrut(3));
        teksHeader.add(subJudul);

        JLabel gambarDaun = new JLabel();
        ImageIcon ikonDaun = buatIkon("daun.png", 36, 36);
        if (ikonDaun != null) {
            gambarDaun.setIcon(ikonDaun);
        }

        header.add(teksHeader, BorderLayout.WEST);
        header.add(gambarDaun, BorderLayout.EAST);

        JPanel panelForm = new JPanel(new BorderLayout(0, 8));
        panelForm.setOpaque(false);

        JPanel bagianAtas = new JPanel(new GridLayout(1, 2, 10, 0));
        bagianAtas.setOpaque(false);

        txtKode = buatTextField();
        txtNama = buatTextField();
        bagianAtas.add(buatField("Kode Penyakit", txtKode));
        bagianAtas.add(buatField("Nama Penyakit", txtNama));

        txtPenyebab = buatTextArea();
        txtSolusi = buatTextArea();
        txtDeskripsi = buatTextArea();

        JPanel bagianDeskripsi = new JPanel(new GridLayout(1, 3, 10, 0));
        bagianDeskripsi.setOpaque(false);
        bagianDeskripsi.add(buatFieldArea("Penyebab", txtPenyebab));
        bagianDeskripsi.add(buatFieldArea("Solusi", txtSolusi));
        bagianDeskripsi.add(buatFieldArea("Deskripsi", txtDeskripsi));

        JPanel isiForm = new JPanel(new BorderLayout(0, 8));
        isiForm.setBackground(PUTIH);
        isiForm.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(HIJAU, 1),
                new EmptyBorder(10, 12, 10, 12)
        ));

        JLabel labelForm = buatLabel("INFORMASI PENYAKIT");
        isiForm.add(labelForm, BorderLayout.NORTH);

        JPanel kotakInput = new JPanel(new BorderLayout(0, 8));
        kotakInput.setOpaque(false);
        kotakInput.add(bagianAtas, BorderLayout.NORTH);
        kotakInput.add(bagianDeskripsi, BorderLayout.CENTER);
        isiForm.add(kotakInput, BorderLayout.CENTER);

        JPanel panelTombol = new JPanel(new BorderLayout());
        panelTombol.setOpaque(false);

        JPanel tombolKiri = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 2));
        tombolKiri.setOpaque(false);

        JButton btnKembali = buatTombol("Kembali", null, new Color(75, 85, 99));
        btnKembali.addActionListener(e -> {
            MenuUtama menu = new MenuUtama();
            menu.setLocationRelativeTo(null);
            menu.setVisible(true);
            dispose();
        });
        tombolKiri.add(btnKembali);

        JPanel tombolKanan = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 2));
        tombolKanan.setOpaque(false);

        JButton btnSimpan = buatTombol("Simpan", "simpan.png", HIJAU);
        JButton btnUbah = buatTombol("Ubah", "ubah.png", HIJAU);
        JButton btnHapus = buatTombol("Hapus", "hapus.png", new Color(183, 28, 28));
        JButton btnReset = buatTombol("Reset", "restart.png", new Color(85, 107, 47));

        btnSimpan.addActionListener(e -> simpanData());
        btnUbah.addActionListener(e -> ubahData());
        btnHapus.addActionListener(e -> hapusData());
        btnReset.addActionListener(e -> resetForm());

        tombolKanan.add(btnSimpan);
        tombolKanan.add(btnUbah);
        tombolKanan.add(btnHapus);
        tombolKanan.add(btnReset);

        panelTombol.add(tombolKiri, BorderLayout.WEST);
        panelTombol.add(tombolKanan, BorderLayout.EAST);

        panelForm.add(isiForm, BorderLayout.CENTER);
        panelForm.add(panelTombol, BorderLayout.SOUTH);

        JPanel panelTabel = new JPanel(new BorderLayout(0, 6));
        panelTabel.setOpaque(false);

        JLabel labelTabel = buatLabel("DAFTAR DATA PENYAKIT");
        String[] kolom = {"ID", "Kode", "Nama Penyakit", "Penyebab", "Solusi", "Deskripsi"};
        model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabel = new JTable(model);
        tabel.setRowHeight(26);
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.setGridColor(new Color(220, 220, 220));
        tabel.setSelectionBackground(new Color(200, 230, 201));
        tabel.setSelectionForeground(Color.BLACK);
        tabel.setFillsViewportHeight(true);
        tabel.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JTableHeader headerTabel = tabel.getTableHeader();
        headerTabel.setPreferredSize(new Dimension(0, 28));
        tabel.getColumnModel().getColumn(0).setPreferredWidth(45);
        tabel.getColumnModel().getColumn(1).setPreferredWidth(80);
        tabel.getColumnModel().getColumn(2).setPreferredWidth(150);

        tabel.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int baris = tabel.getSelectedRow();
                if (baris >= 0) {
                    idTerpilih = Integer.parseInt(model.getValueAt(baris, 0).toString());
                    txtKode.setText(isiTeks(model.getValueAt(baris, 1)));
                    txtNama.setText(isiTeks(model.getValueAt(baris, 2)));
                    txtPenyebab.setText(isiTeks(model.getValueAt(baris, 3)));
                    txtSolusi.setText(isiTeks(model.getValueAt(baris, 4)));
                    txtDeskripsi.setText(isiTeks(model.getValueAt(baris, 5)));
                } else {
                    idTerpilih = 0;
                }
            }
        });

        JScrollPane scrollTabel = new JScrollPane(tabel);
        scrollTabel.setBorder(BorderFactory.createLineBorder(HIJAU));

        panelTabel.add(labelTabel, BorderLayout.NORTH);
        panelTabel.add(scrollTabel, BorderLayout.CENTER);

        JPanel konten = new JPanel(new BorderLayout(0, 10));
        konten.setOpaque(false);
        konten.add(panelForm, BorderLayout.NORTH);
        konten.add(panelTabel, BorderLayout.CENTER);

        utama.add(header, BorderLayout.NORTH);
        utama.add(konten, BorderLayout.CENTER);

        setContentPane(utama);
        muatTabel();
    }

    private JLabel buatLabel(String teks) {
        JLabel label = new JLabel(teks);
        label.setFont(new Font("Arial", Font.BOLD, 12));
        label.setForeground(HIJAU_TUA);
        return label;
    }

    private JTextField buatTextField() {
        JTextField field = new JTextField();
        field.setFont(new Font("Arial", Font.PLAIN, 13));
        return field;
    }

    private JTextArea buatTextArea() {
        JTextArea area = new JTextArea(3, 18);
        area.setFont(new Font("Arial", Font.PLAIN, 12));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        return area;
    }

    private JPanel buatField(String judulField, JComponent komponen) {
        JPanel panel = new JPanel(new BorderLayout(0, 4));
        panel.setOpaque(false);
        JLabel label = new JLabel(judulField);
        label.setFont(new Font("Arial", Font.BOLD, 12));
        panel.add(label, BorderLayout.NORTH);
        panel.add(komponen, BorderLayout.CENTER);
        return panel;
    }

    private JPanel buatFieldArea(String judulArea, JTextArea area) {
        JPanel panel = new JPanel(new BorderLayout(0, 4));
        panel.setOpaque(false);
        JLabel label = new JLabel(judulArea);
        label.setFont(new Font("Arial", Font.BOLD, 12));
        JScrollPane scroll = new JScrollPane(area);
        panel.add(label, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    private JButton buatTombol(String teks, String namaGambar, Color warna) {
        JButton tombol = new JButton(teks);
        tombol.setFont(new Font("Arial", Font.BOLD, 12));
        tombol.setBackground(warna);
        tombol.setForeground(PUTIH);
        tombol.setFocusPainted(false);
        tombol.setBorderPainted(true);
        tombol.setCursor(new Cursor(Cursor.HAND_CURSOR));
        tombol.setIconTextGap(6);
        tombol.setHorizontalTextPosition(SwingConstants.RIGHT);

        if (namaGambar != null && !namaGambar.isBlank()) {
            ImageIcon ikon = buatIkon(namaGambar, 16, 16);
            if (ikon != null) {
                tombol.setIcon(ikon);
            }
        }
        return tombol;
    }

    private ImageIcon buatIkon(String namaFile, int lebar, int tinggi) {
        URL lokasi = getClass().getResource("/resources/" + namaFile);
        if (lokasi == null) {
            System.out.println("Gambar tidak ditemukan: /resources/" + namaFile);
            return null;
        }
        ImageIcon ikon = new ImageIcon(lokasi);
        Image gambar = ikon.getImage().getScaledInstance(lebar, tinggi, Image.SCALE_SMOOTH);
        return new ImageIcon(gambar);
    }

    private String isiTeks(Object nilai) {
        return nilai != null ? nilai.toString() : "";
    }

    private boolean validasiForm() {
        return !txtKode.getText().trim().isEmpty()
                && !txtNama.getText().trim().isEmpty()
                && !txtPenyebab.getText().trim().isEmpty()
                && !txtSolusi.getText().trim().isEmpty()
                && !txtDeskripsi.getText().trim().isEmpty();
    }

    private void muatTabel() {
        model.setRowCount(0);
        List<Penyakit> daftar = dao.getSemuaPenyakit();
        if (daftar == null) {
            return;
        }
        for (Penyakit p : daftar) {
            model.addRow(new Object[]{
                p.getIdPenyakit(),
                p.getKodePenyakit(),
                p.getNamaPenyakit(),
                p.getPenyebab(),
                p.getSolusi(),
                p.getDeskripsi()
            });
        }
    }

    private void simpanData() {
        if (!validasiForm()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Semua kolom harus diisi.",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        boolean berhasil = dao.tambahPenyakit(
                txtKode.getText().trim(),
                txtNama.getText().trim(),
                txtPenyebab.getText().trim(),
                txtSolusi.getText().trim(),
                txtDeskripsi.getText().trim()
        );

        if (berhasil) {
            JOptionPane.showMessageDialog(this, "Data penyakit berhasil disimpan.");
            resetForm();
            muatTabel();
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Gagal menyimpan data. Periksa kode penyakit atau koneksi database.",
                    "Kesalahan",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void ubahData() {
        if (idTerpilih <= 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Pilih data yang ingin diubah terlebih dahulu.",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (!validasiForm()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Semua kolom harus diisi.",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        boolean berhasil = dao.ubahPenyakit(
                idTerpilih,
                txtKode.getText().trim(),
                txtNama.getText().trim(),
                txtPenyebab.getText().trim(),
                txtSolusi.getText().trim(),
                txtDeskripsi.getText().trim()
        );

        if (berhasil) {
            JOptionPane.showMessageDialog(this, "Data penyakit berhasil diubah.");
            resetForm();
            muatTabel();
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Gagal mengubah data penyakit.",
                    "Kesalahan",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void hapusData() {
        if (idTerpilih <= 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Pilih data yang ingin dihapus.",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Apakah kamu yakin ingin menghapus data ini?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            boolean berhasil = dao.hapusPenyakit(idTerpilih);
            if (berhasil) {
                JOptionPane.showMessageDialog(this, "Data penyakit berhasil dihapus.");
                resetForm();
                muatTabel();
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Data gagal dihapus. Penyakit mungkin masih digunakan oleh aturan diagnosis.",
                        "Kesalahan",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    private void resetForm() {
        idTerpilih = 0;
        txtKode.setText("");
        txtNama.setText("");
        txtPenyebab.setText("");
        txtSolusi.setText("");
        txtDeskripsi.setText("");
        tabel.clearSelection();
    }

    private class BackgroundPanel extends JPanel {
        private final Image gambar;

        BackgroundPanel() {
            setBackground(KREM);
            URL lokasi = getClass().getResource("/resources/background_kelola.png");
            if (lokasi != null) {
                this.gambar = new ImageIcon(lokasi).getImage();
            } else {
                this.gambar = null;
                System.out.println("background_kelola.png tidak ditemukan.");
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (gambar != null) {
                g.drawImage(gambar, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }

    private class HeaderPanel extends JPanel {
        private final Image gambarHeader;

        HeaderPanel() {
            URL lokasi = getClass().getResource("/resources/header_tumbuhan.png");
            this.gambarHeader = (lokasi != null) ? new ImageIcon(lokasi).getImage() : null;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(HIJAU_TUA);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);

            if (gambarHeader != null) {
                g2.drawImage(gambarHeader, getWidth() - 120, 0, 120, getHeight(), this);
            } else {
                gambarDaun(g2, getWidth() - 65, 16, 22, 34);
            }
            g2.dispose();
        }

        private void gambarDaun(Graphics2D g2, int x, int y, int lebar, int tinggi) {
            g2.rotate(Math.toRadians(22), x + lebar / 2.0, y + tinggi / 2.0);
            g2.setColor(new Color(129, 199, 132, 160));
            g2.fillOval(x, y, lebar, tinggi);
            g2.setColor(new Color(200, 230, 201, 180));
            g2.drawLine(x + lebar / 2, y + 4, x + lebar / 2, y + tinggi - 4);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormKelolaPenyakit().setVisible(true));
    }
}