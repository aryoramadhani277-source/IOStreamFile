package bagian2.bacatulis;

import java.io.*;

public class LatihanMandiri2 {

    public static void main(String[] args) {

        try {

            BufferedWriter tulis = new BufferedWriter(
                    new FileWriter("hari.txt", true));

            tulis.newLine();
            tulis.write("Sabtu");
            tulis.newLine();
            tulis.write("Minggu");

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