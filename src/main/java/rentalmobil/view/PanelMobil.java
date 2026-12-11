package rentalmobil.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import rentalmobil.controller.MobilController;
import rentalmobil.exception.ValidasiException;
import rentalmobil.model.Kendaraan;
import rentalmobil.util.Format;

/** VIEW: halaman kelola data mobil (CRUD). */
public class PanelMobil extends BasePanel {

    private final MobilController controller = new MobilController();

    private JTextField txtId, txtMerk, txtPlat, txtTahun, txtHarga, txtCari;
    private JComboBox<String> cmbJenis;
    private JLabel lblTarif;
    private JTable tabel;
    private DefaultTableModel model;

    public PanelMobil() {
        initComponents();
        refresh();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ---------- Form input ----------
        JPanel form = buatPanelForm("Form Data Mobil");
        txtId = new JTextField(15);
        txtId.setEditable(false);
        cmbJenis = new JComboBox<>(new String[]{"Reguler", "Premium"});
        txtMerk = new JTextField();
        txtPlat = new JTextField();
        txtTahun = new JTextField();
        txtHarga = new JTextField();
        lblTarif = new JLabel();
        lblTarif.setForeground(Color.GRAY);

        tambahBaris(form, 0, "ID Mobil", txtId);
        tambahBaris(form, 1, "Jenis", cmbJenis);
        tambahBaris(form, 2, "Merk / Tipe", txtMerk);
        tambahBaris(form, 3, "Plat Nomor", txtPlat);
        tambahBaris(form, 4, "Tahun", txtTahun);
        tambahBaris(form, 5, "Harga / Hari (Rp)", txtHarga);
        tambahBaris(form, 6, "", lblTarif);

        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnSimpan = buatTombol("Simpan", new Color(46, 125, 50));
        JButton btnUbah = buatTombol("Ubah", WARNA_UTAMA);
        JButton btnHapus = buatTombol("Hapus", new Color(198, 40, 40));
        JButton btnBersih = buatTombol("Bersihkan", Color.GRAY);
        tombol.add(btnSimpan);
        tombol.add(btnUbah);
        tombol.add(btnHapus);
        tombol.add(btnBersih);
        tambahBaris(form, 7, "", tombol);

        // ---------- Tabel ----------
        model = buatModelTabel(new String[]{"ID", "Jenis", "Merk", "Plat Nomor", "Tahun", "Harga/Hari", "Status"});
        tabel = buatTabel(model);

        JPanel panelCari = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtCari = new JTextField(20);
        panelCari.add(new JLabel("Cari (ID / merk / plat):"));
        panelCari.add(txtCari);

        JPanel panelTabel = new JPanel(new BorderLayout());
        panelTabel.setBorder(BorderFactory.createTitledBorder("Daftar Mobil"));
        panelTabel.add(panelCari, BorderLayout.NORTH);
        panelTabel.add(new JScrollPane(tabel), BorderLayout.CENTER);

        add(form, BorderLayout.NORTH);
        add(panelTabel, BorderLayout.CENTER);

        // ---------- Event (aksi tombol) ----------
        btnSimpan.addActionListener(e -> simpan());
        btnUbah.addActionListener(e -> ubah());
        btnHapus.addActionListener(e -> hapus());
        btnBersih.addActionListener(e -> bersihkan());
        cmbJenis.addActionListener(e -> tampilkanTarif());
        tabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                isiFormDariTabel();
            }
        });
        txtCari.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                tampilkanData(controller.cari(txtCari.getText()));
            }
        });
    }

    @Override
    public void refresh() {
        tampilkanData(controller.getSemuaMobil());
        bersihkan();
    }

    private void tampilkanData(List<Kendaraan> daftar) {
        model.setRowCount(0);
        for (Kendaraan k : daftar) {
            model.addRow(new Object[]{
                k.getId(), k.getJenis(), k.getMerk(), k.getPlatNomor(), k.getTahun(),
                Format.rupiah(k.getHargaPerHari()), k.isTersedia() ? "Tersedia" : "Dipinjam"
            });
        }
    }

    private void simpan() {
        try {
            controller.tambah((String) cmbJenis.getSelectedItem(), txtMerk.getText(),
                    txtPlat.getText(), txtTahun.getText(), txtHarga.getText());
            pesanInfo("Data mobil berhasil disimpan.");
            refresh();
        } catch (ValidasiException ex) {
            pesanError(ex.getMessage());
        }
    }

    private void ubah() {
        try {
            controller.ubah(txtId.getText(), (String) cmbJenis.getSelectedItem(), txtMerk.getText(),
                    txtPlat.getText(), txtTahun.getText(), txtHarga.getText());
            pesanInfo("Data mobil berhasil diubah.");
            refresh();
        } catch (ValidasiException ex) {
            pesanError(ex.getMessage());
        }
    }

    private void hapus() {
        if (txtId.getText().equals(controller.getIdBaru())) {
            pesanError("Pilih data mobil di tabel terlebih dahulu!");
            return;
        }
        if (!konfirmasi("Yakin ingin menghapus mobil " + txtId.getText() + "?")) {
            return;
        }
        try {
            controller.hapus(txtId.getText());
            pesanInfo("Data mobil berhasil dihapus.");
            refresh();
        } catch (ValidasiException ex) {
            pesanError(ex.getMessage());
        }
    }

    private void isiFormDariTabel() {
        String id = getIdTerpilih(tabel);
        if (id == null) {
            return;
        }
        for (Kendaraan k : controller.getSemuaMobil()) {
            if (k.getId().equals(id)) {
                txtId.setText(k.getId());
                cmbJenis.setSelectedItem(k.getJenis());
                txtMerk.setText(k.getMerk());
                txtPlat.setText(k.getPlatNomor());
                txtTahun.setText(String.valueOf(k.getTahun()));
                txtHarga.setText(String.valueOf((long) k.getHargaPerHari()));
                break;
            }
        }
    }

    private void bersihkan() {
        txtId.setText(controller.getIdBaru());
        cmbJenis.setSelectedIndex(0);
        txtMerk.setText("");
        txtPlat.setText("");
        txtTahun.setText("");
        txtHarga.setText("");
        txtCari.setText("");
        tabel.clearSelection();
        tampilkanTarif();
    }

    private void tampilkanTarif() {
        if ("Premium".equals(cmbJenis.getSelectedItem())) {
            lblTarif.setText("Tarif Premium: (harga + asuransi Rp100.000) x hari");
        } else {
            lblTarif.setText("Tarif Reguler: harga x hari, diskon 10% jika sewa >= 7 hari");
        }
    }
}
