package pakotne;


import java.util.Scanner;

public class GalvenaKlase {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		char izvele;
		String[] studenti = null;
		String[] kriteriji = null;
		int[] kriterijaSvars = null;
		int[][] kriterijaVertejums = null;
		double[] semestraVertejums = null;

		do {
			System.out.println("\nizvēles darbibu:\n"
					+ "1.-Ievadīt audzēkņus\n"
					+ "2. -Ievadīt kritērijus\n"
					+ "3. -Ievadīt kritēriju svarus\n"
					+ "4. -Ievadīt vērtējumus\n"
					+ "5. -Labot kritēriju\n"
					+ "6. -Labot kritērija svaru\n"
					+ "7. -Labot iegūto vērtējumu\n"
					+ "8. -Aprēķināt gala vērtējumu\n"
					+ "9. -Saglabāt rezultātus failā\n"
					+ "x.-Nolasīt rezultātus no faila\n"
					+ "0 -stop");
			izvele = scan.next().charAt(0);
			izvele = Character.toLowerCase(izvele);
			scan.nextLine();

			switch (izvele) {
			case '1':
				studenti = Metodes.skaits(studenti, scan);
				kriterijaVertejums = null;
				semestraVertejums = null;
				break;
			case '2':
				kriteriji = Metodes.kriterijas(kriteriji, scan);
				kriterijaSvars = null;
				kriterijaVertejums = null;
				semestraVertejums = null;
				break;
			case '3':
				if (kriteriji == null) {
					System.out.println("Vispirms ievadiet kritērijus (2. darbība)!");
				} else {
					kriterijaSvars = Metodes.svars(kriteriji, kriterijaSvars, scan);
					semestraVertejums = null;
				}
				break;
			case '4':
				if (studenti == null || kriteriji == null) {
					System.out.println("Vispirms ievadiet audzēkņus un kritērijus!");
				} else {
					kriterijaVertejums = Metodes.vertejumi(studenti, kriteriji, kriterijaVertejums, scan);
					semestraVertejums = null;
				}
				break;
			case '5':
				if (kriteriji == null) {
					System.out.println("Nav kritēriju, ko labot!");
				} else {
					kriteriji = Metodes.labotKriteriju(kriteriji, scan);
				}
				break;
			case '6':
				if (kriteriji == null || kriterijaSvars == null) {
					System.out.println("Vispirms ievadiet kritērijus un to svarus!");
				} else {
					kriterijaSvars = Metodes.labotKriterijaSvaru(kriteriji, kriterijaSvars, scan);
					semestraVertejums = null;
				}
				break;
			case '7':
				if (studenti == null || kriteriji == null || kriterijaVertejums == null) {
					System.out.println("Vispirms ievadiet audzēkņus, kritērijus un vērtējumus!");
				} else {
					kriterijaVertejums = Metodes.labotVertejumu(studenti, kriteriji, kriterijaVertejums, scan);
					semestraVertejums = null;
				}
				break;
			case '8':
				if (studenti == null || kriteriji == null || kriterijaSvars == null || kriterijaVertejums == null) {
					System.out.println("Nav pietiekamu datu gala vērtējuma aprēķināšanai!");
				} else {
					semestraVertejums = Metodes.apreikini(studenti, kriteriji, kriterijaSvars, kriterijaVertejums, semestraVertejums);
				}
				break;
			case '9':
				if (studenti == null || kriteriji == null || kriterijaSvars == null || kriterijaVertejums == null) {
					System.out.println("Nav datu, ko saglabāt failā!");
				} else {
					if (semestraVertejums == null) {
						semestraVertejums = Metodes.apreikini(studenti, kriteriji, kriterijaSvars, kriterijaVertejums, semestraVertejums);
					}
					failuDarbi.saglabat(studenti, kriteriji, kriterijaSvars, kriterijaVertejums, semestraVertejums);
				}
				break;
			case 'x':
				failuDarbi.nolasit();
				break;
			case '0':
				System.out.println("Programma apturēta!");
				break;
			default:
				System.out.println("Drabība nepastāv!");
			}

		} while (izvele != '0');
		scan.close();
	}
}