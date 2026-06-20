package bagian3.kontak;

public class Main {

    public static void main(String[] args) {

        BukuKontak buku = new BukuKontak();

        buku.tambahKontak(new Kontak("Andi", "081111111"));
        buku.tambahKontak(new Kontak("Budi", "082222222"));
        buku.tambahKontak(new Kontak("Citra", "083333333"));

        buku.simpanKeBerkas("kontak.txt");

        System.out.println("Data berhasil disimpan");

        BukuKontak buku2 = new BukuKontak();

        buku2.muatDariBerkas("kontak.txt");

        System.out.println("Isi Buku Kontak:");

        buku2.tampilkan();
    }

}