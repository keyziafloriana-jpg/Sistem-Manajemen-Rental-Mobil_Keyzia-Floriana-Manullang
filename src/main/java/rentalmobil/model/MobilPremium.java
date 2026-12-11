package rentalmobil.model;

/**
 * INHERITANCE: MobilPremium adalah turunan (extends) dari Kendaraan.
 * Aturan tarif: (harga + asuransi Rp100.000) x hari.
 */
public class MobilPremium extends Kendaraan {

    private static final long serialVersionUID = 1L;
    public static final double ASURANSI_PER_HARI = 100000;

    public MobilPremium(String id, String merk, String platNomor, int tahun, double hargaPerHari) {
        super(id, merk, platNomor, tahun, hargaPerHari);
    }

    @Override
    public String getJenis() {
        return "Premium";
    }

    // OVERRIDING (Polymorphism) - rumus berbeda dengan MobilReguler
    @Override
    public double hitungBiayaSewa(int lamaHari) {
        return (getHargaPerHari() + ASURANSI_PER_HARI) * lamaHari;
    }

    @Override
    public String getKeteranganTarif() {
        return "Premium: (harga + asuransi Rp100.000) x hari";
    }
}
