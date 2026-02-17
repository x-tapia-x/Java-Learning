package Practica_15.Colec_Ejer_01_Alumnos;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Scanner;

public class Colec_Ejer_01_Iterator {

	public static void main(String[] args) {
		ArrayList<Alumno> alumnos = new ArrayList<Alumno>();
		Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
		int opt, pos;
		double nota;
		String nombre;
		do {
			System.out.println("1. Alta");
			System.out.println("2. Modificar");
			System.out.println("3. Sustituir");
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
				pos = buscar(alumnos, nombre);
				if (pos != -1) {
					System.out.println("Ya existe este alumno");
				} else {
					System.out.print("Nota: ");
					nota = sc.nextDouble();
					// Alumno al = new Alumno(nombre, nota);
					// alumnos.add(al);
					alumnos.add(new Alumno(nombre, nota));
				}
				break;
			case 2:
				System.out.print("Nombre: ");
				nombre = sc.nextLine();
				pos = buscar(alumnos, nombre);
				if (pos == -1) {
					System.out.println("No existe este alumno");
				} else {
					System.out.print("Nueva nota: ");
					nota = sc.nextDouble();
					alumnos.get(pos).setNota(nota);
				}
			case 3:
				System.out.print("Nombre: ");
				nombre = sc.nextLine();
				pos = buscar(alumnos, nombre);
				if (pos == -1) {
					System.out.println("NO existe este alumno");
				} else {
					System.out.print("Nuevo nombre: ");
					nombre = sc.nextLine();
					pos = buscar(alumnos, nombre);
					if (pos != -1) {
						System.out.println("YA existe este alumno");
					} else {
						System.out.print("Nueva nota: ");
						nota = sc.nextDouble();
						Alumno a = new Alumno(nombre, nota);
						alumnos.set(pos, a);
					}
				}
			case 4:
				System.out.println("Nombre: ");
				nombre = sc.nextLine();
				pos = buscar(alumnos, nombre);
				if (pos == -1) {
					System.out.println("NO existe este alumno");
				} else {
					alumnos.remove(pos);
				}
				break;
			case 5:
				System.out.print("Nombre: ");
				nombre = sc.nextLine();
				pos = buscar(alumnos, nombre);
				pos = alumnos.indexOf(new Alumno(nombre));

				if (pos == -1) {
					System.out.println("No está");
				} else {
					System.out.print("Datos del alumno: " + alumnos.get(pos));
				}

				pos = alumnos.indexOf(new Alumno(nombre));

				System.out.println(pos);
				if (pos == -1) {
					System.out.println("No está");
				} else {
					System.out.print("Datos del alumno: " + alumnos.get(pos));
				}
				break;
			}
		} while (opt != 6);
		Iterator<Alumno> it = alumnos.iterator();
		while (it.hasNext()) {
			System.out.println(it.next());
		}
		System.out.println(" === FIN DEL PROGRAMA === ");

	}

	public static int buscar(ArrayList<Alumno> alumnos, String nombre) {
		for (int i = 0; i < alumnos.size(); i++) {
			if (alumnos.get(i).getNombre().equalsIgnoreCase(nombre))
				return i;
		}
		return -1;
	}
}
