package rentalmobil.controller;

import java.time.LocalDate;
import java.util.List;
import rentalmobil.dao.MobilDAO;
import rentalmobil.exception.ValidasiException;
import rentalmobil.model.Kendaraan;
import rentalmobil.model.MobilPremium;
import rentalmobil.model.MobilReguler;

/**
 * CONTROLLER (pola MVC): penghubung View (form) dengan Model/DAO.
 * Semua validasi input dilakukan di sini.
 */
public class MobilController {

    private final MobilDAO dao = new MobilDAO();

    public List<Kendaraan> getSemuaMobil() { return dao.getAll(); }
    public List<Kendaraan> getMobilTersedia() { return dao.getMobilTersedia(); }
    public List<Kendaraan> cari(String kunci) { return dao.cari(kunci); }
    public String getIdBaru() { return dao.buatIdBaru("MB"); }

    public void tambah(String jenis, String merk, String plat, String tahunTeks, String hargaTeks)
            throws ValidasiException {
        validasi(merk, plat);
        int tahun = parseTahun(tahunTeks);
        double harga = parseHarga(hargaTeks);
        cekPlatGanda(plat, null);

        Kendaraan mobil;
        // Objek yang dibuat tergantung pilihan jenis -> Polymorphism
        if ("Premium".equals(jenis)) {
            mobil = new MobilPremium(dao.buatIdBaru("MB"), merk.trim(), plat.trim().toUpperCase(), tahun, harga);
        } else {
            mobil = new MobilReguler(dao.buatIdBaru("MB"), merk.trim(), plat.trim().toUpperCase(), tahun, harga);
        }
        dao.tambah(mobil);
    }

    public void ubah(String id, String jenis, String merk, String plat, String tahunTeks, String hargaTeks)
            throws ValidasiException {
        Kendaraan mobil = dao.cariById(id);
        if (mobil == null) {
            throw new ValidasiException("Pilih data mobil di tabel terlebih dahulu!");
        }
        validasi(merk, plat);
        if (!mobil.getJenis().equals(jenis)) {
            throw new ValidasiException("Jenis mobil tidak dapat diubah.\nHapus lalu tambahkan sebagai mobil baru.");
        }
        int tahun = parseTahun(tahunTeks);
        double harga = parseHarga(hargaTeks);
        cekPlatGanda(plat, id);

        // Ubah objek yang sama agar data transaksi ikut ter-update
        mobil.setMerk(merk.trim());
        mobil.setPlatNomor(plat.trim().toUpperCase());
        mobil.setTahun(tahun);
        mobil.setHargaPerHari(harga);
        dao.ubah(mobil);
    }

    public void hapus(String id) throws ValidasiException {
        Kendaraan mobil = dao.cariById(id);
        if (mobil == null) {
            throw new ValidasiException("Pilih data mobil di tabel terlebih dahulu!");
        }
        if (!mobil.isTersedia()) {
            throw new ValidasiException("Mobil sedang dipinjam, tidak bisa dihapus!");
        }
        dao.hapus(id);
    }

    // ===== Method bantu validasi (private) =====
    private void validasi(String merk, String plat) throws ValidasiException {
        if (merk.trim().isEmpty() || plat.trim().isEmpty()) {
            throw new ValidasiException("Merk dan plat nomor wajib diisi!");
        }
    }

    private int parseTahun(String teks) throws ValidasiException {
        try {
            int tahun = Integer.parseInt(teks.trim());
            int tahunIni = LocalDate.now().getYear();
            if (tahun < 1990 || tahun > tahunIni + 1) {
                throw new ValidasiException("Tahun harus antara 1990 - " + (tahunIni + 1));
            }
            return tahun;
        } catch (NumberFormatException e) {
            throw new ValidasiException("Tahun harus berupa angka!");
        }
    }

    private double parseHarga(String teks) throws ValidasiException {
        try {
            double harga = Double.parseDouble(teks.trim().replace(".", ""));
            if (harga <= 0) {
                throw new ValidasiException("Harga sewa harus lebih dari 0!");
            }
            return harga;
        } catch (NumberFormatException e) {
            throw new ValidasiException("Harga sewa harus berupa angka! (contoh: 350000)");
        }
    }

    private void cekPlatGanda(String plat, String idDikecualikan) throws ValidasiException {
        for (Kendaraan k : dao.getAll()) {
            if (k.getPlatNomor().equalsIgnoreCase(plat.trim()) && !k.getId().equals(idDikecualikan)) {
                throw new ValidasiException("Plat nomor " + plat + " sudah terdaftar!");
            }
        }
    }
}
