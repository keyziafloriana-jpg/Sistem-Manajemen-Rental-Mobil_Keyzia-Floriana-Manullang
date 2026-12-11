package rentalmobil.dao;

import java.util.ArrayList;
import java.util.List;
import rentalmobil.database.Database;
import rentalmobil.model.Identitas;

/**
 * ABSTRACT CLASS + GENERIC: implementasi CRUD umum supaya tidak menulis
 * kode yang sama berulang-ulang di MobilDAO, PelangganDAO, dan PeminjamanDAO.
 * T harus class yang mengimplementasikan interface Identitas (punya getId()).
 */
public abstract class BaseDAO<T extends Identitas> implements CrudDAO<T> {

    /** Tiap turunan menentukan list mana yang dipakai. */
    protected abstract List<T> getList();

    protected void simpanKeFile() {
        Database.getInstance().simpan();
    }

    @Override
    public void tambah(T data) {
        getList().add(data);
        simpanKeFile();
    }

    @Override
    public void ubah(T data) {
        List<T> list = getList();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId().equals(data.getId())) {
                list.set(i, data);
                break;
            }
        }
        simpanKeFile();
    }

    @Override
    public void hapus(String id) {
        List<T> list = getList();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId().equals(id)) {
                list.remove(i);
                break;
            }
        }
        simpanKeFile();
    }

    @Override
    public T cariById(String id) {
        for (T item : getList()) {
            if (item.getId().equals(id)) {
                return item;
            }
        }
        return null;
    }

    @Override
    public List<T> getAll() {
        return new ArrayList<>(getList()); // salinan agar list asli aman
    }

    /** Membuat ID otomatis, contoh: prefix "MB" -> MB006 */
    public String buatIdBaru(String prefix) {
        int max = 0;
        for (T item : getList()) {
            try {
                int angka = Integer.parseInt(item.getId().substring(prefix.length()));
                if (angka > max) {
                    max = angka;
                }
            } catch (NumberFormatException | StringIndexOutOfBoundsException e) {
                // abaikan ID yang formatnya berbeda
            }
        }
        return String.format("%s%03d", prefix, max + 1);
    }
}
