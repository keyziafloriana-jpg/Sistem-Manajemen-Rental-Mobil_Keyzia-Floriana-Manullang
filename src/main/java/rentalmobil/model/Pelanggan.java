package rentalmobil.model;

/**
 * INHERITANCE: Pelanggan adalah turunan dari Orang.
 */
public class Pelanggan extends Orang {

    private static final long serialVersionUID = 1L;

    private String noKtp;
    private String alamat;

    public Pelanggan(String id, String nama, String noKtp, String noHp, String alamat) {
        super(id, nama, noHp);
        this.noKtp = noKtp;
        this.alamat = alamat;
    }

    @Override
    public String getPeran() {
        return "Pelanggan";
    }

    public String getNoKtp() { return noKtp; }
    public void setNoKtp(String noKtp) { this.noKtp = noKtp; }

    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }

    @Override
    public String toString() {
        return getId() + " - " + getNama();
    }
}
