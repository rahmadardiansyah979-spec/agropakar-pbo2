package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import model.Penyakit;

public class HasilDiagnosa extends JFrame {

    private static final Color BG_MAIN = new Color(242, 248, 237);
    private static final Color HEADER_DARK = new Color(20, 95, 50);
    private static final Color ACCENT_GREEN = new Color(35, 170, 70);
    private static final Color ACCENT_GREEN_HOVER = new Color(24, 130, 52);
    private static final Color BORDER_SOFT = new Color(195, 214, 200);
    private static final Color TEXT_DARK = new Color(30, 36, 32);
    private static final Color TEXT_MUTED = new Color(95, 108, 99);

    private final String namaTanaman;
    private final String kodePenyakit;
    private final String namaPenyakit;
    private final String deskripsi;
    private final String penyebab;
    private final String solusi;
    private final List<String> gejalaDipilih;
    private final String statusKecocokan;

    public HasilDiagnosa() {
        this(
                "Bayam",
                "P010",
                "Karat Putih & Layu Bayam",
                "Menyebabkan daun bayam layu, menguning, atau berbercak tidak normal.",
                "Patogen jamur/bakteri pada kondisi lembap dan drainase kurang baik.",
                "Perbaiki drainase, hindari penyiraman berlebih, dan cabut tanaman terserang berat.",
                Collections.singletonList("G001 - Daun menguning"),
                "Kecocokan Berdasarkan Gejala Terpilih"
        );
    }

    public HasilDiagnosa(String namaTanaman, Penyakit penyakit) {
        this(namaTanaman, penyakit, Collections.emptyList(), "Kecocokan Berdasarkan Aturan");
    }

    public HasilDiagnosa(String namaTanaman, Penyakit penyakit, List<String> gejalaDipilih) {
        this(namaTanaman, penyakit, gejalaDipilih, "Kecocokan Berdasarkan Gejala Terpilih");
    }

    public HasilDiagnosa(
            String namaTanaman,
            Penyakit penyakit,
            List<String> gejalaDipilih,
            String statusKecocokan
    ) {
        this(
                namaTanaman,
                penyakit != null ? penyakit.getKodePenyakit() : "-",
                penyakit != null ? penyakit.getNamaPenyakit() : "Tidak Diketahui",
                penyakit != null ? penyakit.getDeskripsi() : "Belum ada deskripsi penyakit.",
                penyakit != null ? penyakit.getPenyebab() : "Belum ada data penyebab.",
                penyakit != null ? penyakit.getSolusi() : "Belum ada data solusi pengendalian.",
                gejalaDipilih,
                statusKecocokan
        );
    }

    public HasilDiagnosa(
            String namaTanaman,
            String kodePenyakit,
            String namaPenyakit,
            String deskripsi,
            String penyebab,
            String solusi,
            List<String> gejalaDipilih,
            String statusKecocokan
    ) {
        this.namaTanaman = aman(namaTanaman, "-");
        this.kodePenyakit = aman(kodePenyakit, "-");
        this.namaPenyakit = aman(namaPenyakit, "Tidak Diketahui");
        this.deskripsi = aman(deskripsi, "Belum ada deskripsi penyakit.");
        this.penyebab = aman(penyebab, "Belum ada data penyebab.");
        this.solusi = aman(solusi, "Belum ada data solusi pengendalian.");
        this.gejalaDipilih = gejalaDipilih != null ? gejalaDipilih : Collections.emptyList();
        this.statusKecocokan = aman(statusKecocokan, "Kecocokan Berdasarkan Gejala Terpilih");

        siapkanJendela();
        siapkanKomponen();
    }

    private String aman(String nilai, String fallback) {
        return (nilai == null || nilai.trim().isEmpty()) ? fallback : nilai.trim();
    }

    private void siapkanJendela() {
        setTitle("Hasil Diagnosis Penyakit Tumbuhan");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(860, 650);
        setMinimumSize(new Dimension(740, 560));
        setLocationRelativeTo(null);
    }

