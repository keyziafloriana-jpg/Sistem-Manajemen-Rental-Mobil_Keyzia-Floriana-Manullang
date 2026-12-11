package rentalmobil.dao;

import java.util.List;

/**
 * INTERFACE + GENERIC: kontrak operasi CRUD (Create, Read, Update, Delete)
 * yang berlaku untuk tipe data apa pun (T).
 */
public interface CrudDAO<T> {
    void tambah(T data);
    void ubah(T data);
    void hapus(String id);
    T cariById(String id);
    List<T> getAll();
}
