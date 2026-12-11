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
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import rentalmobil.controller.PelangganController;
import rentalmobil.exception.ValidasiException;
import rentalmobil.model.Pelanggan;

/** VIEW: halaman kelola data pelanggan (CRUD). */
public class PanelPelanggan extends BasePanel {

    private final PelangganController controller = new PelangganController();

    private JTextField txtId, txtNama, txtKtp, txtHp, txtAlamat, txtCari;
    private JTable tabel;
    private DefaultTableModel model;

    public PanelPelanggan() {
        initComponents();
        refresh();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel form = buatPanelForm("Form Data Pelanggan");
        txtId = new JTextField(15);
        txtId.setEditable(false);
        txtNama = new JTextField();
        txtKtp = new JTextField();
        txtHp = new JTextField();
        txtAlamat = new JTextField();

        tambahBaris(form, 0, "ID Pelanggan", txtId);
        tambahBaris(form, 1, "Nama Lengkap", txtNama);
        tambahBaris(form, 2, "No. KTP (16 digit)", txtKtp);
        tambahBaris(form, 3, "No. HP", txtHp);
        tambahBaris(form, 4, "Alamat", txtAlamat);

        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnSimpan = buatTombol("Simpan", new Color(46, 125, 50));
        JButton btnUbah = buatTombol("Ubah", WARNA_UTAMA);
        JButton btnHapus = buatTombol("Hapus", new Color(198, 40, 40));
        JButton btnBersih = buatTombol("Bersihkan", Color.GRAY);
        tombol.add(btnSimpan);
        tombol.add(btnUbah);
        tombol.add(btnHapus);
        tombol.add(btnBersih);
        tambahBaris(form, 5, "", tombol);

        model = buatModelTabel(new String[]{"ID", "Nama", "No. KTP", "No. HP", "Alamat"});
        tabel = buatTabel(model);

        JPanel panelCari = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtCari = new JTextField(20);
        panelCari.add(new JLabel("Cari (ID / nama / KTP):"));
        panelCari.add(txtCari);

        JPanel panelTabel = new JPanel(new BorderLayout());
        panelTabel.setBorder(BorderFactory.createTitledBorder("Daftar Pelanggan"));
        panelTabel.add(panelCari, BorderLayout.NORTH);
        panelTabel.add(new JScrollPane(tabel), BorderLayout.CENTER);

        add(form, BorderLayout.NORTH);
        add(panelTabel, BorderLayout.CENTER);

        btnSimpan.addActionListener(e -> simpan());
        btnUbah.addActionListener(e -> ubah());
        btnHapus.addActionListener(e -> hapus());
        btnBersih.addActionListener(e -> bersihkan());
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
        tampilkanData(controller.getSemuaPelanggan());
        bersihkan();
    }

    private void tampilkanData(List<Pelanggan> daftar) {
        model.setRowCount(0);
        for (Pelanggan p : daftar) {
            model.addRow(new Object[]{p.getId(), p.getNama(), p.getNoKtp(), p.getNoHp(), p.getAlamat()});
        }
    }

    private void simpan() {
        try {
            controller.tambah(txtNama.getText(), txtKtp.getText(), txtHp.getText(), txtAlamat.getText());
            pesanInfo("Data pelanggan berhasil disimpan.");
            refresh();
        } catch (ValidasiException ex) {
            pesanError(ex.getMessage());
        }
    }

    private void ubah() {
        try {
            controller.ubah(txtId.getText(), txtNama.getText(), txtKtp.getText(), txtHp.getText(), txtAlamat.getText());
            pesanInfo("Data pelanggan berhasil diubah.");
            refresh();
        } catch (ValidasiException ex) {
            pesanError(ex.getMessage());
        }
    }

    private void hapus() {
        if (txtId.getText().equals(controller.getIdBaru())) {
            pesanError("Pilih data pelanggan di tabel terlebih dahulu!");
            return;
        }
        if (!konfirmasi("Yakin ingin menghapus pelanggan " + txtNama.getText() + "?")) {
            return;
        }
        try {
            controller.hapus(txtId.getText());
            pesanInfo("Data pelanggan berhasil dihapus.");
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
        for (Pelanggan p : controller.getSemuaPelanggan()) {
            if (p.getId().equals(id)) {
                txtId.setText(p.getId());
                txtNama.setText(p.getNama());
                txtKtp.setText(p.getNoKtp());
                txtHp.setText(p.getNoHp());
                txtAlamat.setText(p.getAlamat());
                break;
            }
        }
    }

    private void bersihkan() {
        txtId.setText(controller.getIdBaru());
        txtNama.setText("");
        txtKtp.setText("");
        txtHp.setText("");
        txtAlamat.setText("");
        txtCari.setText("");
        tabel.clearSelection();
    }
}
