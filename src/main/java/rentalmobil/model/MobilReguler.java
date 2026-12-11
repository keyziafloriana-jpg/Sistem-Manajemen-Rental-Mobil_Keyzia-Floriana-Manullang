package rentalmobil.model;

/**
 * INHERITANCE: MobilReguler adalah turunan (extends) dari Kendaraan.
 * Aturan tarif: harga x hari, diskon 10% jika sewa >= 7 hari.
 */
public class MobilReguler extends Kendaraan {

    private static final long serialVersionUID = 1L;
    public static final double DISKON_MINGGUAN = 0.10;

    public MobilReguler(String id, String merk, String platNomor, int tahun, double hargaPerHari) {
        super(id, merk, platNomor, tahun, hargaPerHari); // memanggil constructor parent
    }

    @Override
    public String getJenis() {
        return "Reguler";
    }

    // OVERRIDING (Polymorphism)
    @Override
    public double hitungBiayaSewa(int lamaHari) {
        double total = getHargaPerHari() * lamaHari;
        if (lamaHari >= 7) {
            total = total - (total * DISKON_MINGGUAN);
        }
        return total;
    }

    @Override
    public String getKeteranganTarif() {
        return "Reguler: harga x hari, diskon 10% jika sewa >= 7 hari";
    }
}