    private void siapkanKomponen() {
        JPanel root = new JPanel(new BorderLayout(0, 12));
        root.setBackground(BG_MAIN);
        root.setBorder(new EmptyBorder(16, 20, 16, 20));

        // Header
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(HEADER_DARK);
        header.setBorder(new EmptyBorder(13, 18, 13, 18));

        JLabel lblJudul = new JLabel("HASIL DIAGNOSIS PENYAKIT TUMBUHAN");
        lblJudul.setFont(new Font("Arial", Font.BOLD, 18));
        lblJudul.setForeground(Color.WHITE);

        JLabel lblSub = new JLabel("Tanaman: " + namaTanaman + "  |  Kode Penyakit: " + kodePenyakit);
        lblSub.setFont(new Font("Arial", Font.PLAIN, 12));
        lblSub.setForeground(new Color(212, 238, 216));

        header.add(lblJudul);
        header.add(Box.createRigidArea(new Dimension(0, 4)));
        header.add(lblSub);

        // Konten tengah
        JPanel tengah = new JPanel(new BorderLayout(0, 10));
        tengah.setOpaque(false);

        JPanel ringkasanPanel = new JPanel(new GridLayout(1, 2, 12, 0));
        ringkasanPanel.setOpaque(false);

        JPanel kartuPenyakit = buatKartuPenyakit();

        String teksGejala = gejalaDipilih.isEmpty()
                ? "- Gejala tercatat sesuai aturan diagnosis -"
                : "• " + String.join("\n• ", gejalaDipilih);

        JPanel kartuGejala = buatKartuTeks(
                gejalaDipilih.isEmpty()
                        ? "Gejala yang Dipilih"
                        : "Gejala yang Dipilih (" + gejalaDipilih.size() + ")",
                teksGejala,
                92
        );

        ringkasanPanel.add(kartuPenyakit);
        ringkasanPanel.add(kartuGejala);

        JPanel detailPanel = new JPanel();
        detailPanel.setLayout(new BoxLayout(detailPanel, BoxLayout.Y_AXIS));
        detailPanel.setOpaque(false);

        detailPanel.add(buatKartuTeks("Deskripsi Penyakit", deskripsi, 56));
        detailPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        detailPanel.add(buatKartuTeks("Penyebab", penyebab, 56));
        detailPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        detailPanel.add(buatKartuTeks("Solusi & Pengendalian", solusi, 74));

        tengah.add(ringkasanPanel, BorderLayout.NORTH);
        tengah.add(detailPanel, BorderLayout.CENTER);

        // Tombol navigasi bawah
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        footer.setOpaque(false);

        JButton btnSimpan = buatTombolSekunder("Simpan Ringkasan (.txt)");
        btnSimpan.addActionListener(e -> simpanRingkasan());

        JButton btnMenuUtama = buatTombolSekunder("Menu Utama");
        btnMenuUtama.addActionListener(e -> {
            MenuUtama menu = new MenuUtama();
            menu.setLocationRelativeTo(null);
            menu.setVisible(true);
            dispose();
        });

        JButton btnDiagnosisUlang = buatTombolUtama("Diagnosis Ulang");
        btnDiagnosisUlang.addActionListener(e -> {
            FormDiagnosa form = new FormDiagnosa();
            form.setLocationRelativeTo(null);
            form.setVisible(true);
            dispose();
        });

        footer.add(btnSimpan);
        footer.add(btnMenuUtama);
        footer.add(btnDiagnosisUlang);

        root.add(header, BorderLayout.NORTH);
        root.add(tengah, BorderLayout.CENTER);
        root.add(footer, BorderLayout.SOUTH);

        setContentPane(root);
    }

