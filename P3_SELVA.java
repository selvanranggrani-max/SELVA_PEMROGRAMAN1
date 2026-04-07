package pemrograman.pkg1_selva;

import java.text.*;

public class P3_SELVA {
    public static void main(String[] args) {
        double Angka = 83243463.342245;
        double AngkaPecahan = 0.902235643;

        NumberFormat NumberFormatter = NumberFormat.getNumberInstance();
        NumberFormat CurrFormatter = NumberFormat.getCurrencyInstance();
        NumberFormat PercentFormatter = NumberFormat.getPercentInstance();

        String NumberStr = NumberFormatter.format(Angka);
        String CurrStr = CurrFormatter.format(Angka);
        String PercentStr = PercentFormatter.format(AngkaPecahan);

        System.out.println("double Angka = " + Angka + " berformat number : " + NumberStr);
        System.out.println("double Angka = " + Angka + " berformat currency : " + CurrStr);
        System.out.println("double Angka = " + AngkaPecahan + " berformat percent : " + PercentStr);
    }
}


