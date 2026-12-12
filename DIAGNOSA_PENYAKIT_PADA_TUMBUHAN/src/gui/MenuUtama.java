package gui;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class MenuUtama extends JFrame {

    private static final Color HIJAU_UTAMA = new Color(46, 125, 50);
    private static final Color HIJAU_HOVER = new Color(27, 94, 32);
    private static final Color BORDER_HIJAU = new Color(200, 230, 201);

    private JButton tombolMulai;
    private JButton tombolKelola;

    public MenuUtama() {
        siapkanJendela();
        siapkanKonten();
    }

    private void siapkanJendela() {
        setTitle("Sistem Pakar Diagnosis Penyakit Tumbuhan");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(960, 640);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void siapkanKonten() {
        URL lokasi = getClass().getResource("/resources/background_tumbuhan.png");
        if (lokasi == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Gambar background (/resources/background_tumbuhan.png) tidak ditemukan!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        ImageIcon icon = new ImageIcon(lokasi);
        if (icon.getIconWidth() <= 0 || icon.getIconHeight() <= 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Gambar background (/resources/background_tumbuhan.png) gagal dimuat atau rusak.",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        Image gambar = icon.getImage();
        BackgroundPanel panel = new BackgroundPanel(gambar);
        panel.setLayout(null);

        // Tombol transparan di atas area tombol pada gambar background
        tombolMulai = new JButton();
        tombolMulai.setOpaque(false);
        tombolMulai.setContentAreaFilled(false);
        tombolMulai.setBorderPainted(false);
        tombolMulai.setFocusPainted(false);
        tombolMulai.setToolTipText("Mulai Diagnosis Penyakit Tumbuhan");
        tombolMulai.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Tombol KELOLA DATA PENYAKIT
        tombolKelola = new JButton("KELOLA DATA PENYAKIT");
        tombolKelola.setFont(new Font("Segoe UI", Font.BOLD, 14));
        tombolKelola.setForeground(Color.WHITE);
        tombolKelola.setBackground(HIJAU_UTAMA);
        tombolKelola.setFocusPainted(false);
        tombolKelola.setOpaque(true);
        tombolKelola.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        tombolKelola.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_HIJAU, 2, true),
                BorderFactory.createEmptyBorder(6, 16, 6, 16)
        ));

        tombolKelola.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                tombolKelola.setBackground(HIJAU_HOVER);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                tombolKelola.setBackground(HIJAU_UTAMA);
            }
        });

        Runnable aturPosisiTombol = () -> {
            int w = panel.getWidth();
            int h = panel.getHeight();

            tombolMulai.setBounds(
                    (int) (w * 0.24),
                    (int) (h * 0.48),
                    (int) (w * 0.52),
                    (int) (h * 0.15)
            );

            tombolKelola.setBounds(
                    (int) (w * 0.30),
                    (int) (h * 0.785),
                    (int) (w * 0.40),
                    (int) (h * 0.075)
            );
        };

        panel.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                aturPosisiTombol.run();
            }
        });

        tombolMulai.addActionListener(e -> {
            FormDiagnosa form = new FormDiagnosa();
            form.setLocationRelativeTo(null);
            form.setVisible(true);
            dispose();
        });

        tombolKelola.addActionListener(e -> {
            FormKelolaPenyakit form = new FormKelolaPenyakit();
            form.setLocationRelativeTo(null);
            form.setVisible(true);
            dispose();
        });

        panel.add(tombolMulai);
        panel.add(tombolKelola);

        setContentPane(panel);
        aturPosisiTombol.run();
    }

    private static class BackgroundPanel extends JPanel {

        private final Image gambar;

        BackgroundPanel(Image gambar) {
            this.gambar = gambar;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (gambar == null) {
                return;
            }

            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(
                    RenderingHints.KEY_INTERPOLATION,
                    RenderingHints.VALUE_INTERPOLATION_BILINEAR
            );
            g2.setRenderingHint(
                    RenderingHints.KEY_RENDERING,
                    RenderingHints.VALUE_RENDER_QUALITY
            );

            int imgW = gambar.getWidth(this);
            int imgH = gambar.getHeight(this);

            if (imgW > 10 && imgH > 10) {
                int sx1 = Math.min(3, imgW - 1);
                int sy1 = 0;
                int sx2 = Math.max(sx1 + 1, Math.min(imgW, (int) (imgW * 0.998)));
                int sy2 = Math.max(sy1 + 1, Math.min(imgH, (int) (imgH * 0.999)));

                g2.drawImage(
                        gambar,
                        0, 0, getWidth(), getHeight(),
                        sx1, sy1, sx2, sy2,
                        this
                );
            } else {
                g2.drawImage(gambar, 0, 0, getWidth(), getHeight(), this);
            }

            g2.dispose();
        }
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

        SwingUtilities.invokeLater(() -> new MenuUtama().setVisible(true));
    }
}