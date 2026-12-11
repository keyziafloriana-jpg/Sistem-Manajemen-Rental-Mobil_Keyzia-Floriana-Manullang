package rentalmobil.database;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import rentalmobil.model.Kendaraan;
import rentalmobil.model.MobilPremium;
import rentalmobil.model.MobilReguler;
import rentalmobil.model.Pelanggan;
import rentalmobil.model.Peminjaman;

/**
 * Penyimpanan data ke FILE (data_rental.dat) menggunakan Serialization,
 * sehingga aplikasi langsung bisa dijalankan TANPA instal MySQL.
 *
 * Konsep: SINGLETON PATTERN -> hanya ada satu objek Database di seluruh aplikasi.
 */
public class Database {

    private static final String NAMA_FILE = "data_rental.dat";
    private static Database instance; // satu-satunya objek

    private DataRental data;

    /** Constructor private: objek tidak bisa dibuat dari luar dengan new. */
    private Database() {
        muat();
    }

    public static Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }

    public List<Kendaraan> getDaftarMobil() { return data.daftarMobil; }
    public List<Pelanggan> getDaftarPelanggan() { return data.daftarPelanggan; }
    public List<Peminjaman> getDaftarPeminjaman() { return data.daftarPeminjaman; }

    /** Menyimpan seluruh data ke file. */
    public void simpan() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(NAMA_FILE))) {
            out.writeObject(data);
        } catch (IOException e) {
            System.err.println("Gagal menyimpan data: " + e.getMessage());
        }
    }

    /** Membaca data dari file. Jika file belum ada, isi dengan data contoh. */
    private void muat() {
        File file = new File(NAMA_FILE);
        if (file.exists()) {
            try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
                data = (DataRental) in.readObject();
                return;
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("File data rusak, membuat data baru: " + e.getMessage());
            }
        }
        data = new DataRental();
        isiDataContoh();
        simpan();
    }

    private void isiDataContoh() {
        // Polymorphism: List<Kendaraan> bisa berisi MobilReguler maupun MobilPremium
        data.daftarMobil.add(new MobilReguler("MB001", "Toyota Avanza", "B 1234 ABC", 2021, 350000));
        data.daftarMobil.add(new MobilReguler("MB002", "Honda Brio", "B 5678 DEF", 2022, 300000));
        data.daftarMobil.add(new MobilReguler("MB003", "Daihatsu Xenia", "D 9012 GHI", 2020, 325000));
        data.daftarMobil.add(new MobilPremium("MB004", "Toyota Fortuner", "B 1111 JKL", 2023, 900000));
        data.daftarMobil.add(new MobilPremium("MB005", "Toyota Alphard", "B 2222 MNO", 2022, 1500000));

        data.daftarPelanggan.add(new Pelanggan("PL001", "Budi Santoso", "3201010101010001", "081234567890", "Jl. Merdeka No. 1"));
        data.daftarPelanggan.add(new Pelanggan("PL002", "Siti Aminah", "3201010101010002", "082345678901", "Jl. Sudirman No. 25"));
    }

    /**
     * Wadah semua data agar bisa disimpan dalam satu file.
     * Karena disimpan bersamaan, relasi objek (Peminjaman -> Mobil) tetap terjaga.
     */
    private static class DataRental implements Serializable {
        private static final long serialVersionUID = 1L;
        List<Kendaraan> daftarMobil = new ArrayList<>();
        List<Pelanggan> daftarPelanggan = new ArrayList<>();
        List<Peminjaman> daftarPeminjaman = new ArrayList<>();
    }
}
