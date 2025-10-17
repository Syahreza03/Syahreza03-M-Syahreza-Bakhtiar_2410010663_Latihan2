package aplikasipenghitungumur;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import com.toedter.calendar.JDateChooser; // pastikan jcalendar-1.4.jar sudah ditambahkan ke project

public class PenghitungUmurFrame extends JFrame {
    private JDateChooser dateChooser;
    private JTextField tfTahun, tfBulan, tfHari;
    private JTextField tfNextBirthdayDate, tfDaysToBirthday;
    private JButton btnHitung, btnKosongkan, btnKeluar;

    public PenghitungUmurFrame() {
        // Judul & ukuran
        setTitle("Latihan 2 - Aplikasi Penghitung Umur");
        setSize(520, 330);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Warna & font
        Color bgColor = new Color(245, 248, 255);
        Font fontLabel = new Font("Segoe UI", Font.BOLD, 13);

        // Panel utama
        JPanel main = new JPanel(new BorderLayout(8, 8));
        main.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        main.setBackground(bgColor);
        add(main);

        // ====================== PANEL ATAS ======================
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        top.setBackground(bgColor);
        JLabel lblTanggal = new JLabel("Pilih Tanggal Lahir:");
        lblTanggal.setFont(fontLabel);
        dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("dd-MM-yyyy");
        dateChooser.setPreferredSize(new Dimension(140, 25));
        top.add(lblTanggal);
        top.add(dateChooser);
        main.add(top, BorderLayout.NORTH);

        // ====================== PANEL TENGAH ======================
        JPanel center = new JPanel(new GridLayout(5, 2, 8, 8));
        center.setBackground(bgColor);
        center.setBorder(BorderFactory.createTitledBorder("Hasil Perhitungan"));

        JLabel lblTahun = new JLabel("Umur (Tahun):");
        JLabel lblBulan = new JLabel("Umur (Bulan):");
        JLabel lblHari = new JLabel("Umur (Hari):");
        JLabel lblNext = new JLabel("Ulang Tahun Berikutnya (Tanggal):");
        JLabel lblSisa = new JLabel("Hari sampai Ulang Tahun:");

        tfTahun = new JTextField(); tfTahun.setEditable(false);
        tfBulan = new JTextField(); tfBulan.setEditable(false);
        tfHari = new JTextField(); tfHari.setEditable(false);
        tfNextBirthdayDate = new JTextField(); tfNextBirthdayDate.setEditable(false);
        tfDaysToBirthday = new JTextField(); tfDaysToBirthday.setEditable(false);

        center.add(lblTahun); center.add(tfTahun);
        center.add(lblBulan); center.add(tfBulan);
        center.add(lblHari); center.add(tfHari);
        center.add(lblNext); center.add(tfNextBirthdayDate);
        center.add(lblSisa); center.add(tfDaysToBirthday);

        main.add(center, BorderLayout.CENTER);

        // ====================== PANEL BAWAH ======================
        JPanel bottom = new JPanel(new BorderLayout(6, 6));
        bottom.setBackground(bgColor);

        JPanel tombolPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        tombolPanel.setBackground(bgColor);

        btnHitung = new JButton("Hitung");
        btnKosongkan = new JButton("Kosongkan");
        btnKeluar = new JButton("Keluar");

        btnHitung.setBackground(new Color(72, 191, 145));
        btnHitung.setForeground(Color.WHITE);
        btnKosongkan.setBackground(new Color(230, 230, 230));
        btnKeluar.setBackground(new Color(255, 105, 97));

        tombolPanel.add(btnHitung);
        tombolPanel.add(btnKosongkan);
        tombolPanel.add(btnKeluar);

        JLabel lblIdentitas = new JLabel("M. Syahreza Bakhtiar - 2410010663", SwingConstants.CENTER);
        lblIdentitas.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lblIdentitas.setForeground(Color.BLUE);

        bottom.add(tombolPanel, BorderLayout.NORTH);
        bottom.add(lblIdentitas, BorderLayout.SOUTH);
        main.add(bottom, BorderLayout.SOUTH);

        // ====================== EVENT HANDLER ======================

        // Tombol Hitung
        btnHitung.addActionListener(e -> hitungUmur());

        // Tombol Kosongkan
        btnKosongkan.addActionListener(e -> {
            dateChooser.setDate(null);
            tfTahun.setText("");
            tfBulan.setText("");
            tfHari.setText("");
            tfNextBirthdayDate.setText("");
            tfDaysToBirthday.setText("");
        });

        // Tombol Keluar
        btnKeluar.addActionListener(e -> {
            int konfirmasi = JOptionPane.showConfirmDialog(this, "Yakin ingin keluar?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (konfirmasi == JOptionPane.YES_OPTION) System.exit(0);
        });

        // Bersihkan hasil jika tanggal diubah
        dateChooser.addPropertyChangeListener("date", new PropertyChangeListener() {
            @Override
            public void propertyChange(PropertyChangeEvent evt) {
                tfTahun.setText("");
                tfBulan.setText("");
                tfHari.setText("");
                tfNextBirthdayDate.setText("");
                tfDaysToBirthday.setText("");
            }
        });
    }

    // ====================== LOGIKA PERHITUNGAN ======================
    private void hitungUmur() {
        java.util.Date selectedDate = dateChooser.getDate();
        if (selectedDate == null) {
            JOptionPane.showMessageDialog(this, "Silakan pilih tanggal lahir terlebih dahulu.", "Input Kosong", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Instant instant = selectedDate.toInstant();
        ZoneId zone = ZoneId.systemDefault();
        LocalDate lahir = instant.atZone(zone).toLocalDate();
        LocalDate sekarang = LocalDate.now();

        if (lahir.isAfter(sekarang)) {
            JOptionPane.showMessageDialog(this, "Tanggal lahir tidak boleh di masa depan.", "Input Salah", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Period p = Period.between(lahir, sekarang);
        int tahun = p.getYears();
        int bulan = p.getMonths();
        int hari = p.getDays();

        tfTahun.setText(String.valueOf(tahun));
        tfBulan.setText(String.valueOf(bulan));
        tfHari.setText(String.valueOf(hari));

        // Hitung ulang tahun berikutnya
        LocalDate nextBirthday = lahir.withYear(sekarang.getYear());
        if (!nextBirthday.isAfter(sekarang)) {
            nextBirthday = nextBirthday.plusYears(1);
        }

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        tfNextBirthdayDate.setText(nextBirthday.format(fmt));

        long daysToBirthday = ChronoUnit.DAYS.between(sekarang, nextBirthday);
        tfDaysToBirthday.setText(daysToBirthday + " hari");

        // Pesan jika hari ini ulang tahun
        if (daysToBirthday == 0) {
            JOptionPane.showMessageDialog(this, "Selamat Ulang Tahun, " +
                    "M. Syahreza Bakhtiar! 🎉", "Selamat!", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // ====================== MAIN METHOD ======================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PenghitungUmurFrame frame = new PenghitungUmurFrame();
            frame.setVisible(true);
        });
    }
}
