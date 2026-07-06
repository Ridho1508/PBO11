import java.io.*;

public class CSVReader {

    public static void main(String[] args) {

        String csvFile = "students.csv";
        String line = "";
        int jumlahBaris = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {

            while ((line = br.readLine()) != null) {

                jumlahBaris++;

                String[] data = line.split(",");

                for (String item : data) {
                    System.out.print(item + "\t");
                }

                System.out.println();

            }

            System.out.println("\nJumlah baris = " + jumlahBaris);

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}