package rental;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/**
 * Form CRUD generik dengan tampilan yang sama untuk semua tabel rental_mobil.
 */
public class FrameCrud extends JFrame {

    private static final Font FONT_JUDUL = new Font("Segoe UI", Font.PLAIN, 15);
    private static final Font FONT_LABEL = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font FONT_INPUT = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font FONT_TABEL = new Font("Segoe UI", Font.PLAIN, 12);

    protected final String judul;
    protected final String tabel;
    protected final Kolom[] kolom;
    protected final JTextField[] input;

    private final CrudRental crud = new CrudRental();
    private final JTable tabelData = new JTable();
    private final DefaultTableModel modelTabel = new DefaultTableModel() {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final int tinggiTabel;

    public FrameCrud(String judul, String tabel, Kolom... kolom) {
        this.judul = judul;
        this.tabel = tabel;
        this.kolom = kolom;
        this.input = new JTextField[kolom.length];
        this.tinggiTabel = kolom.length > 9 ? 150 : 185;

        setTitle(judul);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        initKomponen();
        muatData();
    }

    private void initKomponen() {
        setLayout(new BorderLayout());

        JPanel panelAtas = new JPanel();
        panelAtas.setLayout(new BoxLayout(panelAtas, BoxLayout.Y_AXIS));
        panelAtas.setBorder(BorderFactory.createEmptyBorder(10, 10, 6, 10));

        JLabel labelJudul = new JLabel(judul);
        labelJudul.setFont(FONT_JUDUL);
        labelJudul.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelAtas.add(labelJudul);
        panelAtas.add(Box.createVerticalStrut(10));

        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelForm.setMaximumSize(new Dimension(560, Integer.MAX_VALUE));
        GridBagConstraints gbc = new GridBagConstraints();

        for (int i = 0; i < kolom.length; i++) {
            JLabel label = new JLabel(kolom[i].label);
            label.setFont(FONT_LABEL);
            gbc.gridx = 0;
            gbc.gridy = i;
            gbc.weightx = 0;
            gbc.fill = GridBagConstraints.NONE;
            gbc.anchor = GridBagConstraints.WEST;
            gbc.insets = new Insets(3, 10, 3, 10);
            panelForm.add(label, gbc);

            JTextField field = new JTextField();
            field.setFont(FONT_INPUT);
            field.setPreferredSize(new Dimension(260, 26));
            if (kolom[i].tipe == Kolom.Tipe.TANGGAL) {
                field.setToolTipText("Format tanggal: yyyy-MM-dd, contoh 2026-12-03");
            } else if (kolom[i].tipe == Kolom.Tipe.ANGKA) {
                field.setToolTipText("Isi dengan angka");
            }
            input[i] = field;

            gbc.gridx = 1;
            gbc.weightx = 0;
            gbc.fill = GridBagConstraints.NONE;
            panelForm.add(field, gbc);
        }
        panelAtas.add(panelForm);

        int indexKunci = indexKunciPertama();
        if (indexKunci >= 0) {
            input[indexKunci].addKeyListener(new KeyAdapter() {
                @Override
                public void keyReleased(KeyEvent e) {
                    cariBerdasarkanKunci();
                }
            });
        }

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 4));
        panelTombol.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelTombol.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        JButton tombolSimpan = buatTombol("SIMPAN");
        JButton tombolUbah = buatTombol("UBAH");
        JButton tombolHapus = buatTombol("HAPUS");
        tombolSimpan.addActionListener(e -> simpan());
        tombolUbah.addActionListener(e -> ubah());
        tombolHapus.addActionListener(e -> hapus());
        panelTombol.add(tombolSimpan);
        panelTombol.add(tombolUbah);
        panelTombol.add(tombolHapus);
        panelAtas.add(Box.createVerticalStrut(6));
        panelAtas.add(panelTombol);

        add(panelAtas, BorderLayout.NORTH);

