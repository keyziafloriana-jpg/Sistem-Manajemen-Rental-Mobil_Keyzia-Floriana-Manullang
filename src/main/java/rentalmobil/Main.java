package rentalmobil;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import rentalmobil.view.FormLogin;

/**
 * Class utama (entry point) aplikasi Sistem Peminjaman Rental Mobil.
 * Jalankan class ini (Shift+F6) atau Run Project (F6) di NetBeans.
 */
public class Main {

    public static void main(String[] args) {
        // Mengatur tampilan (Look and Feel) agar lebih modern
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            System.out.println("Look and Feel Nimbus tidak tersedia, memakai default.");
        }

        // Menampilkan form login di Event Dispatch Thread (aturan Swing)
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new FormLogin().setVisible(true);
            }
        });
    }
}
