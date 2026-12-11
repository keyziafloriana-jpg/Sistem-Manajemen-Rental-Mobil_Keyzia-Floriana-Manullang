package rentalmobil.dao;

import java.util.ArrayList;
import java.util.List;
import rentalmobil.database.Database;
import rentalmobil.model.Kendaraan;

/** DAO (Data Access Object) untuk data mobil. */
public class MobilDAO extends BaseDAO<Kendaraan> {

    @Override
    protected List<Kendaraan> getList() {
        return Database.getInstance().getDaftarMobil();
    }

    /** Method tambahan khusus mobil: hanya mobil yang tersedia. */
    public List<Kendaraan> getMobilTersedia() {
        List<Kendaraan> hasil = new ArrayList<>();
        for (Kendaraan k : getList()) {
            if (k.isTersedia()) {
                hasil.add(k);
            }
        }
        return hasil;
    }

    /** Cari mobil berdasarkan kata kunci merk atau plat nomor. */
    public List<Kendaraan> cari(String kataKunci) {
        String kunci = kataKunci.toLowerCase();
        List<Kendaraan> hasil = new ArrayList<>();
        for (Kendaraan k : getList()) {
            if (k.getMerk().toLowerCase().contains(kunci)
                    || k.getPlatNomor().toLowerCase().contains(kunci)
                    || k.getId().toLowerCase().contains(kunci)) {
                hasil.add(k);
            }
        }
        return hasil;
    }
}
