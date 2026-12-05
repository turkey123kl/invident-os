package com.invident.ui;

import com.invident.monitor.SystemMonitor;
import com.invident.cleaner.JunkCleaner;
import com.invident.optimizer.ProcessOptimizer;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.net.URI;
import java.net.URL;

public class DashboardUI extends JFrame {

    private JTextArea ekranAlani;
    private SystemMonitor monitor;
    private JunkCleaner cleaner;
    private ProcessOptimizer optimizer;
    private JLabel lblKayanReklam;
    private String reklamMetni = "     📢 REKLAM PANOSU: Bu alana reklam verebilirsiniz! | INVIDENT OS v1.0      ";

    public DashboardUI() {
        gosterYuklemeEkrani();

        monitor = new SystemMonitor();
        cleaner = new JunkCleaner();
        optimizer = new ProcessOptimizer();

        setTitle("INVIDENT OS - v1.0");
        setSize(950, 640);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(18, 20, 26));
        setLayout(new BorderLayout());

        try {
            URL iconUrl = getClass().getClassLoader().getResource("assets/icon.png");
            if (iconUrl != null) {
                setIconImage(new ImageIcon(iconUrl).getImage());
            }
        } catch (Exception ignored) {}

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("SansSerif", Font.BOLD, 13));
        tabbedPane.setBackground(new Color(24, 28, 36));
        tabbedPane.setForeground(Color.WHITE);

        JPanel welcomePaneli = olusturWelcomeSekmesi();
        tabbedPane.addTab("🏠 Welcome", welcomePaneli);

        JPanel kontrolPaneli = olusturKontrolSekmesi();
        tabbedPane.addTab("🚀 Booster & Optimizasyon", kontrolPaneli);

        add(tabbedPane, BorderLayout.CENTER);
    }

    private void gosterYuklemeEkrani() {
        JWindow splash = new JWindow();
        JPanel icerik = new JPanel(new BorderLayout(10, 10));
        icerik.setBackground(new Color(18, 20, 26));
        icerik.setBorder(BorderFactory.createLineBorder(new Color(0, 255, 170), 2));

        ImageIcon rawIcon = new ImageIcon();
        try {
            URL url = getClass().getClassLoader().getResource("assets/icon.png");
            if (url != null) {
                rawIcon = new ImageIcon(url);
            }
        } catch (Exception ignored) {}

        ImageIcon finalIcon;
        if (rawIcon.getImage() != null) {
            Image scaled = rawIcon.getImage().getScaledInstance(85, 85, Image.SCALE_SMOOTH);
            finalIcon = new ImageIcon(scaled);
        } else {
            finalIcon = new ImageIcon();
        }
        
        JLabel lblLogo = new JLabel(finalIcon, JLabel.CENTER);
        lblLogo.setBorder(BorderFactory.createEmptyBorder(20, 20, 5, 20));

        JPanel altKisim = new JPanel(new BorderLayout());
        altKisim.setBackground(new Color(18, 20, 26));
        altKisim.setBorder(BorderFactory.createEmptyBorder(0, 20, 15, 20));

        JPanel spinnerPanel = new JPanel() {
            private int aci = 0;
            {
                Timer t = new Timer(40, e -> {
                    aci = (aci + 15) % 360;
                    repaint();
                });
                t.start();
            }

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setStroke(new BasicStroke(3.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                
                int x = (getWidth() - 28) / 2;
                int y = (getHeight() - 28) / 2;
                
                g2.setColor(new Color(45, 55, 72));
                g2.drawOval(x, y, 28, 28);
                
                g2.setColor(new Color(0, 255, 170));
                g2.drawArc(x, y, 28, 28, aci, 110);
            }
        };
        spinnerPanel.setPreferredSize(new Dimension(40, 36));
        spinnerPanel.setBackground(new Color(18, 20, 26));

        JLabel lblYazi = new JLabel("INVIDENT OS Yükleniyor...", JLabel.CENTER);
        lblYazi.setForeground(new Color(0, 255, 170));
        lblYazi.setFont(new Font("SansSerif", Font.BOLD, 12));

        altKisim.add(spinnerPanel, BorderLayout.CENTER);
        altKisim.add(lblYazi, BorderLayout.SOUTH);

        icerik.add(lblLogo, BorderLayout.CENTER);
        icerik.add(altKisim, BorderLayout.SOUTH);

        splash.add(icerik);
        splash.setSize(300, 200);
        splash.setLocationRelativeTo(null);
        splash.setVisible(true);

        try {
            Thread.sleep(1500);
        } catch (InterruptedException ignored) {}
        splash.dispose();
    }

    private JPanel olusturWelcomeSekmesi() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(new Color(18, 20, 26));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel ustPano = new JPanel(new BorderLayout());
        ustPano.setBackground(new Color(26, 30, 38));
        ustPano.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(45, 55, 72)),
            BorderFactory.createEmptyBorder(12, 15, 12, 15)
        ));

        lblKayanReklam = new JLabel(reklamMetni);
        lblKayanReklam.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblKayanReklam.setForeground(new Color(0, 255, 170));
        ustPano.add(lblKayanReklam, BorderLayout.CENTER);

        Timer kaydirmaZamanlayici = new Timer(200, e -> {
            if (reklamMetni.length() > 0) {
                reklamMetni = reklamMetni.substring(1) + reklamMetni.charAt(0);
                lblKayanReklam.setText(reklamMetni);
            }
        });
        kaydirmaZamanlayici.start();

        panel.add(ustPano, BorderLayout.NORTH);

        JPanel ortaBolum = new JPanel(new GridLayout(1, 2, 15, 0));
        ortaBolum.setBackground(new Color(18, 20, 26));

        JPanel solKutu = kutuOlustur("Donanım & Sistem Durumu (CPU/GPU)");
        JTextArea txtSol = metinAlaniOlustur();
        txtSol.setText("Sistem Bilgileri:\n\n- İşletim Sistemi: Ubuntu / Windows Uyumlu\n- CPU Kullanımı & Çekirdek Analizi\n- GPU Durumu & Bellek Takibi\n- Saf Java Motoru ile Yüksek Performans");
        solKutu.add(new JScrollPane(txtSol), BorderLayout.CENTER);

        JPanel sagKutu = kutuOlustur("INVIDENT OS Hedefleri");
        JTextArea txtSag = metinAlaniOlustur();
        txtSag.setText("Proje Vizyonu:\n\n- Tek tıkla arka plan şişmelerini engelleme.\n- Modern koyu tema (Dark Mode) arayüz.\n- Windows ve Linux platformlarında sıfır kurulum derdi.\n- Modüler ve hızlı mimari.");
        sagKutu.add(new JScrollPane(txtSag), BorderLayout.CENTER);

        ortaBolum.add(solKutu);
        ortaBolum.add(sagKutu);
        panel.add(ortaBolum, BorderLayout.CENTER);

        JPanel altPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        altPanel.setBackground(new Color(18, 20, 26));

        JButton btnDiscord = new JButton("💬 Discord Sunucumuz");
        btnDiscord.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnDiscord.setBackground(new Color(114, 137, 218));
        btnDiscord.setForeground(Color.WHITE);
        btnDiscord.setFocusPainted(false);
        btnDiscord.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnDiscord.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        
        btnDiscord.addActionListener(e -> {
            try {
                Desktop.getDesktop().browse(new URI("https://discord.gg/vPHMKaaEVU"));
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        altPanel.add(btnDiscord);
        panel.add(altPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel olusturKontrolSekmesi() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(new Color(18, 20, 26));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel solPanel = new JPanel();
        solPanel.setLayout(new BoxLayout(solPanel, BoxLayout.Y_AXIS));
        solPanel.setBackground(new Color(18, 20, 26));
        solPanel.setPreferredSize(new Dimension(260, 0));

        JButton btnBooster = new JButton("<html><center><b style='font-size:14px;'>🚀 BOOSTER</b><br>Başlat</center></html>");
        btnBooster.setBackground(new Color(0, 204, 136));
        btnBooster.setForeground(Color.WHITE);
        btnBooster.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnBooster.setFocusPainted(false);
        btnBooster.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnBooster.setMaximumSize(new Dimension(220, 90));
        btnBooster.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBooster.setBorder(BorderFactory.createLineBorder(new Color(0, 255, 170), 2, true));

        JButton btnMonitor = butonOlustur("📊 Donanım Röntgeni", new Color(41, 128, 185));
        JButton btnCleaner = butonOlustur("🧹 Önbellek Temizle", new Color(211, 84, 0));
        JButton btnOptimizer = butonOlustur("⚡ Süreçleri Optimize Et", new Color(39, 174, 96));

        solPanel.add(Box.createVerticalStrut(10));
        solPanel.add(btnBooster);
        solPanel.add(Box.createVerticalStrut(20));
        solPanel.add(btnMonitor);
        solPanel.add(Box.createVerticalStrut(10));
        solPanel.add(btnCleaner);
        solPanel.add(Box.createVerticalStrut(10));
        solPanel.add(btnOptimizer);

        panel.add(solPanel, BorderLayout.WEST);

        JPanel sagPanel = new JPanel(new BorderLayout());
        sagPanel.setBackground(new Color(18, 20, 26));
        
        JLabel lblBaslik = new JLabel(" İşlem Günlüğü ve Canlı Rapor Ekranı");
        lblBaslik.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblBaslik.setForeground(new Color(160, 170, 190));
        sagPanel.add(lblBaslik, BorderLayout.NORTH);

        ekranAlani = new JTextArea();
        ekranAlani.setEditable(false);
        ekranAlani.setBackground(new Color(12, 14, 18));
        ekranAlani.setForeground(new Color(0, 255, 128));
        ekranAlani.setFont(new Font("Monospaced", Font.PLAIN, 13));
        ekranAlani.setMargin(new Insets(12, 12, 12, 12));
        ekranAlani.setText("INVIDENT OS Booster Hazır.\nSol taraftaki 'BOOSTER' butonuna basarak tüm optimizasyon adımlarını çalıştırabilirsin...\n");

        JScrollPane kaydirma = new JScrollPane(ekranAlani);
        kaydirma.setBorder(BorderFactory.createLineBorder(new Color(45, 55, 72)));
        sagPanel.add(kaydirma, BorderLayout.CENTER);

        panel.add(sagPanel, BorderLayout.CENTER);

        btnBooster.addActionListener(e -> {
            btnBooster.setEnabled(false);
            new SwingWorker<Void, Void>() {
                @Override
                protected Void doInBackground() {
                    ciktiyiEkranaBas(() -> {
                        System.out.println("=== INVIDENT OS BOOSTER BAŞLATILDI ===");
                        System.out.println("[1/3] Donanım durumu taranıyor...");
                        monitor.donanimRontgeniCek();
                        System.out.println("\n[2/3] Gereksiz önbellek dosyaları temizleniyor...");
                        cleaner.tarananDosyalariGoster();
                        System.out.println("\n[3/3] Arka plan süreçleri optimize ediliyor...");
                        optimizer.aktifSurecleriListele();
                        System.out.println("\n✨ SİSTEM BAŞARIYLA Temizlendi Performans Deneglendi.");
                    });
                    return null;
                }
                @Override
                protected void done() {
                    btnBooster.setEnabled(true);
                }
            }.execute();
        });

        btnMonitor.addActionListener(e -> ciktiyiEkranaBas(() -> monitor.donanimRontgeniCek()));
        btnCleaner.addActionListener(e -> ciktiyiEkranaBas(() -> cleaner.tarananDosyalariGoster()));
        btnOptimizer.addActionListener(e -> ciktiyiEkranaBas(() -> optimizer.aktifSurecleriListele()));

        return panel;
    }

    private JPanel kutuOlustur(String baslik) {
        JPanel kutu = new JPanel(new BorderLayout());
        kutu.setBackground(new Color(24, 28, 36));
        kutu.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(45, 55, 72)),
            baslik,
            TitledBorder.DEFAULT_JUSTIFICATION,
            TitledBorder.DEFAULT_POSITION,
            new Font("SansSerif", Font.BOLD, 12),
            new Color(0, 255, 170)
        ));
        return kutu;
    }

    private JTextArea metinAlaniOlustur() {
        JTextArea txt = new JTextArea();
        txt.setBackground(new Color(16, 18, 24));
        txt.setForeground(new Color(200, 210, 225));
        txt.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txt.setLineWrap(true);
        txt.setWrapStyleWord(true);
        txt.setMargin(new Insets(10, 10, 10, 10));
        return txt;
    }

    private JButton butonOlustur(String metin, Color renk) {
        JButton btn = new JButton(metin); 
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setBackground(renk);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setMaximumSize(new Dimension(220, 40));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void ciktiyiEkranaBas(Runnable islem) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(baos);
        PrintStream eskiOut = System.out;
        System.setOut(ps);

        islem.run();

        System.out.flush();
        System.setOut(eskiOut);
        SwingUtilities.invokeLater(() -> ekranAlani.setText(baos.toString()));
    }
}