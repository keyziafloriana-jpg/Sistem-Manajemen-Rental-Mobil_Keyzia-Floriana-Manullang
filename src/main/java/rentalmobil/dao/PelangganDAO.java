package rentalmobil.dao;

import java.util.ArrayList;
import java.util.List;
import rentalmobil.database.Database;
import rentalmobil.model.Pelanggan;

/** DAO untuk data pelanggan. */
public class PelangganDAO extends BaseDAO<Pelanggan> {

    @Override
    protected List<Pelanggan> getList() {
        return Database.getInstance().getDaftarPelanggan();
    }

    public List<Pelanggan> cari(String kataKunci) {
        String kunci = kataKunci.toLowerCase();
        List<Pelanggan> hasil = new ArrayList<>();
        for (Pelanggan p : getList()) {
            if (p.getNama().toLowerCase().contains(kunci)
                    || p.getNoKtp().contains(kunci)
                    || p.getId().toLowerCase().contains(kunci)) {
                hasil.add(p);
            }
        }
        return hasil;
    }
}
