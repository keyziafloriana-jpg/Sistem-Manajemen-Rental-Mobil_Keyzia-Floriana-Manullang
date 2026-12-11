package rentalmobil.model;

import java.io.Serializable;

/**
 * ABSTRACT CLASS: data umum seorang manusia.
 * Diturunkan ke Pelanggan dan Admin (Inheritance).
 */
public abstract class Orang implements Identitas, Serializable {

    private static final long serialVersionUID = 1L;

    private String id;
    private String nama;
    private String noHp;

    public Orang(String id, String nama, String noHp) {
        this.id = id;
        this.nama = nama;
        this.noHp = noHp;
    }

    /** Setiap turunan wajib menjelaskan perannya. */
    public abstract String getPeran();

    @Override
    public String getId() { return id; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getNoHp() { return noHp; }
    public void setNoHp(String noHp) { this.noHp = noHp; }
}
