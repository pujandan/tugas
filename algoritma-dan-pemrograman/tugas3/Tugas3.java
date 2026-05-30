import java.util.Scanner;

public class Tugas3 {

    public static void main(String[] args) {

        // Deklarasi Variable
        String golongan;
        int jamLembur;
        double gajiPokok, gajiLembur, totalPenghasilan, presentaseLembur;

        // Array Gaji Pokok (Index: 0=A, 1=B, 2=C)
        double[] arrayGaji = {5000000, 6500000, 9500000};

        // Array Persentase Lembur (Index: 0 = 1jam, 1 = 2jam, 2 = 3jam, 3 = 4jam, 4 = ≥5jam)
        double[] arrayPersenLembur = {30, 32, 34, 36, 38};

        Scanner input = new Scanner(System.in);

        // Input Data
        System.out.print("Masukan Golongan (A/B/C): ");
        golongan = input.nextLine();
        System.out.print("Masukan Jam Lembur: ");
        jamLembur = input.nextInt();

        // Validasi jam lembur
        if(jamLembur < 0) {
            System.out.println("Jam lembur tidak valid");
            return;
        }

        // Dalam Tugas 2: langsung assign nilai gajiPokok
        // switch (golongan) {
        //     case "A": gajiPokok = 5000000; break;
        //     case "B": gajiPokok = 6500000; break;
        //     case "C": gajiPokok = 9500000; break;
        // }

        // Dalam Tugas 3: mapping ke index, lalu ambil dari array
        int indexGolongan;
        switch (golongan) {
            case "A": indexGolongan = 0; break;  // A = index 0
            case "B": indexGolongan = 1; break;  // B = index 1
            case "C": indexGolongan = 2; break;  // C = index 2
            default:
                System.out.println("Golongan tidak valid");
                return;
        }
        gajiPokok = arrayGaji[indexGolongan];  // Ambil gaji dari array



        // Dalam Tugas 2: langsung assign nilai presentaseLembur
        // if(jamLembur == 1) presentaseLembur = 30;
        // else if(jamLembur == 2) presentaseLembur = 32;
        // else if(jamLembur == 3) presentaseLembur = 34;
        // else if(jamLembur == 4) presentaseLembur = 36;
        // else if(jamLembur >= 5) presentaseLembur = 38;
        // else presentaseLembur = 0;

        // Dalam Tugas 3: mapping ke index, lalu ambil dari array
        int indexLembur;
        if(jamLembur == 1) {
            indexLembur = 0;            // 1 jam = 30%
        } else if(jamLembur == 2) {
            indexLembur = 1;            // 2 jam = 32%
        } else if(jamLembur == 3) {
            indexLembur = 2;            // 3 jam = 34%
        } else if(jamLembur == 4) {
            indexLembur = 3;            // 4 jam = 36%
        } else if(jamLembur >= 5) {
            indexLembur = 4;            // 5+ jam = 38%
        } else {
            indexLembur = -1;           // tidak lembur
        }

        // Ambil persentase dari array
        if(indexLembur >= 0) {
            presentaseLembur = arrayPersenLembur[indexLembur];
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
