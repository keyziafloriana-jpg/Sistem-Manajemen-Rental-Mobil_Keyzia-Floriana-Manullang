package rentalmobil.exception;

/**
 * CUSTOM EXCEPTION: dilempar (throw) ketika input tidak valid
 * atau aturan bisnis dilanggar, misalnya mobil sedang dipinjam.
 * Ditangkap (catch) di View lalu ditampilkan sebagai pesan error.
 */
public class ValidasiException extends Exception {

    private static final long serialVersionUID = 1L;

    public ValidasiException(String pesan) {
        super(pesan);
    }
}
