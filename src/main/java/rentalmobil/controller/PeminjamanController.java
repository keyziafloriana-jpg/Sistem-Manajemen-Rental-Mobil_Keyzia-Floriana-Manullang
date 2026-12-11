package rentalmobil.controller;

import java.time.LocalDate;
import java.util.List;
import rentalmobil.dao.MobilDAO;
import rentalmobil.dao.PeminjamanDAO;
import rentalmobil.exception.ValidasiException;
import rentalmobil.model.Kendaraan;
import rentalmobil.model.Pelanggan;
import rentalmobil.model.Peminjaman;
import rentalmobil.util.Format;

/** CONTROLLER untuk transaksi peminjaman dan pengembalian mobil. */
public class PeminjamanController {

    private final PeminjamanDAO dao = new PeminjamanDAO();
    private final MobilDAO mobilDAO = new MobilDAO();

    public List<Peminjaman> getSemuaPeminjaman() { return dao.getAll(); }
    public double getTotalPendapatan() { return dao.getTotalPendapatan(); }
    public Peminjaman cariById(String id) { return dao.cariById(id); }

    /** Proses peminjaman mobil baru, mengembalikan objek transaksi yang dibuat. */
    public Peminjaman pinjam(Pelanggan pelanggan, Kendaraan mobil, String tglTeks, int lamaSewa)
            throws ValidasiException {
        if (pelanggan == null) {
            throw new ValidasiException("Pilih pelanggan terlebih dahulu!");
        }
        if (mobil == null) {
            throw new ValidasiException("Pilih mobil terlebih dahulu!");
        }
        if (!mobil.isTersedia()) {
            throw new ValidasiException("Mobil " + mobil.getMerk() + " sedang dipinjam!");
        }
        if (lamaSewa < 1) {
            throw new ValidasiException("Lama sewa minimal 1 hari!");
        }
        LocalDate tglPinjam = Format.parseTanggal(tglTeks);
        if (tglPinjam == null) {
            throw new ValidasiException("Format tanggal salah! Gunakan dd-MM-yyyy (contoh: 27-11-2026)");
        }

        Peminjaman transaksi = new Peminjaman(dao.buatIdBaru("TR"), pelanggan, mobil, tglPinjam, lamaSewa);
        mobil.setTersedia(false); // mobil berubah status menjadi dipinjam
        dao.tambah(transaksi);
        return transaksi;
    }

    /** Proses pengembalian mobil. */
    public Peminjaman kembalikan(String idTransaksi, String tglTeks) throws ValidasiException {
        Peminjaman p = dao.cariById(idTransaksi);
        if (p == null) {
            throw new ValidasiException("Pilih transaksi di tabel terlebih dahulu!");
        }
        if (!p.isAktif()) {
            throw new ValidasiException("Transaksi " + idTransaksi + " sudah selesai (mobil sudah dikembalikan).");
        }
        LocalDate tglKembali = Format.parseTanggal(tglTeks);
        if (tglKembali == null) {
            throw new ValidasiException("Format tanggal salah! Gunakan dd-MM-yyyy");
        }
        if (tglKembali.isBefore(p.getTanggalPinjam())) {
            throw new ValidasiException("Tanggal kembali tidak boleh sebelum tanggal pinjam!");
        }
        p.prosesPengembalian(tglKembali);
        dao.ubah(p);
        return p;
    }

    /** Hapus riwayat transaksi (hanya yang sudah selesai). */
    public void hapus(String idTransaksi) throws ValidasiException {
        Peminjaman p = dao.cariById(idTransaksi);
        if (p == null) {
            throw new ValidasiException("Pilih transaksi di tabel terlebih dahulu!");
        }
        if (p.isAktif()) {
            throw new ValidasiException("Transaksi masih berjalan, kembalikan mobil terlebih dahulu!");
        }
        dao.hapus(idTransaksi);
    }

    public List<Kendaraan> getMobilTersedia() {
        return mobilDAO.getMobilTersedia();
    }
}
