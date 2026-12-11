package rentalmobil.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Class transaksi peminjaman.
 * Konsep OOP: ASSOCIATION / AGGREGATION -> Peminjaman "memiliki" objek
 * Pelanggan dan objek Kendaraan.
 */
public class Peminjaman implements Identitas, Serializable {

    private static final long serialVersionUID = 1L;

    public static final String STATUS_DIPINJAM = "Dipinjam";
    public static final String STATUS_SELESAI = "Selesai";

    private String id;
    private Pelanggan pelanggan;   // relasi ke objek Pelanggan
    private Kendaraan mobil;       // relasi ke objek Kendaraan (bisa Reguler/Premium)
    private LocalDate tanggalPinjam;
    private int lamaSewa;
    private double biayaSewa;
    private LocalDate tanggalKembali; // null jika belum dikembalikan
    private double denda;
    private String status;

    public Peminjaman(String id, Pelanggan pelanggan, Kendaraan mobil,
                      LocalDate tanggalPinjam, int lamaSewa) {
        this.id = id;
        this.pelanggan = pelanggan;
        this.mobil = mobil;
        this.tanggalPinjam = tanggalPinjam;
        this.lamaSewa = lamaSewa;
        // POLYMORPHISM: method yang terpanggil tergantung objek aslinya
        this.biayaSewa = mobil.hitungBiayaSewa(lamaSewa);
        this.status = STATUS_DIPINJAM;
        this.denda = 0;
    }

    /** Tanggal seharusnya mobil dikembalikan. */
    public LocalDate getTanggalRencanaKembali() {
        return tanggalPinjam.plusDays(lamaSewa);
    }

    /** Menghitung jumlah hari keterlambatan terhadap tanggal tertentu. */
    public long hitungHariTerlambat(LocalDate tglKembali) {
        long telat = ChronoUnit.DAYS.between(getTanggalRencanaKembali(), tglKembali);
        return telat > 0 ? telat : 0;
    }

    /** Denda = hari terlambat x harga sewa per hari mobil. */
    public double hitungDenda(LocalDate tglKembali) {
        return hitungHariTerlambat(tglKembali) * mobil.getHargaPerHari();
    }

    /** Proses pengembalian mobil. */
    public void prosesPengembalian(LocalDate tglKembali) {
        this.tanggalKembali = tglKembali;
        this.denda = hitungDenda(tglKembali);
        this.status = STATUS_SELESAI;
        this.mobil.setTersedia(true);
    }

    public double getTotalBayar() {
        return biayaSewa + denda;
    }

    public boolean isAktif() {
        return STATUS_DIPINJAM.equals(status);
    }

    @Override
    public String getId() { return id; }
    public Pelanggan getPelanggan() { return pelanggan; }
    public Kendaraan getMobil() { return mobil; }
    public LocalDate getTanggalPinjam() { return tanggalPinjam; }
    public int getLamaSewa() { return lamaSewa; }
    public double getBiayaSewa() { return biayaSewa; }
    public LocalDate getTanggalKembali() { return tanggalKembali; }
    public double getDenda() { return denda; }
    public String getStatus() { return status; }
}
