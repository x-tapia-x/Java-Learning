package Practica_15.Colec_Ejer_04_HashMap_Alumnos;

import java.util.HashMap;
import java.util.Locale;
import java.util.Scanner;

public class Colec_Ejer_04 {
	static Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
	static HashMap<String, Double> alumnos = new HashMap<String, Double>();

	public static void main(String[] args) {

		alumnos.put("Geison", 7.2);
		mostrarAlumnos();
		alumnos.put("Franklin", 2.5);
		mostrarAlumnos();
		alumnos.put("Karoll", 4.5);
		mostrarAlumnos();
		alumnos.put("Fabricio", 8.6);
		mostrarAlumnos();
		alumnos.put("Carlos", 1.9);
		mostrarAlumnos();

		int opt, pos;
		Double nota;
		String nombre;
		do {
			System.out.println("1. Alta");
			System.out.println("2. Modificar la nota");
			System.out.println("3. Sustituir un alumno por otro");
			System.out.println("4. Borrar");
			System.out.println("5. Buscar");
			System.out.println("6. Salir");
			System.out.print("Opción: ");
			opt = sc.nextInt();

			sc.nextLine();

			switch (opt) {
			case 1:
				System.out.print("Nombre: ");
				nombre = sc.nextLine();
				if (!alumnos.containsKey(nombre)) {
					System.out.print("Nota: ");
					nota = sc.nextDouble();
					alumnos.put(nombre, nota);
				} else {
					System.out.println("Ya existe este alumno");
				}
				break;
			case 2:
				System.out.println("Nombre: ");
				nombre = sc.nextLine();
				if (alumnos.containsKey(nombre)) {
					System.out.print("Nueva nota: ");
					nota = sc.nextDouble();
					alumnos.put(nombre, nota);
				} else {
					System.out.println("No exite el alumno");
				}
				break;
			case 3:
				// FIX
				System.out.print("Nombre: ");
				nombre = sc.nextLine();
				if (alumnos.containsKey(nombre)) {
					System.out.print("Nuevo nombre: ");
					nombre = sc.nextLine();
					if (!alumnos.containsKey(nombre)) {
						alumnos.remove(nombre); // eliminamos el anterior alumno solo si el nuevo es correcto
						System.out.print("Nueva nota: ");
						nota = sc.nextDouble();
						alumnos.put(nombre, nota);
					} else {
						System.out.println("Ya existe el alumno");
					}
				} else {
					System.out.println("No exite el alumno");
				}
				break;
			case 4:
				System.out.print("Nombre: ");
				nombre = sc.nextLine();
				if (alumnos.containsKey(nombre)) {
					alumnos.remove(nombre);
				} else {
					System.out.println("No exite el alumno");
				}
				break;
			case 5:
				System.out.print("Nombre: ");
				nombre = sc.nextLine();
				if (alumnos.containsKey(nombre)) {
					System.out.println("El alumno está en clase");
				} else {
					System.out.println("El alumno no existe");
				}
				break;
			case 6:
				mostrarAlumnos();
				break;
			}
		} while (opt != 6);
		System.out.println(" === Fin del programa === ");

	}

	public static void mostrarAlumnos() {
		for (String name : alumnos.keySet()) {
			System.out.println("Clave: " + name + " --> " + "" + "Valor: " + alumnos.get(name));
		}
	}
}
