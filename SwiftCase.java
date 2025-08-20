package Java.Tugas;

import java.util.Scanner;

public class SwiftCase {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan Warna Lampu");
        String lampu = input.next();

        switch (lampu) {
            case "merah":
                System.out.println();
                System.out.println("Anda Harus Berhenti");
                break;

            case "kuning":
                System.out.println();
                System.out.println("Anda siap siap yaa");
                break;
            case "hijau":
                System.out.println();
                System.out.println("Kamu boleh jalan");
                break;
            default:
                System.out.println();
                System.out.println("Ketik yang bener dek!");
                break;
        }
    }
}
