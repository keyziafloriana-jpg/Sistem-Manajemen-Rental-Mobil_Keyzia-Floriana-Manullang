package rentalmobil.controller;

import java.util.List;
import rentalmobil.dao.PelangganDAO;
import rentalmobil.dao.PeminjamanDAO;
import rentalmobil.exception.ValidasiException;
import rentalmobil.model.Pelanggan;

/** CONTROLLER untuk data pelanggan. */
public class PelangganController {

    private final PelangganDAO dao = new PelangganDAO();
    private final PeminjamanDAO peminjamanDAO = new PeminjamanDAO();

    public List<Pelanggan> getSemuaPelanggan() { return dao.getAll(); }
    public List<Pelanggan> cari(String kunci) { return dao.cari(kunci); }
    public String getIdBaru() { return dao.buatIdBaru("PL"); }

    public void tambah(String nama, String noKtp, String noHp, String alamat) throws ValidasiException {
        validasi(nama, noKtp, noHp, null);
        dao.tambah(new Pelanggan(dao.buatIdBaru("PL"), nama.trim(), noKtp.trim(), noHp.trim(), alamat.trim()));
    }

    public void ubah(String id, String nama, String noKtp, String noHp, String alamat) throws ValidasiException {
        Pelanggan p = dao.cariById(id);
        if (p == null) {
            throw new ValidasiException("Pilih data pelanggan di tabel terlebih dahulu!");
        }
        validasi(nama, noKtp, noHp, id);
        p.setNama(nama.trim());
        p.setNoKtp(noKtp.trim());
        p.setNoHp(noHp.trim());
        p.setAlamat(alamat.trim());
        dao.ubah(p);
    }

    public void hapus(String id) throws ValidasiException {
        if (dao.cariById(id) == null) {
            throw new ValidasiException("Pilih data pelanggan di tabel terlebih dahulu!");
        }
        if (peminjamanDAO.pelangganMasihMeminjam(id)) {
            throw new ValidasiException("Pelanggan masih meminjam mobil, tidak bisa dihapus!");
        }
        dao.hapus(id);
    }

    private void validasi(String nama, String noKtp, String noHp, String idDikecualikan)
            throws ValidasiException {
        if (nama.trim().isEmpty() || noKtp.trim().isEmpty() || noHp.trim().isEmpty()) {
            throw new ValidasiException("Nama, No. KTP, dan No. HP wajib diisi!");
        }
        if (!noKtp.trim().matches("\\d{16}")) {
            throw new ValidasiException("No. KTP harus 16 digit angka!");
        }
        if (!noHp.trim().matches("\\d{10,13}")) {
            throw new ValidasiException("No. HP harus 10 - 13 digit angka!");
        }
        for (Pelanggan p : dao.getAll()) {
            if (p.getNoKtp().equals(noKtp.trim()) && !p.getId().equals(idDikecualikan)) {
                throw new ValidasiException("No. KTP sudah terdaftar atas nama " + p.getNama());
            }
        }
    }
}
