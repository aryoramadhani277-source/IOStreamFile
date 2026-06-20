package tugas;

import java.io.*;
import java.util.ArrayList;

public class Gudang {

    private ArrayList<Barang> daftar = new ArrayList<>();

    public void tambahBarang(Barang b) {
        daftar.add(b);
    }

    public void simpanKeFile(String namaFile) {
        try (PrintWriter tulis = new PrintWriter(new FileWriter(namaFile))) {

            for (Barang b : daftar) {
                tulis.println(b.keBaris());
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public void bacaDariFile(String namaFile) {

        daftar.clear();

        try (BufferedReader baca =
                new BufferedReader(new FileReader(namaFile))) {

            String baris;

            while ((baris = baca.readLine()) != null) {

                String[] data = baris.split(";");

                daftar.add(new Barang(data[0], Integer.parseInt(data[1])));

            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }

    public void tampilkanBarang() {

        System.out.println("=== DAFTAR BARANG ===");

        for (Barang b : daftar) {
            System.out.println(b);
        }

    }

}