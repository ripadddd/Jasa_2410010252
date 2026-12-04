package rental;

import java.awt.Font;
import java.awt.GridLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Halaman utama aplikasi Rental Mobil.
 */
public class FrameUtamaRental extends JFrame {

    public FrameUtamaRental() {
        setTitle("Aplikasi Rental Mobil");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        initKomponen();
        pack();
        setSize(Math.max(getWidth(), 520), Math.max(getHeight(), 300));
        setLocationRelativeTo(null);
    }

    private void initKomponen() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        JLabel judul = new JLabel("Halaman Utama", SwingConstants.CENTER);
        judul.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(18, 20, 8, 20);
        add(judul, gbc);

        JLabel subJudul = new JLabel("Aplikasi Rental Mobil", SwingConstants.CENTER);
        subJudul.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 20, 18, 20);
        add(subJudul, gbc);

        JPanel panelTombol = new JPanel(new GridLayout(2, 2, 20, 20));
        panelTombol.add(buatTombol("Frame Type Mobil", e -> new FrameTypeMobil().setVisible(true)));
        panelTombol.add(buatTombol("Frame Mobil", e -> new FrameMobil().setVisible(true)));
        panelTombol.add(buatTombol("Frame Rental", e -> new FrameRental().setVisible(true)));
        panelTombol.add(buatTombol("Frame Transaksi", e -> new FrameTransaksi().setVisible(true)));

        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.insets = new Insets(0, 26, 26, 26);
        add(panelTombol, gbc);
    }

    private JButton buatTombol(String teks, java.awt.event.ActionListener aksi) {
        JButton tombol = new JButton(teks);
        tombol.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tombol.addActionListener(aksi);
        return tombol;
    }
}
