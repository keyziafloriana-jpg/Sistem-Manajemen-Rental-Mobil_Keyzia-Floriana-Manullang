package rentalmobil.model;

/**
 * INHERITANCE: Admin adalah turunan dari Orang, punya username & password.
 */
public class Admin extends Orang {

    private static final long serialVersionUID = 1L;

    private String username;
    private String password;

    public Admin(String id, String nama, String noHp, String username, String password) {
        super(id, nama, noHp);
        this.username = username;
        this.password = password;
    }

    @Override
    public String getPeran() {
        return "Admin";
    }

    public String getUsername() { return username; }

    /** Password tidak diberi getter agar aman, cukup dicek lewat method ini. */
    public boolean cekPassword(String input) {
        return password.equals(input);
    }
}
