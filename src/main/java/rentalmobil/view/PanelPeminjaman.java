package rentalmobil.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.time.LocalDate;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;
import rentalmobil.controller.PelangganController;
import rentalmobil.controller.PeminjamanController;
import rentalmobil.exception.ValidasiException;
import rentalmobil.model.Kendaraan;
import rentalmobil.model.Pelanggan;
import rentalmobil.model.Peminjaman;
import rentalmobil.util.Format;

/** VIEW: halaman transaksi peminjaman & pengembalian mobil. */
public class PanelPeminjaman extends BasePanel {

    private final PeminjamanController controller = new PeminjamanController();
    private final PelangganController pelangganController = new PelangganController();

    private JComboBox<Pelanggan> cmbPelanggan;
    private JComboBox<Kendaraan> cmbMobil;
    private JTextField txtTanggal;
    private JSpinner spnLama;
    private JLabel lblEstimasi, lblPendapatan;
    private JTable tabel;
    private DefaultTableModel model;

    public PanelPeminjaman() {
        initComponents();
        refresh();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ---------- Form peminjaman ----------
        JPanel form = buatPanelForm("Form Peminjaman Mobil");
        cmbPelanggan = new JComboBox<>();
        cmbMobil = new JComboBox<>();
        txtTanggal = new JTextField();
        spnLama = new JSpinner(new SpinnerNumberModel(1, 1, 365, 1));
        lblEstimasi = new JLabel("-");
        lblEstimasi.setFont(lblEstimasi.getFont().deriveFont(Font.BOLD, 14f));
        lblEstimasi.setForeground(new Color(46, 125, 50));

        tambahBaris(form, 0, "Pelanggan", cmbPelanggan);
        tambahBaris(form, 1, "Mobil (tersedia)", cmbMobil);
        tambahBaris(form, 2, "Tanggal Pinjam (dd-MM-yyyy)", txtTanggal);
        tambahBaris(form, 3, "Lama Sewa (hari)", spnLama);
        tambahBaris(form, 4, "Estimasi Biaya", lblEstimasi);

        JPanel tombolForm = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnPinjam = buatTombol("Proses Peminjaman", new Color(46, 125, 50));
        JButton btnBatal = buatTombol("Bersihkan", Color.GRAY);
        tombolForm.add(btnPinjam);
        tombolForm.add(btnBatal);
        tambahBaris(form, 5, "", tombolForm);

        // ---------- Tabel transaksi ----------
        model = buatModelTabel(new String[]{"ID", "Pelanggan", "Mobil", "Tgl Pinjam", "Lama",
            "Rencana Kembali", "Biaya Sewa", "Tgl Kembali", "Denda", "Status"});
        tabel = buatTabel(model);

        JPanel tombolTabel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnKembali = buatTombol("Pengembalian Mobil", WARNA_UTAMA);
        JButton btnStruk = buatTombol("Lihat Struk", new Color(239, 108, 0));
        JButton btnHapus = buatTombol("Hapus Riwayat", new Color(198, 40, 40));
        lblPendapatan = new JLabel();
        lblPendapatan.setFont(lblPendapatan.getFont().deriveFont(Font.BOLD));
        tombolTabel.add(btnKembali);
        tombolTabel.add(btnStruk);
        tombolTabel.add(btnHapus);
        tombolTabel.add(new JLabel("     "));
        tombolTabel.add(lblPendapatan);

        JPanel panelTabel = new JPanel(new BorderLayout());
        panelTabel.setBorder(BorderFactory.createTitledBorder("Riwayat Transaksi"));
        panelTabel.add(new JScrollPane(tabel), BorderLayout.CENTER);
        panelTabel.add(tombolTabel, BorderLayout.SOUTH);

        add(form, BorderLayout.NORTH);
        add(panelTabel, BorderLayout.CENTER);

        // ---------- Event ----------
        btnPinjam.addActionListener(e -> prosesPinjam());
        btnBatal.addActionListener(e -> refresh());
        btnKembali.addActionListener(e -> prosesKembali());
        btnStruk.addActionListener(e -> lihatStruk());
        btnHapus.addActionListener(e -> hapusRiwayat());
        cmbMobil.addActionListener(e -> hitungEstimasi());
        spnLama.addChangeListener(e -> hitungEstimasi());
    }

    /** Memuat ulang combo box & tabel (dipanggil setiap tab Transaksi dibuka). */
    @Override
    public void refresh() {
        cmbPelanggan.removeAllItems();
        for (Pelanggan p : pelangganController.getSemuaPelanggan()) {
            cmbPelanggan.addItem(p);
        }
        cmbMobil.removeAllItems();
        for (Kendaraan k : controller.getMobilTersedia()) {
            cmbMobil.addItem(k);
        }
        txtTanggal.setText(Format.tanggal(LocalDate.now()));
        spnLama.setValue(1);
        hitungEstimasi();
        tampilkanTabel();
    }

    private void tampilkanTabel() {
        model.setRowCount(0);
        for (Peminjaman p : controller.getSemuaPeminjaman()) {
            model.addRow(new Object[]{
                p.getId(),
                p.getPelanggan().getNama(),
                p.getMobil().getMerk() + " (" + p.getMobil().getPlatNomor() + ")",
                Format.tanggal(p.getTanggalPinjam()),
                p.getLamaSewa() + " hari",
                Format.tanggal(p.getTanggalRencanaKembali()),
                Format.rupiah(p.getBiayaSewa()),
                Format.tanggal(p.getTanggalKembali()),
                Format.rupiah(p.getDenda()),
                p.getStatus()
            });
        }
        lblPendapatan.setText("Total Pendapatan (selesai): " + Format.rupiah(controller.getTotalPendapatan()));
    }