    private JPanel buatKartuPenyakit() {
        JPanel kartu = new JPanel(new BorderLayout(0, 6));
        kartu.setBackground(Color.WHITE);
        kartu.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_SOFT, 1),
                new EmptyBorder(12, 14, 12, 14)
        ));

        JLabel lblJudul = new JLabel("Penyakit Terdiagnosis");
        lblJudul.setFont(new Font("Arial", Font.BOLD, 12));
        lblJudul.setForeground(TEXT_MUTED);

        JTextArea areaNilai = new JTextArea(namaPenyakit + " (" + kodePenyakit + ")");
        areaNilai.setFont(new Font("Arial", Font.BOLD, 15));
        areaNilai.setForeground(HEADER_DARK);
        areaNilai.setLineWrap(true);
        areaNilai.setWrapStyleWord(true);
        areaNilai.setEditable(false);
        areaNilai.setFocusable(false);
        areaNilai.setOpaque(false);
        areaNilai.setBorder(null);
        SwingUtilities.invokeLater(() -> areaNilai.setCaretPosition(0));

        JLabel lblStatus = new JLabel(statusKecocokan);
        lblStatus.setFont(new Font("Arial", Font.ITALIC, 11));
        lblStatus.setForeground(TEXT_MUTED);

        kartu.add(lblJudul, BorderLayout.NORTH);
        kartu.add(areaNilai, BorderLayout.CENTER);
        kartu.add(lblStatus, BorderLayout.SOUTH);
        return kartu;
    }

    private JPanel buatKartuTeks(String judul, String isi, int tinggiArea) {
        JPanel kartu = new JPanel(new BorderLayout(0, 4));
        kartu.setBackground(Color.WHITE);
        kartu.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_SOFT, 1),
                new EmptyBorder(10, 14, 10, 14)
        ));

        JLabel lblJudul = new JLabel(judul);
        lblJudul.setFont(new Font("Arial", Font.BOLD, 12));
        lblJudul.setForeground(TEXT_DARK);

        JTextArea area = new JTextArea(isi);
        area.setFont(new Font("Arial", Font.PLAIN, 12));
        area.setForeground(TEXT_DARK);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setEditable(false);
        area.setFocusable(false);
        area.setOpaque(false);
        area.setBorder(null);
        SwingUtilities.invokeLater(() -> area.setCaretPosition(0));

        JScrollPane scroll = new JScrollPane(area);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setPreferredSize(new Dimension(0, tinggiArea));

        kartu.add(lblJudul, BorderLayout.NORTH);
        kartu.add(scroll, BorderLayout.CENTER);
        return kartu;
    }

    private void simpanRingkasan() {
        JFileChooser chooser = new JFileChooser();
        String waktu = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        chooser.setSelectedFile(new File("hasil_diagnosis_" + waktu + ".txt"));

        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File fileTujuan = chooser.getSelectedFile();
        StringBuilder sb = new StringBuilder();
        sb.append("=== HASIL DIAGNOSIS PENYAKIT TUMBUHAN ===\n");
        sb.append("Tanaman             : ").append(namaTanaman).append("\n");
        sb.append("Penyakit Terdiagnosis : ").append(namaPenyakit).append(" (").append(kodePenyakit).append(")\n");
        sb.append("Status Kecocokan    : ").append(statusKecocokan).append("\n\n");
        sb.append("Gejala yang Dipilih:\n");
        if (gejalaDipilih.isEmpty()) {
            sb.append("- Tidak tercatat -\n");
        } else {
            for (String g : gejalaDipilih) {
                sb.append("- ").append(g).append("\n");
            }
        }
        sb.append("\nDeskripsi Penyakit:\n").append(deskripsi).append("\n");
        sb.append("\nPenyebab:\n").append(penyebab).append("\n");
        sb.append("\nSolusi & Pengendalian:\n").append(solusi).append("\n");

        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(fileTujuan), StandardCharsets.UTF_8))) {
            writer.write(sb.toString());
            JOptionPane.showMessageDialog(
                    this,
                    "Ringkasan berhasil disimpan ke:\n" + fileTujuan.getAbsolutePath(),
                    "Berhasil",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Gagal menyimpan file: " + ex.getMessage(),
                    "Kesalahan",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private JButton buatTombolUtama(String teks) {
        JButton btn = new JButton(teks);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setForeground(Color.WHITE);
        btn.setBackground(ACCENT_GREEN);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(8, 16, 8, 16));
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(ACCENT_GREEN_HOVER);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(ACCENT_GREEN);
            }
        });
        return btn;
    }

    private JButton buatTombolSekunder(String teks) {
        JButton btn = new JButton(teks);
        btn.setFont(new Font("Arial", Font.PLAIN, 12));
        btn.setForeground(TEXT_DARK);
        btn.setBackground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_SOFT, 1),
                new EmptyBorder(7, 14, 7, 14)
        ));
        return btn;
    }

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> new HasilDiagnosa().setVisible(true));
    }
}