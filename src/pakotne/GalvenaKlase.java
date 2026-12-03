package pakotne;

import java.text.DecimalFormat;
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
					+ "n.-Nolasīt rezultātus no faila\n"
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
//			case '9':
//				if (studenti == null || kriteriji == null || kriterijaSvars == null || kriterijaVertejums == null) {
//					System.out.println("Nav datu, ko saglabāt failā!");
//				} else {
//					if (semestraVertejums == null) {
//						semestraVertejums = Metodes.apreikini(studenti, kriteriji, kriterijaSvars, kriterijaVertejums, semestraVertejums);
//					}
//					failuDarbi.saglabat(studenti, kriteriji, kriterijaSvars, kriterijaVertejums, semestraVertejums);
//				}
//				break;
//			case 'n':
//				failuDarbi.lasit();
//				break;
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




//		int studSk, kritSk;
//		Scanner scan = new Scanner(System.in);
//		DecimalFormat df = new DecimalFormat("0.#");
//		
//		// Audzēkņu skaita ievade
//		do {
//			System.out.println("Cik studentiem aprēķināsi gala vērtējumu?");
//			while(!scan.hasNextInt()) {
//				System.out.println("Cik studentiem aprēķināsi gala vērtējumu?");
//				scan.next();
//			}
//			studSk = scan.nextInt();
//		}while(studSk<1);
//		String[] studenti = new String[studSk];
//		
//		// Vērtēšanas kritēriju skaita ievade
//		do {
//			System.out.println("Kāds būs kritēriju skaits?");
//			while(!scan.hasNextInt()) {
//				System.out.println("Kāds būs kritēriju skaits?");
//				scan.next();
//			}
//			kritSk = scan.nextInt();
//		}while(kritSk<1);
//		String[] kriteriji = new String[kritSk];
//		int[] kriterijaSvars = new int[kritSk];
//		int[][] kriterijaVertejums = new int[studSk][kritSk];
//		double[] semestraVertejums = new double[studSk];
//		
//		scan.nextLine();
//		
//		// Ievada audzēkņu vārdus, uzvārdus
//		for(int i=0; i<studenti.length; i++) {
//			do {
//				System.out.println("Ievadi "+(i+1)+". studentu");
//				studenti[i] = scan.nextLine().trim();
//			} while(!studenti[i].matches("^[\\p{L} ]+$"));
//		}
//		
//		// Definē kritērijus
//		int maxSvars = 100, sk = 1;
//		double atlSvars;
//		for(int i=0; i<kriteriji.length; i++) {
//			do {
//				System.out.println("Ievadi "+(i+1)+". kritēriju");
//				kriteriji[i] = scan.nextLine().trim();
//			} while(!kriteriji[i].matches("^[\\p{L} ]+$"));
//			
//			// Norāda katra kritērija svaru
//			do {
//				System.out.println("Ievadi "+(i+1)+". kritērija svaru (max: "+maxSvars+")");
//				while(!scan.hasNextInt()) {
//					System.out.println("Ievadi "+(i+1)+". kritērija svaru");
//					scan.next();
//				}
//				kriterijaSvars[i] = scan.nextInt();
//				/* Minimālā KATRA ATLIKUŠĀ kritērija svars ir 5
//				 * kopējai svaru vērtībai ir jābūt 100 (ne mazāk, ne vairāk)
//				*/
//				atlSvars = (maxSvars - kriterijaSvars[i]) / (double)(kriteriji.length - sk);
//			} while(kriterijaSvars[i]>maxSvars || kriterijaSvars[i]<5 || 
//				  (i != kriteriji.length-1 && kriterijaSvars[i] == maxSvars) ||
//				  (i == kriteriji.length-1 && (maxSvars - kriterijaSvars[i])  > 0) 
//				  || atlSvars < 5);
//			maxSvars -= kriterijaSvars[i];
//			sk++;
//			scan.nextLine();
//		}
//		
//		// Norāda vērtējumu kādu ieguvis katrs audzēknis par katru kritēriju
//		for(int i=0; i<kriterijaVertejums.length; i++) {
//			for(int j=0; j<kriterijaVertejums[i].length; j++) {
//				do {
//					System.out.println("Ievadi "+studenti[i]+" vērtējumu par kritēriju "+kriteriji[j]);
//					while(!scan.hasNextInt()) {
//						System.out.println("Ievadi "+studenti[i]+" vērtējumu par kritēriju "+kriteriji[j]);
//						scan.next();
//					}
//					kriterijaVertejums[i][j] = scan.nextInt();
//				}while(kriterijaVertejums[i][j]<0 || kriterijaVertejums[i][j]>10);
//			}
//		}
//		
//		// Gala vērtējuma aprēķināšana
//		double rezultats;
//		for(int i=0; i<studenti.length; i++) {
//			rezultats=0;
//			for(int j=0; j<kriteriji.length; j++) {
//				rezultats += ((double) kriterijaSvars[j]/100)*kriterijaVertejums[i][j];
//			}
//			semestraVertejums[i] = rezultats;
//		}
//		
//		// Gala vērtējumu izvadīšana
//		for(int i=0; i<studenti.length; i++) {	
//			for(int j=0; j<kriteriji.length; j++) {
//				System.out.println("Studenta "+studenti[i]+" vērtējums par kritēriju "+kriteriji[j]+" ir "+kriterijaVertejums[i][j]+", kura svars ir "+kriterijaSvars[j]);
//			}
//			System.out.println("Semestra vērtējums ir "+df.format(semestraVertejums[i])+" balles"
//					+ "\n++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++\n");
//		}
//		scan.close();
//	}