        tabelData.setModel(modelTabel);
        tabelData.setFont(FONT_TABEL);
        tabelData.setRowHeight(22);
        tabelData.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelData.getTableHeader().setFont(FONT_TABEL);
        tabelData.setAutoResizeMode(kolom.length > 6
                ? JTable.AUTO_RESIZE_OFF
                : JTable.AUTO_RESIZE_ALL_COLUMNS);
        tabelData.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                isiDariTabel();
            }
        });

        int lebarTabel = Math.min(920, Math.max(560, kolom.length * 85));
        JScrollPane scrollTabel = new JScrollPane(tabelData);
        scrollTabel.setPreferredSize(new Dimension(lebarTabel, tinggiTabel));

        JPanel panelTabel = new JPanel(new BorderLayout());
        panelTabel.setBorder(BorderFactory.createEmptyBorder(4, 10, 10, 10));
        panelTabel.add(scrollTabel, BorderLayout.CENTER);
        add(panelTabel, BorderLayout.CENTER);

        pack();
        if (getWidth() < 640) {
            setSize(640, getHeight());
        }
        if (getHeight() > 720) {
            setSize(getWidth(), 720);
        }
        setLocationRelativeTo(null);
    }

    private JButton buatTombol(String teks) {
        JButton tombol = new JButton(teks);
        tombol.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tombol.setPreferredSize(new Dimension(95, 30));
        return tombol;
    }

    private void muatData() {
        modelTabel.setColumnCount(0);
        for (Kolom k : kolom) {
            modelTabel.addColumn(k.label);
        }
        modelTabel.setRowCount(0);

        try (Statement statement = Koneksi.get().createStatement();
                ResultSet rs = statement.executeQuery(
                        "SELECT * FROM `" + tabel + "` ORDER BY " + orderBy())) {
            while (rs.next()) {
                Object[] baris = new Object[kolom.length];
                for (int i = 0; i < kolom.length; i++) {
                    baris[i] = rs.getString(kolom[i].nama);
                }
                modelTabel.addRow(baris);
            }
        } catch (SQLException e) {
            tampilkanError(e);
        }

        aturLebarKolom();
    }

    private String orderBy() {
        StringBuilder order = new StringBuilder();
        boolean pertama = true;
        for (Kolom k : kolom) {
            if (!k.kunci && !k.auto) {
                continue;
            }
            if (!pertama) {
                order.append(", ");
            }
            order.append("`").append(k.nama).append("`");
            pertama = false;
        }
        if (pertama) {
            order.append("`").append(kolom[0].nama).append("`");
        }
        return order.toString();
    }

    private void aturLebarKolom() {
        if (tabelData.getColumnModel().getColumnCount() == 0) {
            return;
        }
        for (int i = 0; i < kolom.length && i < tabelData.getColumnCount(); i++) {
            int lebar = Math.max(90, Math.min(230, kolom[i].label.length() * 9 + 24));
            tabelData.getColumnModel().getColumn(i).setPreferredWidth(lebar);
        }
    }

    private void cariBerdasarkanKunci() {
        int index = indexKunciPertama();
        if (index < 0) {
            return;
        }
        String nilai = input[index].getText().trim();
        if (nilai.isEmpty()) {
            return;
        }
        try {
            Map<String, String> data = crud.cariSatu(tabel, namaKolom(),
                    new String[]{kolom[index].nama}, new String[]{nilai});
            if (data != null) {
                isiForm(data);
            }
        } catch (SQLException e) {
            // Sama seperti aplikasi aslinya: pencarian otomatis tidak menampilkan error.
        }
    }

    private void isiDariTabel() {
        int baris = tabelData.getSelectedRow();
        if (baris < 0) {
            return;
        }
        for (int i = 0; i < kolom.length; i++) {
            Object nilai = modelTabel.getValueAt(baris, i);
            input[i].setText(nilai == null ? "" : nilai.toString());
        }
    }

    private void isiForm(Map<String, String> data) {
        Map<String, Integer> indexKolom = new LinkedHashMap<>();
        for (int i = 0; i < kolom.length; i++) {
            indexKolom.put(kolom[i].nama, i);
        }
        for (Map.Entry<String, String> entry : data.entrySet()) {
            Integer index = indexKolom.get(entry.getKey());
            if (index != null) {
                input[index].setText(entry.getValue() == null ? "" : entry.getValue());
            }
        }
    }

    private void simpan() {
        if (!validasiInput(false)) {
            return;
        }

        try {
            String[] kunci = namaKunci();
            if (kunci.length > 0 && semuaKunciTerisi()
                    && crud.ada(tabel, kunci, nilaiKunci())) {
                JOptionPane.showMessageDialog(this, "data yang dimasukan sudah ada");
                Map<String, String> data = crud.cariSatu(tabel, namaKolom(), kunci, nilaiKunci());
                if (data != null) {
                    isiForm(data);
                }
                return;
            }

            java.util.List<String> daftarKolom = new java.util.ArrayList<>();
            java.util.List<String> daftarNilai = new java.util.ArrayList<>();
            for (int i = 0; i < kolom.length; i++) {
                String nilai = input[i].getText().trim();
                if (nilai.isEmpty()) {
                    // Kolom auto increment & kolom opsional tidak diikutkan,
                    // supaya nilai default database tetap dipakai.
                    continue;
                }
                daftarKolom.add(kolom[i].nama);
                daftarNilai.add(nilai);
            }

            if (daftarKolom.isEmpty()) {
                peringatan("Belum ada data yang bisa disimpan");
                return;
            }

            crud.simpan(tabel, daftarKolom.toArray(new String[0]),
                    daftarNilai.toArray(new String[0]));
            JOptionPane.showMessageDialog(this, "data berhasil disimpan");
            muatData();
        } catch (SQLException e) {
            tampilkanError(e);
        }
    }

    private void ubah() {
        if (!validasiInput(true)) {
            return;
        }
        if (!semuaKunciTerisi()) {
            peringatan("Silahkan Pilih Data Terlebih Dahulu");
            return;
        }

        try {
            java.util.List<String> daftarKolom = new java.util.ArrayList<>();
            java.util.List<String> daftarNilai = new java.util.ArrayList<>();
            for (int i = 0; i < kolom.length; i++) {
                if (kolom[i].kunci) {
                    continue;
                }
                String nilai = input[i].getText().trim();
                daftarKolom.add(kolom[i].nama);
                daftarNilai.add(nilai.isEmpty() ? null : nilai);
            }

            crud.ubah(tabel, daftarKolom.toArray(new String[0]),
                    daftarNilai.toArray(new String[0]),
                    namaKunci(), nilaiKunci());
            JOptionPane.showMessageDialog(this, "data berhasil diubah");
            muatData();
        } catch (SQLException e) {
            tampilkanError(e);
        }
    }

    private void hapus() {
        if (!semuaKunciTerisi()) {
            peringatan("Silahkan Pilih Data Terlebih Dahulu");
            return;
        }

        int pilihan = JOptionPane.showConfirmDialog(this,
                "Yakin ingin menghapus data ini?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (pilihan != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            crud.hapus(tabel, namaKunci(), nilaiKunci());
            JOptionPane.showMessageDialog(this, "data berhasil hapus");
            kosongkanForm();
            muatData();
        } catch (SQLException e) {
            tampilkanError(e);
        }
    }

    private boolean validasiInput(boolean wajibKunci) {
        for (int i = 0; i < kolom.length; i++) {
            String nilai = input[i].getText().trim();
            if (kolom[i].wajib && nilai.isEmpty()) {
                peringatan(kolom[i].label + " Belum Diisi");
                input[i].requestFocus();
                return false;
            }
            if (wajibKunci && kolom[i].kunci && nilai.isEmpty()) {
                peringatan("Silahkan Pilih Data Terlebih Dahulu");
                input[i].requestFocus();
                return false;
            }
            if (nilai.isEmpty()) {
                continue;
            }
            try {
                if (kolom[i].tipe == Kolom.Tipe.ANGKA) {
                    Integer.parseInt(nilai);
                } else if (kolom[i].tipe == Kolom.Tipe.TANGGAL) {
                    Date.valueOf(nilai);
                }
            } catch (IllegalArgumentException e) {
                peringatan(kolom[i].label + " tidak valid.\n"
                        + (kolom[i].tipe == Kolom.Tipe.TANGGAL
                                ? "Gunakan format yyyy-MM-dd."
                                : "Isi dengan angka."));
                input[i].requestFocus();
                return false;
            }
        }
        return true;
    }

    private boolean semuaKunciTerisi() {
        for (int i = 0; i < kolom.length; i++) {
            if (kolom[i].kunci && input[i].getText().trim().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private int indexKunciPertama() {
        for (int i = 0; i < kolom.length; i++) {
            if (kolom[i].kunci) {
                return i;
            }
        }
        return -1;
    }

    private String[] namaKunci() {
        java.util.List<String> hasil = new java.util.ArrayList<>();
        for (Kolom k : kolom) {
            if (k.kunci) {
                hasil.add(k.nama);
            }
        }
        return hasil.toArray(new String[0]);
    }

    private String[] nilaiKunci() {
        java.util.List<String> hasil = new java.util.ArrayList<>();
        for (int i = 0; i < kolom.length; i++) {
            if (kolom[i].kunci) {
                hasil.add(input[i].getText().trim());
            }
        }
        return hasil.toArray(new String[0]);
    }

    private String[] namaKolom() {
        String[] hasil = new String[kolom.length];
        for (int i = 0; i < kolom.length; i++) {
            hasil[i] = kolom[i].nama;
        }
        return hasil;
    }

    private void kosongkanForm() {
        for (JTextField field : input) {
            field.setText("");
        }
    }

    private void peringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Peringatan",
                JOptionPane.WARNING_MESSAGE);
    }

    private void tampilkanError(SQLException e) {
        JOptionPane.showMessageDialog(this,
                "Terjadi kesalahan database:\n" + e.getMessage(),
                "Error Database", JOptionPane.ERROR_MESSAGE);
    }
}
