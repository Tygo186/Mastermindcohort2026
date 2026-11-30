package Mastermind;

import java.util.Random;

/**
 * Maakt een willekeurige code controleert kleuren voor Mastermind
 */
public class RandomCode {
	
	
	/**
	 * Toont het startscherm van Mastermind.
	 */
	public static void startScherm() {
	    System.out.println("Welkom in Mastermind 2026!");
	    System.out.println("'Zwart' = Goede kleur op de goede plaats");
	    System.out.println("'Wit' = Goede kleur verkeerde plaats");
	    System.out.println("'Leeg' = Verkeerde kleur");
	    System.out.println("Je kiest uit de kleuren: Rood, Groen, Geel, Oranje, Paars, Blauw.");
	    System.out.println("Raad de code en heel veel succes");
	}


    /**
     * Maakt een willekeurige code
     *
     * @param kleuren lijst van kleuren waaruit gekozen kan worden
     * @param lengte  aantal vakjes in de code
     * @return array met de geheime code
     */
    public String[] genereerCode(String[] kleuren, int lengte) {
        Random random = new Random();
        String[] codes = new String[lengte];

        for (int i = 0; i < lengte; i++) {
            int willekeurigeCode = random.nextInt(kleuren.length);
            codes[i] = kleuren[willekeurigeCode];
        }
        return codes;
    }

    /**
     * Controleert een kleur op een positie
     *
     * @param invoer  kleur die de speler heeft gekozen
     * @param codes   de geheime code
     * @param positie het vakje dat gecontroleerd wordt
     * @return "Zwart" als kleur en positie juist zijn
     *         "Wit" als kleur juist maar positie fout is
     *         "Leeg" als kleur niet voorkomt
     *         
     */
    public static String controleerKleur(String invoer, String[] codes, int positie) {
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
