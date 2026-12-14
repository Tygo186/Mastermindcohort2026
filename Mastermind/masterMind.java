
package Mastermind;

import java.util.Scanner;

public class MasterMind {

    public static void main(String[] args) {

        RandomCode code = new RandomCode();
        Scanner sc = new Scanner(System.in);

        // Startscherm Mastermind
        code.startScherm();

        // Kleuren waaruit je kunt kiezen:
        String[] kleuren = { "rood", "groen", "geel", "oranje", "paars", "blauw" };

        // Genereert de geheime code
        String[] codes = code.genereerCode(kleuren, 4);

        // Vakjes voor de invoer
        String[] vakjes = new String[codes.length];

        // Herhalingsloop voor de 10 beurten
        for (int rij = 1; rij <= 10; rij++) {

            System.out.println("Rij " + rij + " - Vul " + codes.length + " kleuren in:");

            // Kleuren invoeren
            for (int j = 0; j < vakjes.length; j++) {
                System.out.print("Vakje " + (j + 1) + ": ");
                vakjes[j] = code.kleurInvoeren(kleuren, sc);
            }

            // Controleert hoeveel zwarte antwoorden er zijn
            int zwart = 0;

            // Controleert de ingevoerde kleuren
            for (int j = 0; j < vakjes.length; j++) {

                String resultaat = code.controleerKleur(vakjes[j], codes, j);

                // Toont het resultaat
                System.out.println(resultaat);

                if (resultaat.equals("Zwart")) {
                    zwart++;
                }
            }

            // Controleert of de speler heeft gewonnen
            if (zwart == vakjes.length) {
                System.out.println("Je hebt gewonnen!");
                sc.close();
                return;
            }

            // Controleert of de speler heeft verloren
            if (rij == 10) {
                System.out.println("Je hebt verloren!");
                System.out.println("De geheime code was:");

                for (int i = 0; i < codes.length; i++) {
                    System.out.println("Vakje " + (i + 1) + ": " + codes[i]);}
            }
        }

        sc.close();
    }
}
