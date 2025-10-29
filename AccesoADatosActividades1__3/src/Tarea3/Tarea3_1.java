package Tarea3;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Tarea3_1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Indique que archivo desea leer");
		File f1 = new File(sc.nextLine());
		System.out.println("Indique en que archivo desea escribir lo que hay en el primer archivo");
		File f2 = new File(sc.nextLine());
		try (BufferedReader br = new BufferedReader(new FileReader(f1));
				PrintWriter pw = new PrintWriter(new FileWriter(f2,true))) {
			int aux = 1;
			String linea;

			while ((linea = br.readLine()) != null) {
				System.out.println("Leyendo línea " + aux + ": " + linea);
				if (aux % 2 == 0) {
					pw.println(linea);
					System.out.println("- Línea escrita: " + linea); 
				}
				aux++;

			}
		} catch (IOException er) {
			er.getStackTrace();
		}
		sc.close();
	}
}
