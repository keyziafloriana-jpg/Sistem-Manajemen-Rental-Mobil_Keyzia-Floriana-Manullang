package rentalmobil.controller;

import java.util.ArrayList;
import java.util.List;
import rentalmobil.exception.ValidasiException;
import rentalmobil.model.Admin;

/** Controller untuk proses login admin. */
public class LoginController {

    private final List<Admin> daftarAdmin = new ArrayList<>();

    public LoginController() {
        daftarAdmin.add(new Admin("ADM01", "Administrator", "081200000000", "admin", "admin123"));
        daftarAdmin.add(new Admin("ADM02", "Petugas Rental", "081211111111", "petugas", "petugas123"));
    }

    public Admin login(String username, String password) throws ValidasiException {
        if (username.trim().isEmpty() || password.isEmpty()) {
            throw new ValidasiException("Username dan password wajib diisi!");
        }
        for (Admin a : daftarAdmin) {
            if (a.getUsername().equals(username.trim()) && a.cekPassword(password)) {
                return a;
            }
        }
        throw new ValidasiException("Username atau password salah!");
    }
}
