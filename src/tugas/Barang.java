package tugas;

public class Barang {

    private String namaBarang;
    private int stok;

    public Barang(String namaBarang, int stok) {
        this.namaBarang = namaBarang;
        this.stok = stok;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public int getStok() {
        return stok;
    }

    public String keBaris() {
        return namaBarang + ";" + stok;
    }

    @Override
    public String toString() {
        return namaBarang + " - Stok: " + stok;
    }
}