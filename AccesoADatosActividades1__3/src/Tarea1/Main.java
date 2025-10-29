package Tarea1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) throws GeneroNoValidoExcepcion {
			Scanner sc = new Scanner(System.in); 
			List<Alumno> listaAlumnos = new ArrayList<>();
			int nia,dia,mes,anio;
			String nombre,apellidos,ciclo,curso,grupo;
			char genero;
			System.out.println("¿Desea introducir un alumno?");
			String respuesta = sc.nextLine();
			while(respuesta.equalsIgnoreCase("si")) {
				System.out.println("Nia:");
				nia= sc.nextInt();
				sc.nextLine();
				System.out.println("Nombre:");
				nombre = sc.nextLine();
				System.out.println("Apellidos:");
				apellidos = sc.nextLine();
				System.out.println("Curso:");
				curso = sc.nextLine();
				System.out.println("Ciclo:");
				ciclo = sc.nextLine();
				System.out.println("Grupo:");
				grupo = sc.nextLine();
				System.out.println("Genero:");
				genero = sc.nextLine().charAt(0);
				System.out.println("Año de nacimiento:");
				anio = sc.nextInt();
				System.out.println("Mes de nacimiento:");
				mes = sc.nextInt();
				System.out.println("Dia de nacimiento:");
				dia = sc.nextInt();
				sc.nextLine();
				Alumno a = new Alumno(nia,nombre,apellidos,ciclo,curso,grupo,genero,anio,mes,dia);
				listaAlumnos.add(a);
				System.out.println("¿Desea introducir otro alumno?");
				respuesta = sc.nextLine();
		}
			System.out.println("¿Quiere ver sus alumnos ordenados por el nia?");
			String respuesta2 = sc.nextLine();
			if(respuesta2.equalsIgnoreCase("Si")) {
				ArrayList<Alumno> ListaOrdenada = new ArrayList<Alumno>(listaAlumnos);
				ListaOrdenada.sort(Comparator.comparingInt(p->p.getNia()));
				System.out.println(ListaOrdenada);
			} else {
				System.out.println(listaAlumnos);
			}
		sc.close();
	}
}
