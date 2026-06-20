package bagian2.bacatulis;

import java.io.*;

public class LatihanMandiri1 {
    public static void main(String[] args) {

        try {
            BufferedWriter tulis = new BufferedWriter(
                    new FileWriter("hari.txt"));

            tulis.write("Senin");
            tulis.newLine();
            tulis.write("Selasa");
            tulis.newLine();
            tulis.write("Rabu");
            tulis.newLine();
            tulis.write("Kamis");
            tulis.newLine();
            tulis.write("Jumat");

            tulis.close();

            System.out.println("Isi File:");

            BufferedReader baca = new BufferedReader(
                    new FileReader("hari.txt"));

            String baris;

            while((baris = baca.readLine()) != null){
                System.out.println(baris);
            }

            baca.close();

        } catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}