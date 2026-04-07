
package pemrograman.pkg1_selva;

public class P5_SELVA {
    public static void main(String[] args) {
        // 1. IF Contoh sehari-hari: Jika hujan, bawa payung.
        String cuaca = "hujan";
        if (cuaca.equals("hujan")) {
            System.out.println("Bawa payung");
        }

        System.out.println(); // spasi output

        // 2. IF - ELSE Contoh sehari-hari: Jika lapar, makan. Jika tidak, lanjut aktivitas.
        boolean lapar = true;
        if (lapar) {
            System.out.println("Makan");
        } else {
            System.out.println("Lanjut aktivitas");
        }

        System.out.println(); // spasi output

        // 3. IF - ELSE IF Contoh sehari-hari: Penilaian nilai siswa.
        int nilai = 80;
        if (nilai >= 90) {
            System.out.println("A");
        } else if (nilai >= 75) {
            System.out.println("B");
        } else {
            System.out.println("C");
        }

    }
}
    
