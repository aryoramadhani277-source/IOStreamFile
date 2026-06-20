package bagian2.bacatulis;

import java.io.*;

public class LatihanMandiri3 {

    public static void main(String[] args) {

        try {

            BufferedReader baca = new BufferedReader(
                    new FileReader("hari.txt"));

            int jumlah = 0;

            while(baca.readLine() != null){
                jumlah++;
            }

            baca.close();

            System.out.println("Jumlah baris: " + jumlah);

        } catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}