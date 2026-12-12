package gui;

import database.AturanDAO;
import database.GejalaDAO;
import database.TanamanDAO;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import model.Aturan;
import model.Gejala;
import model.Penyakit;
import model.Tanaman;
import pakar.MesinInferensi;

public class FormDiagnosa extends JFrame {

    private static final Color BG_MAIN = new Color(242, 248, 237);
    private static final Color HEADER_DARK = new Color(20, 95, 50);
    private static final Color ACCENT_GREEN = new Color(35, 170, 70);
    private static final Color ACCENT_GREEN_HOVER = new Color(24, 130, 52);
    private static final Color BORDER_SOFT = new Color(195, 214, 200);
    private static final Color BORDER_SELECTED = new Color(25, 145, 62);
    private static final Color CARD_SELECTED_BG = new Color(232, 247, 236);
    private static final Color TEXT_DARK = new Color(30, 36, 32);
    private static final Color TEXT_MUTED = new Color(95, 108, 99);

    private static final int IMG_WIDTH = 190;
    private static final int IMG_HEIGHT = 115;

    private final TanamanDAO tanamanDAO = new TanamanDAO();
    private final GejalaDAO gejalaDAO = new GejalaDAO();
    private final AturanDAO aturanDAO = new AturanDAO();
    private final MesinInferensi mesinInferensi = new MesinInferensi();

    private List<Tanaman> daftarTanaman = new ArrayList<>();
    private List<Gejala> daftarGejala = new ArrayList<>();
    private final Map<Gejala, JCheckBox> checkboxMap = new LinkedHashMap<>();
    private final Map<Gejala, JPanel> kartuMap = new LinkedHashMap<>();
    private final List<JButton> tombolTanamanList = new ArrayList<>();

    private Tanaman tanamanTerpilih;
    private JLabel lblStatusTanaman;
    private JLabel lblJumlahDipilih;

    public FormDiagnosa() {
        siapkanJendela();
        muatDataMaster();
        siapkanKomponen();
        perbaruiStatusTanaman();
        perbaruiJumlahGejala();
    }

    private void siapkanJendela() {
        setTitle("Form Diagnosis Penyakit Tumbuhan");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(960, 720);
        setMinimumSize(new Dimension(780, 580));
        setLocationRelativeTo(null);
    }

    private void muatDataMaster() {
        daftarTanaman = tanamanDAO.getSemuaTanaman();
        daftarGejala = gejalaDAO.getSemuaGejala();
    }

