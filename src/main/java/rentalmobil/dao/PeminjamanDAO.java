package rentalmobil.dao;

import java.util.List;
import rentalmobil.database.Database;
import rentalmobil.model.Peminjaman;

/** DAO untuk data transaksi peminjaman. */
public class PeminjamanDAO extends BaseDAO<Peminjaman> {

    @Override
    protected List<Peminjaman> getList() {
        return Database.getInstance().getDaftarPeminjaman();
    }

    /** Cek apakah pelanggan masih punya pinjaman yang belum dikembalikan. */
    public boolean pelangganMasihMeminjam(String idPelanggan) {
        for (Peminjaman p : getList()) {
            if (p.isAktif() && p.getPelanggan().getId().equals(idPelanggan)) {
                return true;
            }
        }
        return false;
    }

    /** Total pendapatan dari transaksi yang sudah selesai. */
    public double getTotalPendapatan() {
        double total = 0;
        for (Peminjaman p : getList()) {
            if (!p.isAktif()) {
                total += p.getTotalBayar();
            }
        }
        return total;
    }
}
