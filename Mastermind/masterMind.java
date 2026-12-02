package Mastermind;

import java.util.Scanner;

public class MasterMind {

	public static void main(String[] args) {
//		methode's
		RandomCode code = new RandomCode();
		RandomCode code2 = new RandomCode();
		Scanner sc = new Scanner(System.in);
        RandomCode beginScherm = new RandomCode();
		//		start Scherm mastermind
		beginScherm.startScherm();

//		// Kleuren waaruit je kunt kiezen
		String[] kleuren = { "rood", "groen", "geel", "oranje", "paars", "blauw" };

		// Secret code
		String[] codes = code.genereerCode(kleuren, 4);
//		vakjes voor input
		String[] vakjes = new String[codes.length];
//		herhalings loop voor je beurten
		for (int rij = 1; rij <= 10; rij++) {

			System.out.println("Rij " + rij + " - Vul " + codes.length + " kleuren in:");
//				uitput zodat de gebruiker weet dat die nu kleuren mag invullen
			for (int j = 0; j < vakjes.length; j++) {
				System.out.print("Vakje " + (j + 1) + ": ");
//				input voor je kleuren
				while (true) {
					vakjes[j] = sc.next().toLowerCase();
//				zorgt ervoor dat de while loop niet gelijkt stopt en werkt
					boolean geldig = false;
//				checkt of de kleur bestaad in de array zo ja word geldig true en word de break ingeschakelt
					for (int i = 0; i < kleuren.length; i++) {
						if (vakjes[j].equals(kleuren[i])) {
							geldig = true;
						}
					}
					if (geldig) {
						break;
					}
//			heeft deze melding als de input niet overheen komt met de array
					System.out.println("Deze kleur bestaat niet.");
					System.out.println("Kies uit: rood, groen, geel, oranje, paars of blauw.");
					System.out.print("Vul opnieuw in: ");
				}
			}
//			win rule begin zetten
			int zwart = 0;
//			kleuren checker
			for (int j = 0; j < vakjes.length; j++) {
//			hier word gecheckt met behulp van deze methode of de kleuren overheen komen voor de uitput "Zwart" "Wit" "Leeg"
				String resultaat = code2.controleerKleur(vakjes[j], codes, j);
//			hier de uitput van het resultaat
				System.out.println(resultaat);
//			maakt zwart met 1 waarde groter per klopent antwoord
				if (resultaat.equals("Zwart")) {
					zwart++;
				}
			}
//			als je lengte van de vakjes zwart hebt heb je gewonnen dat word gecontroleerd
			if (zwart == vakjes.length) {
				System.out.println("je hebt gewonnen");
				return;
			}
//			als je tien beurten voorbij zijn heb je verloren
			if (rij == 10)
				System.out.println("je hebt verloren");
		}

		sc.close();
	}

}