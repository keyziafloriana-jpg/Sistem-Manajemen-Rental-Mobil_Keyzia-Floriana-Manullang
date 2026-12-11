package rentalmobil.model;

/**
 * INTERFACE: kontrak bahwa setiap data harus memiliki ID unik.
 * Dipakai oleh BaseDAO agar bisa mencari/menghapus data berdasarkan ID
 * tanpa peduli jenis datanya (Mobil, Pelanggan, atau Peminjaman).
 */
public interface Identitas {
    String getId();
}
