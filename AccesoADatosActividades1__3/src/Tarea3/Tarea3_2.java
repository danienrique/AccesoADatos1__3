package Tarea3;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Tarea3_2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduzca el primer fichero");
		File f1 = new File(sc.nextLine());
		System.out.println("Introduzca el segundo fichero");
		File f2 = new File(sc.nextLine());
		System.out.println("Introduzca el fichero donde se escribira el contenido");
		File f = new File(sc.nextLine());
		try (BufferedReader b1 = new BufferedReader(new FileReader(f1));
				BufferedReader b2 = new BufferedReader(new FileReader(f2));
				PrintWriter pw = new PrintWriter(new FileWriter(f))){
			String lineab1, lineab2;
			while((lineab1 = b1.readLine()) != null&& (lineab2 = b2.readLine()) != null) {
				if(!lineab1.equals(null)) {
				pw.println(lineab1);
				}
				if(!lineab2.equals(null)) {
				pw.println(lineab2);
				}
			}
		} catch (IOException e) {
			
		}
		sc.close();
	}
}
