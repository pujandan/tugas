
import java.util.Scanner;

public class Tugas2 {

    public static void main(String[] args) {

        // Deklarasi Variable
        String golongan;
        int jamLembur;
        double gajiPokok, gajiLembur, totalPenghasilan, presentaseLembur;

        Scanner input = new Scanner(System.in);

        // Input Data
        System.out.print("Masukan Golongan (A/B/C): ");
        golongan = input.nextLine();
        System.out.print("Masukan Jam Lembur: ");
        jamLembur = input.nextInt();

        // Validasi jam lembur
        if (jamLembur < 0) {
            System.out.println("Jam lembur tidak valid");
            return;
        }

        // Kondisi Golongan
        switch (golongan) {
            case "A":
                gajiPokok = 5000000;
                break;
            case "B":
                gajiPokok = 6500000;
                break;
            case "C":
                gajiPokok = 9500000;
                break;
            default:
                System.out.println("Golongan tidak valid");
                return;
        }

        // Perhitungan Lembur
        if (jamLembur == 1) {
            presentaseLembur = 30;
        } else if (jamLembur == 2) {
            presentaseLembur = 32;
        } else if (jamLembur == 3) {
            presentaseLembur = 34;
        } else if (jamLembur == 4) {
            presentaseLembur = 36;
        } else if (jamLembur >= 5) {
            presentaseLembur = 38;
        } else {
            presentaseLembur = 0;
        }

        // Perhitungan gaji lembur dan total penghasilan
        gajiLembur = gajiPokok * presentaseLembur / 100;
        totalPenghasilan = gajiPokok + gajiLembur;

        System.out.println("====== Hasil Perhitungan Gaji ======");
        System.out.println("Golongan: " + golongan);
        System.out.println("Jam Lembur: " + jamLembur);
        System.out.println("Gaji Pokok: " + gajiPokok);
        System.out.println("Gaji Lembur: " + gajiLembur);
        System.out.println("Total Penghasilan: " + totalPenghasilan);
    }

}