    private void siapkanKomponen() {
        JPanel root = new JPanel(new BorderLayout(0, 14));
        root.setBackground(BG_MAIN);
        root.setBorder(new EmptyBorder(18, 22, 18, 22));

        // Header
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(HEADER_DARK);
        header.setBorder(new EmptyBorder(14, 18, 14, 18));

        JLabel lblJudul = new JLabel("FORM DIAGNOSIS PENYAKIT TUMBUHAN");
        lblJudul.setFont(new Font("Arial", Font.BOLD, 18));
        lblJudul.setForeground(Color.WHITE);

        JLabel lblSub = new JLabel("Tulis nama tanaman lalu scroll dan pilih gambar gejala yang mirip dengan kondisi tanaman");
        lblSub.setFont(new Font("Arial", Font.PLAIN, 12));
        lblSub.setForeground(new Color(212, 238, 216));

        header.add(lblJudul);
        header.add(Box.createRigidArea(new Dimension(0, 4)));
        header.add(lblSub);

        // Bagian atas: Pilihan nama tanaman yang akan didiagnosis (klik langsung)
        JPanel panelTanaman = new JPanel();
        panelTanaman.setLayout(new BoxLayout(panelTanaman, BoxLayout.Y_AXIS));
        panelTanaman.setBackground(Color.WHITE);
        panelTanaman.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_SOFT, 1),
                new EmptyBorder(12, 14, 12, 14)
        ));

        JPanel barisJudulTanaman = new JPanel(new BorderLayout());
        barisJudulTanaman.setOpaque(false);
        barisJudulTanaman.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblPromptTanaman = new JLabel("Pilih nama tanaman yang akan didiagnosis:");
        lblPromptTanaman.setFont(new Font("Arial", Font.BOLD, 13));
        lblPromptTanaman.setForeground(TEXT_DARK);

        lblStatusTanaman = new JLabel("Wajib dipilih");
        lblStatusTanaman.setFont(new Font("Arial", Font.BOLD, 12));
        lblStatusTanaman.setForeground(TEXT_MUTED);

        barisJudulTanaman.add(lblPromptTanaman, BorderLayout.WEST);
        barisJudulTanaman.add(lblStatusTanaman, BorderLayout.EAST);

        JPanel panelPilihanTanaman = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        panelPilihanTanaman.setOpaque(false);
        panelPilihanTanaman.setAlignmentX(Component.LEFT_ALIGNMENT);

        tombolTanamanList.clear();
        if (daftarTanaman == null || daftarTanaman.isEmpty()) {
            JLabel kosongTanaman = new JLabel("Belum ada data tanaman di database.");
            kosongTanaman.setFont(new Font("Arial", Font.PLAIN, 12));
            kosongTanaman.setForeground(TEXT_MUTED);
            panelPilihanTanaman.add(kosongTanaman);
        } else {
            for (Tanaman t : daftarTanaman) {
                JButton btnTanaman = new JButton(t.getNamaTanaman());
                btnTanaman.setFont(new Font("Arial", Font.BOLD, 12));
                btnTanaman.setFocusPainted(false);
                btnTanaman.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                btnTanaman.addActionListener(e -> pilihTanaman(t, btnTanaman));
                tombolTanamanList.add(btnTanaman);
                panelPilihanTanaman.add(btnTanaman);
            }
        }
        perbaruiTampilanTombolTanaman(null);

        panelTanaman.add(barisJudulTanaman);
        panelTanaman.add(Box.createRigidArea(new Dimension(0, 6)));
        panelTanaman.add(panelPilihanTanaman);

        // Bagian tengah: Daftar kartu gejala bergambar (scroll ke bawah)
        JPanel panelGejalaWrapper = new JPanel(new BorderLayout(0, 8));
        panelGejalaWrapper.setOpaque(false);

        JPanel infoGejala = new JPanel(new BorderLayout());
        infoGejala.setOpaque(false);

        JLabel lblJudulGejala = new JLabel("Scroll ke bawah lalu pilih gambar gejala yang terlihat pada tanaman:");
        lblJudulGejala.setFont(new Font("Arial", Font.BOLD, 13));
        lblJudulGejala.setForeground(TEXT_DARK);

        lblJumlahDipilih = new JLabel("0 gejala dipilih");
        lblJumlahDipilih.setFont(new Font("Arial", Font.BOLD, 12));
        lblJumlahDipilih.setForeground(HEADER_DARK);

        infoGejala.add(lblJudulGejala, BorderLayout.WEST);
        infoGejala.add(lblJumlahDipilih, BorderLayout.EAST);

        JPanel gridGejala = new JPanel(new GridLayout(0, 3, 12, 12));
        gridGejala.setBackground(BG_MAIN);

        if (daftarGejala.isEmpty()) {
            JLabel kosong = new JLabel("Belum ada data gejala di database.");
            kosong.setFont(new Font("Arial", Font.PLAIN, 13));
            kosong.setForeground(TEXT_MUTED);
            gridGejala.add(kosong);
        } else {
            for (Gejala gejala : daftarGejala) {
                JPanel kartu = buatKartuGejala(gejala);
                kartuMap.put(gejala, kartu);
                gridGejala.add(kartu);
            }
        }

        JScrollPane scrollGejala = new JScrollPane(gridGejala);
        scrollGejala.setBorder(BorderFactory.createLineBorder(BORDER_SOFT, 1));
        scrollGejala.getVerticalScrollBar().setUnitIncrement(18);

        panelGejalaWrapper.add(infoGejala, BorderLayout.NORTH);
        panelGejalaWrapper.add(scrollGejala, BorderLayout.CENTER);

        JPanel tengah = new JPanel(new BorderLayout(0, 12));
        tengah.setOpaque(false);
        tengah.add(panelTanaman, BorderLayout.NORTH);
        tengah.add(panelGejalaWrapper, BorderLayout.CENTER);

        // Footer tombol aksi
        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);

        JPanel tombolKiri = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        tombolKiri.setOpaque(false);

        JButton btnKembali = buatTombolSekunder("Kembali");
        btnKembali.addActionListener(e -> {
            MenuUtama menu = new MenuUtama();
            menu.setLocationRelativeTo(null);
            menu.setVisible(true);
            dispose();
        });
        tombolKiri.add(btnKembali);

        JPanel tombolKanan = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        tombolKanan.setOpaque(false);

        JButton btnReset = buatTombolSekunder("RESET PILIHAN");
        btnReset.addActionListener(e -> resetPilihan());

        JButton btnMulai = buatTombolUtama("MULAI DIAGNOSIS");
        btnMulai.addActionListener(e -> prosesDiagnosis());

        tombolKanan.add(btnReset);
        tombolKanan.add(btnMulai);

        footer.add(tombolKiri, BorderLayout.WEST);
        footer.add(tombolKanan, BorderLayout.EAST);

        root.add(header, BorderLayout.NORTH);
        root.add(tengah, BorderLayout.CENTER);
        root.add(footer, BorderLayout.SOUTH);

        setContentPane(root);
    }

    private void pilihTanaman(Tanaman tanaman, JButton tombolDipilih) {
        this.tanamanTerpilih = tanaman;
        perbaruiTampilanTombolTanaman(tombolDipilih);
        perbaruiStatusTanaman();
    }

    private void perbaruiTampilanTombolTanaman(JButton aktif) {
        for (JButton btn : tombolTanamanList) {
            boolean isAktif = (btn == aktif && tanamanTerpilih != null);
            btn.setBackground(isAktif ? HEADER_DARK : new Color(238, 246, 239));
            btn.setForeground(isAktif ? Color.WHITE : TEXT_DARK);
            btn.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(isAktif ? HEADER_DARK : BORDER_SOFT, 1),
                    new EmptyBorder(6, 12, 6, 12)
            ));
        }
    }

    private JPanel buatKartuGejala(Gejala gejala) {
        JPanel kartu = new JPanel();
        kartu.setLayout(new BoxLayout(kartu, BoxLayout.Y_AXIS));
        kartu.setBackground(Color.WHITE);
        kartu.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        kartu.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_SOFT, 1),
                new EmptyBorder(10, 10, 10, 10)
        ));

        JCheckBox cb = new JCheckBox();
        cb.setOpaque(false);
        cb.setFocusPainted(false);
        cb.setFont(new Font("Arial", Font.BOLD, 12));
        cb.setForeground(TEXT_DARK);
        cb.setText("<html><body style='width:140px'>" + gejala.getNamaGejala() + "</body></html>");
        cb.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblKode = new JLabel(gejala.getKodeGejala() != null ? gejala.getKodeGejala() : "-");
        lblKode.setFont(new Font("Arial", Font.PLAIN, 11));
        lblKode.setForeground(TEXT_MUTED);
        lblKode.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblGambar = new JLabel();
        lblGambar.setHorizontalAlignment(SwingConstants.CENTER);
        lblGambar.setVerticalAlignment(SwingConstants.CENTER);
        lblGambar.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblGambar.setPreferredSize(new Dimension(IMG_WIDTH, IMG_HEIGHT));
        lblGambar.setMinimumSize(new Dimension(IMG_WIDTH, IMG_HEIGHT));
        lblGambar.setMaximumSize(new Dimension(Integer.MAX_VALUE, IMG_HEIGHT));
        lblGambar.setOpaque(true);
        lblGambar.setBackground(new Color(246, 249, 246));
        lblGambar.setBorder(BorderFactory.createLineBorder(BORDER_SOFT, 1));

        String kodeTampil = gejala.getKodeGejala() != null ? gejala.getKodeGejala().trim().toUpperCase(Locale.ROOT) : "";
        ImageIcon icon = muatIconGejala(kodeTampil);
        if (icon != null) {
            lblGambar.setIcon(icon);
        } else {
            lblGambar.setText("<html><center>Gambar belum ada<br>(" + kodeTampil + ".jpg)</center></html>");
            lblGambar.setFont(new Font("Arial", Font.PLAIN, 11));
            lblGambar.setForeground(TEXT_MUTED);
        }

        cb.addActionListener(e -> {
            perbaruiTampilanKartu(kartu, cb.isSelected());
            perbaruiJumlahGejala();
        });

        MouseAdapter toggleClick = new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                cb.setSelected(!cb.isSelected());
                perbaruiTampilanKartu(kartu, cb.isSelected());
                perbaruiJumlahGejala();
            }
        };

        kartu.addMouseListener(toggleClick);
        lblGambar.addMouseListener(toggleClick);
        lblKode.addMouseListener(toggleClick);

        kartu.add(cb);
        kartu.add(Box.createRigidArea(new Dimension(0, 2)));
        kartu.add(lblKode);
        kartu.add(Box.createRigidArea(new Dimension(0, 8)));
        kartu.add(lblGambar);

        checkboxMap.put(gejala, cb);
        return kartu;
    }

    private ImageIcon muatIconGejala(String kodeGejala) {
        if (kodeGejala == null || kodeGejala.isBlank()) {
            return null;
        }
        String kode = kodeGejala.trim().toUpperCase(Locale.ROOT);
        String[] kandidatPath = {
            "/resources/gejala/" + kode + ".jpg",
            "/resources/" + kode + ".jpg",
            "/resources/gejala/" + kode + ".png",
            "/resources/" + kode + ".png",
            "/resources/gejala/" + kode + ".jpeg",
            "/resources/" + kode + ".jpeg"
        };

        for (String path : kandidatPath) {
            URL url = getClass().getResource(path);
            if (url != null) {
                ImageIcon icon = buatIconDariUrl(url);
                if (icon != null) {
                    return icon;
                }
            }
        }
        return null;
    }

    private ImageIcon buatIconDariUrl(URL url) {
        int targetW = IMG_WIDTH - 4;
        int targetH = IMG_HEIGHT - 4;

        try {
            BufferedImage img = ImageIO.read(url);
            if (img != null && img.getWidth() > 0 && img.getHeight() > 0) {
                Image scaled = img.getScaledInstance(targetW, targetH, Image.SCALE_SMOOTH);
                return new ImageIcon(scaled);
            }
        } catch (IOException ignored) {
        }

        ImageIcon raw = new ImageIcon(url);
        if (raw.getIconWidth() > 0 && raw.getIconHeight() > 0) {
            Image scaled = raw.getImage().getScaledInstance(targetW, targetH, Image.SCALE_SMOOTH);
            return new ImageIcon(scaled);
        }
        return null;
    }

    private void perbaruiTampilanKartu(JPanel kartu, boolean terpilih) {
        if (kartu == null) {
            return;
        }
        kartu.setBackground(terpilih ? CARD_SELECTED_BG : Color.WHITE);
        kartu.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(terpilih ? BORDER_SELECTED : BORDER_SOFT, terpilih ? 2 : 1),
                new EmptyBorder(10, 10, 10, 10)
        ));
    }

    private void perbaruiStatusTanaman() {
        if (tanamanTerpilih == null) {
            lblStatusTanaman.setText("Wajib dipilih");
            lblStatusTanaman.setForeground(TEXT_MUTED);
        } else {
            lblStatusTanaman.setText("Terpilih: " + tanamanTerpilih.getNamaTanaman());
            lblStatusTanaman.setForeground(HEADER_DARK);
        }
    }

    private void perbaruiJumlahGejala() {
        int jumlah = 0;
        for (JCheckBox cb : checkboxMap.values()) {
            if (cb.isSelected()) {
                jumlah++;
            }
        }
        lblJumlahDipilih.setText(jumlah + " gejala dipilih");
    }

    private void resetPilihan() {
        this.tanamanTerpilih = null;
        perbaruiTampilanTombolTanaman(null);
        for (Map.Entry<Gejala, JCheckBox> entry : checkboxMap.entrySet()) {
            JCheckBox cb = entry.getValue();
            cb.setSelected(false);
            perbaruiTampilanKartu(kartuMap.get(entry.getKey()), false);
        }
        perbaruiStatusTanaman();
        perbaruiJumlahGejala();
    }

    private Penyakit cariPenyakitTerbaik(List<Gejala> gejalaDipilih, List<Aturan> daftarAturan) {
        if (gejalaDipilih == null || gejalaDipilih.isEmpty() || daftarAturan == null || daftarAturan.isEmpty()) {
            return null;
        }

        List<Integer> idDipilih = new ArrayList<>();
        List<String> kodeDipilih = new ArrayList<>();
        for (Gejala g : gejalaDipilih) {
            idDipilih.add(g.getIdGejala());
            if (g.getKodeGejala() != null) {
                kodeDipilih.add(g.getKodeGejala().trim().toUpperCase(Locale.ROOT));
            }
        }

        Aturan terbaik = null;
        int skorTertinggi = 0;

        for (Aturan aturan : daftarAturan) {
            if (aturan == null || aturan.getPenyakit() == null || aturan.getDaftarGejala() == null) {
                continue;
            }
            int cocok = 0;
            for (Gejala syarat : aturan.getDaftarGejala()) {
                boolean samaId = syarat.getIdGejala() > 0 && idDipilih.contains(syarat.getIdGejala());
                boolean samaKode = syarat.getKodeGejala() != null
                        && kodeDipilih.contains(syarat.getKodeGejala().trim().toUpperCase(Locale.ROOT));
                if (samaId || samaKode) {
                    cocok++;
                }
            }
            if (cocok > skorTertinggi) {
                skorTertinggi = cocok;
                terbaik = aturan;
            }
        }

        return (skorTertinggi > 0 && terbaik != null) ? terbaik.getPenyakit() : null;
    }

    private Penyakit buatPenyakitPenangananUmum(String namaTanaman, List<Gejala> gejalaDipilih) {
        StringBuilder ringkasGejala = new StringBuilder();
        for (int i = 0; i < gejalaDipilih.size(); i++) {
            if (i > 0) {
                ringkasGejala.append(", ");
            }
            ringkasGejala.append(gejalaDipilih.get(i).getNamaGejala());
        }

        String namaPenyakit = "Gangguan / Gejala Majemuk pada " + namaTanaman;
        String deskripsi = "Terdeteksi kombinasi gejala (" + ringkasGejala
                + ") pada tanaman " + namaTanaman
                + " yang belum terpetakan secara spesifik ke satu aturan tunggal di basis data.";
        String penyebab = "Kemungkinan kombinasi infeksi patogen (jamur, bakteri, atau virus), serangan hama, atau kondisi lingkungan/nutrisi yang kurang sesuai.";
        String solusi = "1. Pisahkan atau pangkas bagian tanaman yang bergejala berat agar tidak menular.\n"
                + "2. Perbaiki drainase, sirkulasi udara, dan sanitasi area sekitar tanaman.\n"
                + "3. Amati perkembangan gejala lanjutan serta sesuaikan pengendalian hama/patogen dengan anjuran penyuluh pertanian setempat.";

        return new Penyakit(0, "UMUM", namaPenyakit, penyebab, solusi, deskripsi);
    }

    private void prosesDiagnosis() {
        if (tanamanTerpilih == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Silakan pilih salah satu nama tanaman terlebih dahulu.",
                    "Tanaman Belum Dipilih",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        List<Gejala> gejalaDipilih = new ArrayList<>();
        List<String> labelGejalaDipilih = new ArrayList<>();
        for (Gejala g : daftarGejala) {
            JCheckBox cb = checkboxMap.get(g);
            if (cb != null && cb.isSelected()) {
                gejalaDipilih.add(g);
                labelGejalaDipilih.add(g.toString());
            }
        }

        if (gejalaDipilih.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Silakan pilih minimal satu gejala yang terlihat pada tanaman.",
                    "Gejala Belum Dipilih",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        List<Aturan> aturanTanaman = aturanDAO.getAturanByTanaman(tanamanTerpilih.getIdTanaman());
        Penyakit hasil = (aturanTanaman != null && !aturanTanaman.isEmpty())
                ? mesinInferensi.diagnosa(gejalaDipilih, aturanTanaman)
                : null;

        if (hasil == null && aturanTanaman != null && !aturanTanaman.isEmpty()) {
            hasil = cariPenyakitTerbaik(gejalaDipilih, aturanTanaman);
        }

        if (hasil == null) {
            List<Aturan> semuaAturan = aturanDAO.getSemuaAturan();
            hasil = cariPenyakitTerbaik(gejalaDipilih, semuaAturan);
        }

        if (hasil == null) {
            hasil = buatPenyakitPenangananUmum(tanamanTerpilih.getNamaTanaman(), gejalaDipilih);
        }

        HasilDiagnosa formHasil = new HasilDiagnosa(
                tanamanTerpilih.getNamaTanaman(),
                hasil,
                labelGejalaDipilih
        );
        formHasil.setLocationRelativeTo(null);
        formHasil.setVisible(true);
        dispose();
    }

    private JButton buatTombolUtama(String teks) {
        JButton btn = new JButton(teks);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setForeground(Color.WHITE);
        btn.setBackground(ACCENT_GREEN);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(9, 18, 9, 18));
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
                new EmptyBorder(8, 14, 8, 14)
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

        SwingUtilities.invokeLater(() -> new FormDiagnosa().setVisible(true));
    }
}