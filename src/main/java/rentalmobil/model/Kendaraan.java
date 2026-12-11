package rentalmobil.model;

import java.io.Serializable;

/**
 * ABSTRACT CLASS: kerangka umum untuk semua jenis mobil.
 * Tidak bisa dibuat objeknya secara langsung (new Kendaraan() -> error),
 * harus melalui class turunannya: MobilReguler atau MobilPremium.
 *
 * Konsep OOP: Abstraction, Encapsulation (atribut private + getter/setter).
 */
public abstract class Kendaraan implements Identitas, Serializable {

    private static final long serialVersionUID = 1L;

    // ENCAPSULATION: atribut dibuat private
    private String id;
    private String merk;
    private String platNomor;
    private int tahun;
    private double hargaPerHari;
    private boolean tersedia;

    public Kendaraan(String id, String merk, String platNomor, int tahun, double hargaPerHari) {
        this.id = id;
        this.merk = merk;
        this.platNomor = platNomor;
        this.tahun = tahun;
        this.hargaPerHari = hargaPerHari;
        this.tersedia = true; // mobil baru otomatis tersedia
    }

    /** ABSTRACT METHOD: wajib di-override oleh class turunan. */
    public abstract String getJenis();

    /**
     * ABSTRACT METHOD: cara menghitung biaya sewa berbeda tiap jenis mobil.
     * Inilah yang membuat POLYMORPHISM terjadi.
     */
    public abstract double hitungBiayaSewa(int lamaHari);

    /** Keterangan aturan biaya (untuk ditampilkan di form). */
    public abstract String getKeteranganTarif();

    // ===== Getter & Setter =====
    @Override
    public String getId() { return id; }

    public String getMerk() { return merk; }
    public void setMerk(String merk) { this.merk = merk; }

    public String getPlatNomor() { return platNomor; }
    public void setPlatNomor(String platNomor) { this.platNomor = platNomor; }

    public int getTahun() { return tahun; }
    public void setTahun(int tahun) { this.tahun = tahun; }

    public double getHargaPerHari() { return hargaPerHari; }
    public void setHargaPerHari(double hargaPerHari) { this.hargaPerHari = hargaPerHari; }

    public boolean isTersedia() { return tersedia; }
    public void setTersedia(boolean tersedia) { this.tersedia = tersedia; }

    /** Dipakai JComboBox untuk menampilkan teks pilihan. */
    @Override
    public String toString() {
        return id + " - " + merk + " (" + platNomor + ") [" + getJenis() + "]";
    }
}
