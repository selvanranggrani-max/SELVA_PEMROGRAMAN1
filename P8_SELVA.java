package pemrograman.pkg1_selva;

import java.util.Scanner;

public class P8_SELVA {
   public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int total = 0, jumlah = 0, nilai;
        char pilihan;

        do {
            System.out.print("Masukkan nilai: ");
            nilai = input.nextInt();

            total += nilai;
            jumlah++;

            System.out.print("Tambah lagi? (y/t): ");
            pilihan = input.next().charAt(0);

        } while (pilihan == 'y' || pilihan == 'Y');

        double rata = (double) total / jumlah;

        System.out.println("Total nilai: " + total);
        System.out.println("Jumlah data: " + jumlah);
        System.out.println("Rata-rata: " + rata);
    }
}