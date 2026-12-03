package pakotne;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.DecimalFormat;

import javax.swing.JOptionPane;


public class failuDarbi {

	static void saglabat(String[] studenti, String[] kriteriji, int[] kriterijaSvars, int[][] kriterijaVertejums, double[] semestraVertejums) {
		DecimalFormat df = new DecimalFormat("0.#");
		try {
			BufferedWriter raksta = new BufferedWriter(new FileWriter("dati.txt"));
			for (int i = 0; i < studenti.length; i++) {
				StringBuilder rinda = new StringBuilder();
				rinda.append(studenti[i]);
				for (int j = 0; j < kriteriji.length; j++) {
					rinda.append(", ").append(kriteriji[j]).append(" (").append(kriterijaSvars[j]).append("%): ").append(kriterijaVertejums[i][j]);
				}
				rinda.append(", Gala vērtējums: ").append(df.format(semestraVertejums[i]));
				raksta.write(rinda.toString());
				raksta.newLine();
			}
			raksta.close();
			System.out.println("Rezultāti saglabāti failā dati.txt!");
		} catch (IOException e) {
			System.out.println("Problamas ar datni!");
		}
	}
	static void nolasit() {
		String teksts, str = "";
		try {
			FileReader fr = new FileReader("dati.txt");
			BufferedReader br = new BufferedReader(fr);
			while((teksts = br.readLine()) != null) {
				str += teksts + "\n";
			}
			br.close();
			System.out.println("Faila saturs:\n"+str);
		}catch(IOException e) {
			System.out.println("Radusies kļūda ar failu lasīšanu");		}
	}
}
