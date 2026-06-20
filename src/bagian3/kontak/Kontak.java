package bagian3.kontak;

public class Kontak {

    private String nama;
    private String telepon;

    public Kontak(String nama, String telepon) {
        this.nama = nama;
        this.telepon = telepon;
    }

    public String getNama() {
        return nama;
    }

    public String getTelepon() {
        return telepon;
    }

    public String keBaris() {
        return nama + ";" + telepon;
    }

    @Override
    public String toString() {
        return nama + " - " + telepon;
    }
}