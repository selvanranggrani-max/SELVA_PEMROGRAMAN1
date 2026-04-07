package pemrograman.pkg1_selva;

import java.util.Scanner;

public class P4_SELVA {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("===================================================");
        System.out.print("input kehadiran: ");
        int nilai = input.nextInt();
        System.out.print("input nilai tugas: ");
        int nilai2 = input.nextInt();
        System.out.print("Input nilai uts: ");
        int nilai3 = input.nextInt();
        System.out.print("Input nilai uas: ");
        int nilai4 = input.nextInt();
        int realisasi = 21;
        System.out.println("===================================================");
        
        //P1
        double bKehadiran = ((double) nilai / realisasi)*10/100;
        double bTugas = (double) nilai2*20/100;
        double bUTS = (double) nilai3*30/100;
        double bUAS = (double) nilai4*40/100;
        double Total = bKehadiran + bTugas + bUTS + bUAS;
        
        //S2
        System.out.println("===================================================");
        System.out.println("bobot kehadiran: " + bKehadiran);
        System.out.println("bobot tugas: " + bTugas);
        System.out.println("bobot uts: " + bUTS);
        System.out.println("bobot uas: " + bUAS);
        System.out.println("total: " + Total);
    }
} 

