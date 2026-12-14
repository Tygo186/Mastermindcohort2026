
package Mastermind;

import java.util.Random;
import java.util.Scanner;

/**
 * Maakt een willekeurige code, controleert kleuren en toont het startscherm.
 */
public class RandomCode {

    /**
     * Toont het startscherm van Mastermind.
     */
    public void startScherm() {
        System.out.println("Welkom in Mastermind 2026!");
        System.out.println("'Zwart' = Goede kleur op de goede plaats");
        System.out.println("'Wit' = Goede kleur verkeerde plaats");
        System.out.println("'Leeg' = Verkeerde kleur");
        System.out.println("Je kiest uit de kleuren: Rood, Groen, Geel, Oranje, Paars, Blauw.");
        System.out.println("Raad de code en heel veel succes!");
    }

    /**
     * Maakt een willekeurige geheime code.
     *
     * @param kleuren lijst met beschikbare kleuren
     * @param lengte aantal vakjes in de code
     * @return array met de geheime code
     */
    public String[] genereerCode(String[] kleuren, int lengte) {

        Random random = new Random();
        String[] codes = new String[lengte];

        for (int i = 0; i < lengte; i++) {
            int willekeurigeIndex = random.nextInt(kleuren.length);
            codes[i] = kleuren[willekeurigeIndex];
        }

        return codes;
    }

    /**
     * Controleert of de ingevoerde kleur in de kleurenlijst voorkomt.
     *
     * @param kleur ingevoerde kleur van de gebruiker
     * @param kleuren lijst met toegestane kleuren
     * @return true als de kleur geldig is, anders false
     */
    public boolean invoerControleren(String kleur, String[] kleuren) {

        try {
            for (int i = 0; i < kleuren.length; i++) {
                if (kleur.equals(kleuren[i])) {
                    return true;
                }
            }

        } catch (NullPointerException e) {
            return false;
        }

        return false;
    }

    /**
     * Vraagt de gebruiker om een geldige kleur in te voeren.
     *
     * @param kleuren lijst met beschikbare kleuren
     * @param sc Scanner voor de invoer van de gebruiker
     * @return de ingevoerde geldige kleur
     */
    public String kleurInvoeren(String[] kleuren, Scanner sc) {

        boolean geldig = false;
        String kleur = "";

        while (!geldig) {

            kleur = sc.next().toLowerCase();

            geldig = invoerControleren(kleur, kleuren);

            if (!geldig) {
                System.out.println("Deze kleur bestaat niet.");
                System.out.println("Kies uit: rood, groen, geel, oranje, paars of blauw.");
                System.out.print("Vul opnieuw in: ");
            }
        }

        return kleur;
    }


    /**
     * Controleert of een ingevoerde kleur overeenkomt met de geheime code.
     *
     * @param invoer kleur die de speler heeft gekozen
     * @param codes de geheime code
     * @param positie positie die gecontroleerd wordt
     * @return "Zwart" bij een juiste kleur en positie,
     *         "Wit" bij een juiste kleur op een verkeerde positie,
     *         "Leeg" als de kleur niet voorkomt.
     */
    public String controleerKleur(String invoer, String[] codes, int positie) {

        if (invoer.equals(codes[positie])) {
            return "Zwart";
        }

        for (String code : codes) {
            if (invoer.equals(code)) {
                return "Wit";
            }
        }

        return "Leeg";
    }
}
