package bagian3.kontak;

import java.io.*;
import java.util.ArrayList;

public class BukuKontak {

    private ArrayList<Kontak> daftar = new ArrayList<>();

    public void tambahKontak(Kontak k) {
        daftar.add(k);
    }

    public void simpanKeBerkas(String namaFile) {

        try (PrintWriter tulis =
                new PrintWriter(new FileWriter(namaFile))) {

            for (Kontak k : daftar) {
                tulis.println(k.keBaris());
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public void muatDariBerkas(String namaFile) {

        daftar.clear();

        try (BufferedReader baca =
                new BufferedReader(new FileReader(namaFile))) {

            String baris;

            while ((baris = baca.readLine()) != null) {

                String[] data = baris.split(";");

                daftar.add(new Kontak(data[0], data[1]));
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public void tampilkan() {

        for (Kontak k : daftar) {
            System.out.println(k);
        }

    }
}