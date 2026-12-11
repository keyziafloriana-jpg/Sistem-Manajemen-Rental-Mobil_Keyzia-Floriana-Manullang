# Sistem Peminjaman Rental Mobil
Project Pemrograman Berorientasi Objek 2 — Prodi TRPL Semester 3
Java Swing (GUI) · Pola MVC + DAO · Tanpa database server (data disimpan di file)

## Cara Menjalankan di NetBeans
1. Ekstrak file ZIP.
2. Buka NetBeans → **File → Open Project** → pilih folder `RentalMobil` (ikon cangkir kopi/Maven) → **Open Project**.
3. Klik kanan project → **Clean and Build** (pertama kali butuh internet sebentar agar Maven mengunduh plugin).
4. Tekan **F6 (Run Project)**. Jika ditanya Main Class, pilih `rentalmobil.Main`.
5. Login: **admin / admin123** (atau petugas / petugas123).

Data otomatis tersimpan ke file `data_rental.dat` di folder project.
Hapus file itu untuk mengembalikan data contoh awal.
Butuh JDK 8 atau lebih baru (NetBeans 12 ke atas).

## Struktur Package (MVC + DAO)
```
rentalmobil
├── Main.java                  -> titik awal program
├── model/                     -> MODEL (class data)
│   ├── Identitas.java         (interface)
│   ├── Kendaraan.java         (abstract class)
│   ├── MobilReguler.java      (extends Kendaraan)
│   ├── MobilPremium.java      (extends Kendaraan)
│   ├── Orang.java             (abstract class)
│   ├── Pelanggan.java         (extends Orang)
│   ├── Admin.java             (extends Orang)
│   └── Peminjaman.java        (relasi ke Pelanggan & Kendaraan)
├── dao/                       -> akses data (CRUD)
│   ├── CrudDAO.java           (interface generic)
│   ├── BaseDAO.java           (abstract class generic)
│   └── MobilDAO / PelangganDAO / PeminjamanDAO
├── database/Database.java     -> simpan/baca file (Singleton + Serialization)
├── controller/                -> CONTROLLER (validasi & logika bisnis)
├── exception/ValidasiException.java -> custom exception
├── util/Format.java           -> format rupiah & tanggal
└── view/                      -> VIEW (GUI Swing)
    ├── FormLogin, FormUtama
    ├── BasePanel (abstract), Refreshable (interface)
    └── PanelMobil, PanelPelanggan, PanelPeminjaman
```

## Peta Konsep PBO (untuk presentasi)
| Konsep | Di mana |
|---|---|
| Class & Object | Semua class di `model`, contoh `new MobilReguler(...)` |
| Encapsulation | Atribut `private` + getter/setter; `Admin` tidak punya getter password |
| Inheritance | `MobilReguler/MobilPremium extends Kendaraan`, `Pelanggan/Admin extends Orang`, panel `extends BasePanel` |
| Abstract Class | `Kendaraan`, `Orang`, `BaseDAO`, `BasePanel` |
| Interface | `Identitas`, `CrudDAO<T>`, `Refreshable` |
| Polymorphism (overriding) | `hitungBiayaSewa()` beda rumus di Reguler & Premium |
| Polymorphism (dynamic binding) | `List<Kendaraan>` berisi dua jenis mobil; `FormUtama` memanggil `refresh()` lewat interface |
| Generic | `CrudDAO<T>`, `BaseDAO<T extends Identitas>` |
| Collection | `ArrayList` untuk semua data |
| Exception Handling | `ValidasiException` (throw di controller, catch di view), try-with-resources di `Database` |
| Association | `Peminjaman` memiliki objek `Pelanggan` dan `Kendaraan` |
| Design Pattern | MVC, DAO, Singleton (`Database`) |
| GUI & Event | Swing: JFrame, JTabbedPane, JTable, JComboBox, JSpinner, ActionListener, MouseListener |

## Aturan Bisnis
- **Mobil Reguler**: harga × hari, diskon 10% jika sewa ≥ 7 hari.
- **Mobil Premium**: (harga + asuransi Rp100.000) × hari.
- **Denda**: hari terlambat × harga sewa per hari.
- Mobil yang sedang dipinjam tidak bisa dipinjam lagi / dihapus.
- Pelanggan yang masih meminjam tidak bisa dihapus.
- No. KTP 16 digit, No. HP 10–13 digit, plat nomor dan KTP tidak boleh ganda.

## Alur Demo
1. Login → tab **Data Mobil**: tambah/ubah/hapus mobil, coba cari.
2. Tab **Data Pelanggan**: tambah pelanggan baru.
3. Tab **Transaksi Peminjaman**: pilih pelanggan & mobil, atur lama sewa
   (estimasi biaya berubah otomatis) → **Proses Peminjaman** → struk muncul.
4. Pilih transaksi → **Pengembalian Mobil** → isi tanggal melewati rencana kembali untuk melihat denda.
