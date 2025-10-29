package Tarea3;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Tarea3_3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Dime el archivo a sobrescribir");
		File f = new File(sc.next());
		if (f.exists()) {
			try (PrintWriter pw = new PrintWriter(new FileWriter(f, true))) {
				if (f.length()<1) {
					System.err.println("El archivo no tiene contenido");
				} else {
					System.out.println("Escriba el contenido del fichero");
					String linea = "";
					while (!linea.equals("exit")) {
						linea = sc.nextLine();
						if (linea.equals("exit")) {
							break;
						}
						pw.println(linea);
					}
				}
			} catch (IOException e) {

			}
		} else {
			System.err.println("El archivo a buscar no existe");
		}

		sc.close();
	}
}
