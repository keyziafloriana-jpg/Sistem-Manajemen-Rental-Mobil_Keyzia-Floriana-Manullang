package rentalmobil.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import rentalmobil.controller.LoginController;
import rentalmobil.exception.ValidasiException;
import rentalmobil.model.Admin;

/** VIEW: form login admin. Login default -> admin / admin123 */
public class FormLogin extends JFrame {

    private final LoginController controller = new LoginController();
    private JTextField txtUsername;
    private JPasswordField txtPassword;

    public FormLogin() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Login - Sistem Rental Mobil");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JLabel lblJudul = new JLabel("RENTAL MOBIL TRPL", SwingConstants.CENTER);
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblJudul.setForeground(Color.WHITE);
        JLabel lblSub = new JLabel("Silakan login sebagai admin", SwingConstants.CENTER);
        lblSub.setForeground(Color.WHITE);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(25, 118, 210));
        header.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        header.add(lblJudul, BorderLayout.CENTER);
        header.add(lblSub, BorderLayout.SOUTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(20, 30, 10, 30));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.fill = GridBagConstraints.HORIZONTAL;

        txtUsername = new JTextField(18);
        txtPassword = new JPasswordField(18);

        c.gridx = 0; c.gridy = 0; form.add(new JLabel("Username"), c);
        c.gridx = 1; form.add(txtUsername, c);
        c.gridx = 0; c.gridy = 1; form.add(new JLabel("Password"), c);
        c.gridx = 1; form.add(txtPassword, c);

        JButton btnLogin = new JButton("LOGIN");
        btnLogin.setBackground(new Color(25, 118, 210));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFont(btnLogin.getFont().deriveFont(Font.BOLD));
        c.gridx = 1; c.gridy = 2; form.add(btnLogin, c);

        JLabel lblInfo = new JLabel("Default: admin / admin123", SwingConstants.CENTER);
        lblInfo.setForeground(Color.GRAY);
        lblInfo.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        getContentPane().add(header, BorderLayout.NORTH);
        getContentPane().add(form, BorderLayout.CENTER);
        getContentPane().add(lblInfo, BorderLayout.SOUTH);

        btnLogin.addActionListener(e -> prosesLogin());
        txtPassword.addActionListener(e -> prosesLogin()); // tekan Enter untuk login
        getRootPane().setDefaultButton(btnLogin);

        pack();
        setLocationRelativeTo(null); // tampil di tengah layar
    }

    private void prosesLogin() {
        try {
            Admin admin = controller.login(txtUsername.getText(), new String(txtPassword.getPassword()));
            new FormUtama(admin).setVisible(true);
            dispose(); // tutup form login
        } catch (ValidasiException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Login Gagal", JOptionPane.ERROR_MESSAGE);
            txtPassword.setText("");
            txtPassword.requestFocus();
        }
    }
}
