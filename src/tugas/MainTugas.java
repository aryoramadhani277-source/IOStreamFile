package tugas;

// Nama         : Aryo Ramadhani
// NPM          : 2410010640
// Mata Kuliah  : PBO 1
// Hari/Tanggal : Sabtu,20-06-2026

public class MainTugas {

    public static void main(String[] args) {

        Gudang gudang = new Gudang();

        gudang.tambahBarang(new Barang("Laptop", 10));
        gudang.tambahBarang(new Barang("Mouse", 25));
        gudang.tambahBarang(new Barang("Keyboard", 15));

        gudang.simpanKeFile("barang.txt");

        System.out.println("Data berhasil disimpan.\n");

        Gudang gudangBaru = new Gudang();

        gudangBaru.bacaDariFile("barang.txt");

        gudangBaru.tampilkanBarang();

    }

}