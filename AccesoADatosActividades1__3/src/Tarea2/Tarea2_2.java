package Tarea2;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Tarea2_2 {
	public static void main(String[] args) {
		File f = new File("archivoTexto.txt");
		try (Scanner sc = new Scanner(System.in); PrintWriter pw = new PrintWriter(new FileWriter(f))) {
			System.out.println("Escriba el contenido del fichero");
			String linea = "";
			while (!linea.equals("exit")) {
				linea = sc.nextLine();
				if(linea.equals("exit")) {
					break;
				}
				pw.println(linea);
			}
		} catch (IOException e) {
			System.out.println(e.getStackTrace());
		}
	}
}
