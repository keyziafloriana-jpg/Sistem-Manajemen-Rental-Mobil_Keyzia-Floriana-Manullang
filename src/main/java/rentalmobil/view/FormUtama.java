package rentalmobil.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import rentalmobil.model.Admin;

/** VIEW: jendela utama berisi tab menu Data Mobil, Pelanggan, dan Transaksi. */
public class FormUtama extends JFrame {

    private final Admin admin;
    private JTabbedPane tabMenu;

    public FormUtama(Admin admin) {
        this.admin = admin;
        initComponents();
    }

    private void initComponents() {
        setTitle("Sistem Peminjaman Rental Mobil");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);

        // ---------- Header ----------
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(25, 118, 210));
        header.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));
        JLabel lblJudul = new JLabel("SISTEM PEMINJAMAN RENTAL MOBIL");
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblJudul.setForeground(Color.WHITE);
        JLabel lblUser = new JLabel("Login: " + admin.getNama() + " (" + admin.getPeran() + ")");
        lblUser.setForeground(Color.WHITE);
        header.add(lblJudul, BorderLayout.WEST);
        header.add(lblUser, BorderLayout.EAST);

        // ---------- Menu Bar ----------
        JMenuBar menuBar = new JMenuBar();
        JMenu menuFile = new JMenu("File");
        JMenuItem itemLogout = new JMenuItem("Logout");
        JMenuItem itemKeluar = new JMenuItem("Keluar");
        menuFile.add(itemLogout);
        menuFile.addSeparator();
        menuFile.add(itemKeluar);
        JMenu menuBantuan = new JMenu("Bantuan");
        JMenuItem itemTentang = new JMenuItem("Tentang Aplikasi");
        menuBantuan.add(itemTentang);
        menuBar.add(menuFile);
        menuBar.add(menuBantuan);
        setJMenuBar(menuBar);

        // ---------- Tab menu (panel-panel) ----------
        tabMenu = new JTabbedPane();
        tabMenu.addTab("  Data Mobil  ", new PanelMobil());
        tabMenu.addTab("  Data Pelanggan  ", new PanelPelanggan());
        tabMenu.addTab("  Transaksi Peminjaman  ", new PanelPeminjaman());

        // Polymorphism via interface: semua panel dipanggil refresh() tanpa peduli class aslinya
        tabMenu.addChangeListener(e -> {
            Component c = tabMenu.getSelectedComponent();
            if (c instanceof Refreshable) {
                ((Refreshable) c).refresh();
            }
        });

        getContentPane().add(header, BorderLayout.NORTH);
        getContentPane().add(tabMenu, BorderLayout.CENTER);

        // ---------- Event menu ----------
        itemLogout.addActionListener(e -> {
            if (JOptionPane.showConfirmDialog(this, "Yakin ingin logout?", "Logout",
                    JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                new FormLogin().setVisible(true);
                dispose();
            }
        });
        itemKeluar.addActionListener(e -> System.exit(0));
        itemTentang.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Sistem Peminjaman Rental Mobil\n"
                + "Project Pemrograman Berorientasi Objek 2\n"
                + "Prodi TRPL - Semester 3\n\n"
                + "Konsep: Class & Object, Encapsulation, Inheritance,\n"
                + "Polymorphism, Abstract Class, Interface, Exception,\n"
                + "Collection (ArrayList), GUI Swing, dan pola MVC + DAO.",
                "Tentang", JOptionPane.INFORMATION_MESSAGE));
    }
}
