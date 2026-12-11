package rentalmobil.view;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/**
 * ABSTRACT CLASS untuk semua panel menu.
 * Berisi method bantu yang dipakai bersama (Inheritance -> tidak menulis ulang kode).
 */
public abstract class BasePanel extends JPanel implements Refreshable {

    protected static final Color WARNA_UTAMA = new Color(25, 118, 210);

    /** Membuat panel form dengan judul berbingkai. */
    protected JPanel buatPanelForm(String judul) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder(judul));
        return panel;
    }

    /** Menambahkan satu baris "Label : Komponen" pada panel form. */
    protected void tambahBaris(JPanel panel, int baris, String label, Component komponen) {
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 6, 4, 6);
        c.anchor = GridBagConstraints.WEST;
        c.gridx = 0;
        c.gridy = baris;
        panel.add(new JLabel(label), c);

        c.gridx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        panel.add(komponen, c);
    }

    /** Membuat tombol berwarna. */
    protected JButton buatTombol(String teks, Color warna) {
        JButton btn = new JButton(teks);
        btn.setBackground(warna);
        btn.setForeground(Color.WHITE);
        btn.setFont(btn.getFont().deriveFont(Font.BOLD));
        btn.setFocusPainted(false);
        return btn;
    }

    /** Model tabel yang tidak bisa diedit langsung di sel. */
    protected DefaultTableModel buatModelTabel(String[] kolom) {
        return new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    protected JTable buatTabel(DefaultTableModel model) {
        JTable tabel = new JTable(model);
        tabel.setRowHeight(24);
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.getTableHeader().setReorderingAllowed(false);
        tabel.setAutoCreateRowSorter(true);
        return tabel;
    }

    /** Mengambil nilai kolom pertama (ID) dari baris yang dipilih. */
    protected String getIdTerpilih(JTable tabel) {
        int baris = tabel.getSelectedRow();
        if (baris < 0) {
            return null;
        }
        int barisModel = tabel.convertRowIndexToModel(baris); // aman walau tabel di-sort
        return tabel.getModel().getValueAt(barisModel, 0).toString();
    }

    protected void pesanInfo(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    protected void pesanError(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }

    protected boolean konfirmasi(String pesan) {
        return JOptionPane.showConfirmDialog(this, pesan, "Konfirmasi",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }
}
