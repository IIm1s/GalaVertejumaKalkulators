package pakotne;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Metodes {
	static double[] apreikini(String[] studenti, String[] kriteriji, int[] kriterijaSvars, int[][] kriterijaVertejums, double[] semestraVertejums) {
		DecimalFormat df = new DecimalFormat("0.#");
		semestraVertejums = new double[studenti.length];
		double rezultats;
		for (int i = 0; i < studenti.length; i++) {
			rezultats = 0;
			for (int j = 0; j < kriteriji.length; j++) {
				rezultats += ((double) kriterijaSvars[j] / 100) * kriterijaVertejums[i][j];
			}
			semestraVertejums[i] = rezultats;
		}

		for (int i = 0; i < studenti.length; i++) {
			for (int j = 0; j < kriteriji.length; j++) {
				System.out.println("Studenta " + studenti[i] + " vērtējums par kritēriju " + kriteriji[j] + " ir " + kriterijaVertejums[i][j] + ", kura svars ir " + kriterijaSvars[j]);
			}
			System.out.println("Semestra vērtējums ir " + df.format(semestraVertejums[i]) + " balles"
					+ "\n++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++\n");
		}

		return semestraVertejums;
	}
	static String[] skaits(String[] studenti, Scanner scan) {
		int studSk;
		do {
			System.out.println("Cik studentiem aprēķināsi gala vērtējumu?");
			while (!scan.hasNextInt()) {
				System.out.println("Cik studentiem aprēķināsi gala vērtējumu?");
				scan.next();
			}
			studSk = scan.nextInt();
		} while (studSk < 1);

		studenti = new String[studSk];
		scan.nextLine();

		for (int i = 0; i < studenti.length; i++) {
			do {
				System.out.println("Ievadi " + (i + 1) + ". studentu");
				studenti[i] = scan.nextLine().trim();
			} while (!studenti[i].matches("^[\\p{L} ]+$"));
		}

		return studenti;
	}
	static String[] kriterijas(String[] kriteriji, Scanner scan) {
		int kritSk;
		do {
			System.out.println("Kāds būs kritēriju skaits?");
			while (!scan.hasNextInt()) {
				System.out.println("Kāds būs kritēriju skaits?");
				scan.next();
			}
			kritSk = scan.nextInt();
		} while (kritSk < 1);

		kriteriji = new String[kritSk];
		scan.nextLine();

		for (int i = 0; i < kriteriji.length; i++) {
			do {
				System.out.println("Ievadi " + (i + 1) + ". kritēriju");
				kriteriji[i] = scan.nextLine().trim();
			} while (!kriteriji[i].matches("^[\\p{L} ]+$"));
		}

		return kriteriji;
	}
	static int[][] vertejumi(String[] studenti, String[] kriteriji, int[][] kriterijaVertejums, Scanner scan) {
		kriterijaVertejums = new int[studenti.length][kriteriji.length];
		for (int i = 0; i < kriterijaVertejums.length; i++) {
			for (int j = 0; j < kriterijaVertejums[i].length; j++) {
				do {
					System.out.println("Ievadi " + studenti[i] + " vērtējumu par kritēriju " + kriteriji[j]);
					while (!scan.hasNextInt()) {
						System.out.println("Ievadi " + studenti[i] + " vērtējumu par kritēriju " + kriteriji[j]);
						scan.next();
					}
					kriterijaVertejums[i][j] = scan.nextInt();
				} while (kriterijaVertejums[i][j] < 0 || kriterijaVertejums[i][j] > 10);
			}
		}
		scan.nextLine();
		return kriterijaVertejums;
	}
	static int[] svars(String[] kriteriji, int[] kriterijaSvars, Scanner scan) {
		int maxSvars, sk, procenti;
		double atlSvars;
		kriterijaSvars = new int[kriteriji.length];

		do {
			maxSvars = 100;
			sk = 1;
			procenti = 0;

			for (int i = 0; i < kriteriji.length; i++) {
				int atlikusieKrit = kriteriji.length - sk;
				do {
					System.out.println("Ievadi " + (i + 1) + ". kritērija svaru (max: " + maxSvars + ")");
					while (!scan.hasNextInt()) {
						System.out.println("Ievadi " + (i + 1) + ". kritērija svaru");
						scan.next();
					}
					kriterijaSvars[i] = scan.nextInt();
					if (atlikusieKrit > 0) {
						atlSvars = (maxSvars - kriterijaSvars[i]) / (double) atlikusieKrit;
					} else {
						atlSvars = 5.0;
					}
				} while (kriterijaSvars[i] > maxSvars || kriterijaSvars[i] < 5
						|| (i != kriteriji.length - 1 && kriterijaSvars[i] == maxSvars)
						|| (i == kriteriji.length - 1 && (maxSvars - kriterijaSvars[i]) > 0)
						|| atlSvars < 5);

				procenti += kriterijaSvars[i];
				maxSvars -= kriterijaSvars[i];
				sk++;
				scan.nextLine();
			}

			if (procenti != 100) {
				System.out.println("Procenti: " + procenti + "%");
				System.out.println("Procentu kopums nav 100!");
			}
		} while (procenti != 100);

		return kriterijaSvars;
	}
	static String[] labotKriteriju(String[] kriteriji, Scanner scan) {
		for (int i = 0; i < kriteriji.length; i++) {
			System.out.println((i + 1) + ". " + kriteriji[i]);
		}
		int nr;
		do {
			System.out.println("Kuru kritēriju vēlies labot (1-" + kriteriji.length + ")?");
			while (!scan.hasNextInt()) {
				System.out.println("Kuru kritēriju vēlies labot (1-" + kriteriji.length + ")?");
				scan.next();
			}
			nr = scan.nextInt();
		} while (nr < 1 || nr > kriteriji.length);
		scan.nextLine();

		do {
			System.out.println("Ievadi jaunu nosaukumu kritērijam:");
			kriteriji[nr - 1] = scan.nextLine().trim();
		} while (!kriteriji[nr - 1].matches("^[\\p{L} ]+$"));

		return kriteriji;
	}

	static int[] labotKriterijaSvaru(String[] kriteriji, int[] kriterijaSvars, Scanner scan) {
		for (int i = 0; i < kriteriji.length; i++) {
			System.out.println((i + 1) + ". " + kriteriji[i] + " - svars: " + kriterijaSvars[i] + "%");
		}
		int nr;
		do {
			System.out.println("Kura kritērija svaru vēlies labot (1-" + kriteriji.length + ")?");
			while (!scan.hasNextInt()) {
				System.out.println("Kura kritērija svaru vēlies labot (1-" + kriteriji.length + ")?");
				scan.next();
			}
			nr = scan.nextInt();
		} while (nr < 1 || nr > kriteriji.length);

		int idx = nr - 1;
		int cituSumma = 0;
		for (int i = 0; i < kriterijaSvars.length; i++) {
			if (i != idx) {
				cituSumma += kriterijaSvars[i];
			}
		}

		int jaunaisSvars;
		do {
			System.out.println("Ievadi jauno svaru (kopsummai jābūt 100%, atlikušais max: " + (100 - cituSumma) + "):");
			while (!scan.hasNextInt()) {
				System.out.println("Ievadi jauno svaru:");
				scan.next();
			}
			jaunaisSvars = scan.nextInt();
		} while (jaunaisSvars < 5 || (cituSumma + jaunaisSvars) != 100);

		kriterijaSvars[idx] = jaunaisSvars;
		scan.nextLine();
		return kriterijaSvars;
	}

	static int[][] labotVertejumu(String[] studenti, String[] kriteriji, int[][] kriterijaVertejums, Scanner scan) {
		for (int i = 0; i < studenti.length; i++) {
			System.out.println((i + 1) + ". " + studenti[i]);
		}
		int studNr;
		do {
			System.out.println("Kuram studentam vēlies labot vērtējumu (1-" + studenti.length + ")?");
			while (!scan.hasNextInt()) {
				System.out.println("Kuram studentam vēlies labot vērtējumu (1-" + studenti.length + ")?");
				scan.next();
			}
			studNr = scan.nextInt();
		} while (studNr < 1 || studNr > studenti.length);

		for (int j = 0; j < kriteriji.length; j++) {
			System.out.println((j + 1) + ". " + kriteriji[j] + " - vērtējums: " + kriterijaVertejums[studNr - 1][j]);
		}
		int kritNr;
		do {
			System.out.println("Kuru vērtējumu vēlies labot (1-" + kriteriji.length + ")?");
			while (!scan.hasNextInt()) {
				System.out.println("Kuru vērtējumu vēlies labot (1-" + kriteriji.length + ")?");
				scan.next();
			}
			kritNr = scan.nextInt();
		} while (kritNr < 1 || kritNr > kriteriji.length);

		int jaunsVert;
		do {
			System.out.println("Ievadi jaunu vērtējumu (0-10):");
			while (!scan.hasNextInt()) {
				System.out.println("Ievadi jaunu vērtējumu (0-10):");
				scan.next();
			}
			jaunsVert = scan.nextInt();
		} while (jaunsVert < 0 || jaunsVert > 10);

		kriterijaVertejums[studNr - 1][kritNr - 1] = jaunsVert;
		scan.nextLine();
		return kriterijaVertejums;
	}
	
}
