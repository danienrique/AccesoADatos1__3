package Tarea2;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Tarea2_1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("intrduzca el nombre del fichero a buscar");
		String rutaIntroducida = sc.nextLine();
		File f = new File(rutaIntroducida);
		if(!f.exists()) {
			try {
				f.createNewFile();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		try (BufferedReader br = new BufferedReader(new FileReader(f))) {
			@SuppressWarnings("unused")
			String i;
			while ((i = br.readLine()) != null) {
				System.out.println(br.readLine());
			}
		} catch (IOException e) {
			System.out.println(e.getStackTrace());
		}
		sc.close();
	}

}