    /** Polymorphism: hitungBiayaSewa() otomatis memakai rumus Reguler atau Premium. */
    private void hitungEstimasi() {
        Kendaraan mobil = (Kendaraan) cmbMobil.getSelectedItem();
        if (mobil == null) {
            lblEstimasi.setText("Tidak ada mobil tersedia");
            return;
        }
        int lama = (Integer) spnLama.getValue();
        lblEstimasi.setText(Format.rupiah(mobil.hitungBiayaSewa(lama)) + "   (" + mobil.getKeteranganTarif() + ")");
    }

    private void prosesPinjam() {
        try {
            Peminjaman p = controller.pinjam(
                    (Pelanggan) cmbPelanggan.getSelectedItem(),
                    (Kendaraan) cmbMobil.getSelectedItem(),
                    txtTanggal.getText(),
                    (Integer) spnLama.getValue());
            tampilkanStruk(p);
            refresh();
        } catch (ValidasiException ex) {
            pesanError(ex.getMessage());
        }
    }

    private void prosesKembali() {
        String id = getIdTerpilih(tabel);
        if (id == null) {
            pesanError("Pilih transaksi di tabel terlebih dahulu!");
            return;
        }
        Peminjaman p = controller.cariById(id);
        if (p != null && !p.isAktif()) {
            pesanError("Transaksi " + id + " sudah selesai.");
            return;
        }
        String tgl = JOptionPane.showInputDialog(this,
                "Masukkan tanggal pengembalian (dd-MM-yyyy):\nRencana kembali: "
                + Format.tanggal(p.getTanggalRencanaKembali()),
                Format.tanggal(LocalDate.now()));
        if (tgl == null) {
            return; // user menekan Cancel
        }
        try {
            Peminjaman hasil = controller.kembalikan(id, tgl);
            tampilkanStruk(hasil);
            refresh();
        } catch (ValidasiException ex) {
            pesanError(ex.getMessage());
        }
    }

    private void lihatStruk() {
        String id = getIdTerpilih(tabel);
        if (id == null) {
            pesanError("Pilih transaksi di tabel terlebih dahulu!");
            return;
        }
        tampilkanStruk(controller.cariById(id));
    }

    private void hapusRiwayat() {
        String id = getIdTerpilih(tabel);
        if (id == null) {
            pesanError("Pilih transaksi di tabel terlebih dahulu!");
            return;
        }
        if (!konfirmasi("Hapus riwayat transaksi " + id + "?")) {
            return;
        }
        try {
            controller.hapus(id);
            pesanInfo("Riwayat transaksi berhasil dihapus.");
            refresh();
        } catch (ValidasiException ex) {
            pesanError(ex.getMessage());
        }
    }

    /** Menampilkan struk transaksi dalam dialog. */
    private void tampilkanStruk(Peminjaman p) {
        StringBuilder sb = new StringBuilder();
        sb.append("=========================================\n");
        sb.append("          STRUK RENTAL MOBIL TRPL        \n");
        sb.append("=========================================\n");
        sb.append(String.format("%-16s: %s%n", "No. Transaksi", p.getId()));
        sb.append(String.format("%-16s: %s%n", "Pelanggan", p.getPelanggan().getNama()));
        sb.append(String.format("%-16s: %s%n", "No. HP", p.getPelanggan().getNoHp()));
        sb.append(String.format("%-16s: %s%n", "Mobil", p.getMobil().getMerk()));
        sb.append(String.format("%-16s: %s%n", "Plat / Jenis", p.getMobil().getPlatNomor() + " / " + p.getMobil().getJenis()));
        sb.append("-----------------------------------------\n");
        sb.append(String.format("%-16s: %s%n", "Tgl Pinjam", Format.tanggal(p.getTanggalPinjam())));
        sb.append(String.format("%-16s: %d hari%n", "Lama Sewa", p.getLamaSewa()));
        sb.append(String.format("%-16s: %s%n", "Rencana Kembali", Format.tanggal(p.getTanggalRencanaKembali())));
        sb.append(String.format("%-16s: %s%n", "Tgl Kembali", Format.tanggal(p.getTanggalKembali())));
        sb.append("-----------------------------------------\n");
        sb.append(String.format("%-16s: %s%n", "Biaya Sewa", Format.rupiah(p.getBiayaSewa())));
        if (p.getTanggalKembali() != null) {
            sb.append(String.format("%-16s: %s (%d hari)%n", "Denda", Format.rupiah(p.getDenda()),
                    p.hitungHariTerlambat(p.getTanggalKembali())));
        }
        sb.append(String.format("%-16s: %s%n", "TOTAL BAYAR", Format.rupiah(p.getTotalBayar())));
        sb.append(String.format("%-16s: %s%n", "Status", p.getStatus()));
        sb.append("=========================================\n");
        sb.append("     Terima kasih atas kepercayaan Anda  \n");

        JTextArea area = new JTextArea(sb.toString());
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        area.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(area), "Struk Transaksi",
                JOptionPane.PLAIN_MESSAGE);
    }
}
