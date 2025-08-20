package Java.Tugas;

import java.util.Scanner;

public class TugasDiskon {
public static void main(String[] args) {
    double totalBeli, diskon, hargaAkhir, bayar, kembalian;
    
    Scanner input = new Scanner (System.in);
    System.out.print("Masukkan harga total yang kamu beli anda: ");
    totalBeli = input.nextDouble();

    if (totalBeli > 500000) {
        System.out.println("mendapatkan diskon 20%");
        diskon = (20/100)*totalBeli;  
    } else if (totalBeli > 300000) {
        System.out.println("Mendapatkan diskon 15%");
        diskon = (15/100)*totalBeli;
    } else if (totalBeli > 100000) {
        System.out.println("Mendapatkan diskon 10%");
        diskon = (10/100)*totalBeli;
    }else {
        System.out.println("Tidak mendapatkan diskon");
        diskon = 0;
    }

    hargaAkhir = totalBeli - diskon;
    System.out.println();
    System.out.println("Harga akhir anda: " + hargaAkhir);
    System.out.println("Masukkan pembayaran ");
    bayar = input.nextDouble();
    kembalian = bayar - hargaAkhir;
    System.out.println();
    System.out.println("Kembalian anda: " + kembalian);

}
    
}