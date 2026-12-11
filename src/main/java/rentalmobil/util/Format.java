package rentalmobil.util;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/** Class bantu (utility) untuk format rupiah dan tanggal. Semua method static. */
public class Format {

    public static final DateTimeFormatter FORMAT_TANGGAL = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private Format() { } // tidak perlu dibuat objeknya

    /** 1500000 -> "Rp 1.500.000" */
    public static String rupiah(double angka) {
        DecimalFormatSymbols simbol = new DecimalFormatSymbols();
        simbol.setGroupingSeparator('.');
        DecimalFormat df = new DecimalFormat("#,##0", simbol);
        return "Rp " + df.format(angka);
    }

    /** LocalDate -> "27-11-2026" */
    public static String tanggal(LocalDate tgl) {
        return tgl == null ? "-" : tgl.format(FORMAT_TANGGAL);
    }

    /** "27-11-2026" -> LocalDate, mengembalikan null jika format salah. */
    public static LocalDate parseTanggal(String teks) {
        try {
            return LocalDate.parse(teks.trim(), FORMAT_TANGGAL);
        } catch (DateTimeParseException e) {
            return null;
        }
    }
}
