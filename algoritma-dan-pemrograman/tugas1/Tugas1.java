
import java.util.Scanner;

public class Tugas1 {

    public static void main(String[] args){

        String golongan;
        int jam_lembur;
        double gaji_lembur, gaji_pokok, total_penghasilan;
        double presentrase_lembur;


        Scanner input = new Scanner(System.in);
        System.out.print("Masukan Golongan (A/B/C): ");
        golongan = input.nextLine();
        System.out.print("Masukan Jam Lembur: ");
        jam_lembur = input.nextInt();

        switch (golongan) {
            case "A":
                gaji_pokok = 5000000;
                break;
            case "B":
                gaji_pokok = 6500000;
                break;
            case "C":
                gaji_pokok = 9500000;
                break;
            default:
                gaji_pokok = 0;
        }

        if(jam_lembur == 1) {
            presentrase_lembur = 30;
        } else 
        if(jam_lembur == 2) {
            presentrase_lembur = 32;
        } else 
        if(jam_lembur == 3) {
            presentrase_lembur = 34;
        } else 
        if(jam_lembur == 4) {
            presentrase_lembur = 36;
        } else 
        if(jam_lembur >= 5) {
            presentrase_lembur = 38;
        } else {
            presentrase_lembur = 0;
        }


        gaji_lembur = (gaji_pokok * presentrase_lembur) /100;
        total_penghasilan = gaji_pokok + gaji_lembur;

        System.out.println("Gaji Pokok Golongan " + golongan + " : " + gaji_pokok);
        System.out.println("Gaji Lembur "+ jam_lembur + " Jam : "+ gaji_lembur);
        System.out.println("Total Penghasilan : " + total_penghasilan);        
    }
    
}
