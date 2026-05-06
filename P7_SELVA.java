package pemrograman.pkg1_selva;

import java.util.Scanner;

public class P7_SELVA {
    public static void main(String[] args) {
     Scanner input = new Scanner(System.in);
     String Jurusan = "Teknik Informatika";
     System.out.println("Masukkan pilihan: ");
     int pilihan = input.nextInt();
     input.nextLine();
     
     if(pilihan==1){
        String nama; int NAMA;
        System.out.print("Masukkan Nama: ");
        nama=input.nextLine();
        
        System.out.print("Jurusan: " + Jurusan);
     }
     else{
         System.out.println("Bukan Pilihan 1");
     }
     
     System.out.println("==== Masukkan Pilihan ====");
     
     System.out.println("1. Reg A");
     System.out.println("2. Reg B");
     System.out.println("3. Reg CK");
     System.out.println("4. Reg CS");
     System.out.print("\nMasukkan Pilihan (1-4):");
     int pilih = input.nextInt();
     
     switch(pilih){
         case 1:
             System.out.println("Anda memilih Reg A");
             break;
             
         case 2:
             System.out.println("Anda memilih Reg B");
             break;
             
         case 3:
             System.out.println("Anda memilih Reg CK");
             break;
             
         case 4:
             System.out.println("Anda memilih Reg CS");
             break;
             
         default:
             System.out.println("Pilihan Anda tidak ada");
     }
     System.out.println("Finish");
     
     input.close();
         }
}
