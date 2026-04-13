package ejercicios.ejer01;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		ArrayList<Libro> libreria = new ArrayList<Libro>();
		Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
		int opt = 0;
		// Libros normales
		libreria.add(new Libro("1984", "George Orwell", "Debolsillo", 15));
		libreria.add(new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", "Cátedra", 25));
		libreria.add(new Libro("Cien años de soledad", "Gabriel García Márquez", "Sudamericana", 20));
		libreria.add(new Libro("El principito", "Antoine de Saint-Exupéry", "Salamandra", 12));
		libreria.add(new Libro("La sombra del viento", "Carlos Ruiz Zafón", "Planeta", 18));

		// Libros de texto
		libreria.add(new Texto("Matemáticas Básicas", "Luis Pérez", "Anaya", 30, "ESO", 0.15));
		libreria.add(new Texto("Física I", "María López", "Santillana", 35, "Bachillerato", 0.10));
		libreria.add(new Texto("Bases de Datos", "Juan Torres", "McGraw-Hill", 40, "DAW2", 0.20));
		libreria.add(new Texto("Sistemas Informáticos", "Ana Ruiz", "Editex", 38, "SMR1", 0.25));
		libreria.add(new Texto("Lenguajes de Marcas", "Pedro Gómez", "Ra-Ma", 28, "DAW1", 0.05));

		while (opt != 4) {
			System.out.println("Menu: ");
			System.out.println(" 1) Dar de alta un libro");
			System.out.println(" 2) Listar libros");
			System.out.println(" 3) Listar libros menores que");
			System.out.println(" 4) Salir");
			System.out.print("Opción: ");
			opt = sc.nextInt();
			String titulo, autor, editorial, curso;
			double precio, descuento;
			boolean texto;
			switch (opt) {
			case 1:
				sc.nextLine();
				System.out.print("Titulo: ");
				titulo = sc.nextLine();
				System.out.print("Autor: ");
				autor = sc.nextLine();
				System.out.print("Editorial: ");
				editorial = sc.nextLine();
				System.out.print("Precio: ");
				precio = sc.nextDouble();
				System.out.print("Es un libro de texto? (true/false): ");
				texto = sc.nextBoolean();
				if (texto) {
					System.out.print("Curso: ");
					curso = sc.nextLine();
					System.out.print("Descuento: ");
					descuento = sc.nextDouble();
					libreria.add(new Texto(titulo, autor, editorial, precio, curso, descuento));
				} else {
					libreria.add(new Libro(titulo, autor, editorial, precio));
				}
				break;
			case 2:
				Iterator<Libro> it = libreria.iterator();
				while (it.hasNext()) {
					System.out.println(it.next());
				}
				System.out.println("Ordenados: ");
				Collections.sort(libreria);
				Iterator<Libro> it1 = libreria.iterator();
				while (it1.hasNext()) {
					System.out.println(it1.next());
				}
				break;
			case 3:
				System.out.print("Precio: ");
				precio = sc.nextDouble();
				Iterator<Libro> it2 = libreria.iterator();
				while (it2.hasNext()) {
					Libro l1 = it2.next();
					if (l1.getPrecio() < precio) {
						System.out.println(l1);
					}
				}
				break;
			default:
				System.out.println("Adeu");
				break;
			}
		}
		System.out.println("FIN DEL PROGRAMA");
	}

}
