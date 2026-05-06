package pemrograman.pkg1_selva;

public class P6_SELVA {
    public static void main(String[] args) {
        // 1. CONTOH IF

        // Variabel hujan1 bernilai true (artinya sedang hujan)
        boolean hujan1 = true;

        // IF hanya menjalankan aksi jika kondisi bernilai true
        if (hujan1) {
            // Akan dijalankan karena hujan1 = true
            System.out.println("IF: Bawa payung.");
        }
        // Jika hujan1 = false, maka tidak ada output sama sekali

        // 2. CONTOH IF-ELSE

        // Variabel hujan2 bernilai false (artinya tidak hujan)
        boolean hujan2 = false;

        // IF-ELSE memberikan dua pilihan
        if (hujan2) {
            // Akan dijalankan jika hujan2 = true
            System.out.println("IF-ELSE: Bawa payung.");
        } else {
            // Akan dijalankan jika hujan2 = false
            System.out.println("IF-ELSE: Tidak perlu membawa payung.");
        }

        // 3. CONTOH IF-ELSE IF

        // Variabel cuaca berisi kondisi cuaca saat ini
        String cuaca = "mendung";

        // IF pertama mengecek apakah cuaca hujan
        if (cuaca.equals("hujan")) {
            // Jika benar
            System.out.println("IF-ELSE IF: Bawa payung.");

        // ELSE IF mengecek kondisi lain jika IF pertama salah
        } else if (cuaca.equals("mendung")) {
            // Jika cuaca mendung
            System.out.println("IF-ELSE IF: Bawa jaket.");

        // ELSE dijalankan jika semua kondisi di atas salah
        } else {
            // Kondisi default (misalnya cerah)
            System.out.println("IF-ELSE IF: Cuaca cerah, tidak perlu membawa apa-apa.");
        }
    }
}