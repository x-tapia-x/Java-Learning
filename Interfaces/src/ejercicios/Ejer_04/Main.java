package ejercicios.Ejer_04;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
		Serie serie1 = new Serie("Teen Wolf", "Fantasía", 3);
		Serie serie2 = new Serie("The Vampire Diaries", "Terror", 8);
		Serie serie3 = new Serie("The Rain", "Drama");

		videoJuego vj1 = new videoJuego("Minecraft", "Aventura", "Mojang", 2);
		videoJuego vj2 = new videoJuego("Fortnite", "Battle Royale", "Epic Games", 3);
		videoJuego vj3 = new videoJuego("League of Legends", "MOBA", "Riot Games", 3);
		videoJuego vj4 = new videoJuego("GTA V", "Acción", "Rockstar Games", 2);

		ArrayList<Prestable> prestables = new ArrayList<Prestable>();
		prestables.add(serie1);
		prestables.add(serie2);
		prestables.add(serie3);
		prestables.add(vj1);
		prestables.add(vj2);
		prestables.add(vj3);
		prestables.add(vj4);
		int opt;
		do {
			do {

				System.out.println("--- OPCIONES ---");
				System.out.println("1) Mostrar todos");
				System.out.println("2) Prestar");
				System.out.println("3) Devolver");
				System.out.println("4) Estado");
				System.out.println("5) Salir");
				System.out.print("Opción: ");
				opt = sc.nextInt();
			} while (opt < 0 && opt > 5);

			int pos;
			String titulo;
			switch (opt) {
			case 1:
				for (Prestable prestable : prestables) {
					System.out.println(prestable);
				}
				break;
			case 2:
				sc.nextLine();
				System.out.print("Titulo: ");
				titulo = sc.nextLine();
				pos = buscarTitulo(titulo, prestables);
				if (pos >= 0) {
					if (prestables.get(pos).prestar()) {
						System.out.println("Prestado con éxito");
						System.out.println(prestables.get(pos));
					} else {
						System.out.println("Ya está prestado. No se puede prestar");
					}
				} else {
					System.out.println("Prestable no encontrado");
				}
				break;
			case 3:
				sc.nextLine();
				System.out.print("Titulo: ");
				titulo = sc.nextLine();
				pos = buscarTitulo(titulo, prestables);
				if (pos >= 0) {
					if (prestables.get(pos).devolver()) {
						System.out.println(prestables.get(pos));
						System.out.println("Devuelto con éxito");
					} else {
						System.out.println("Ya está aquí. No se puede devolver otro");
						// está bien?
					}
				} else {
					System.out.println("Prestable no encontrado");
				}
				break;
			case 4:
				sc.nextLine();
				System.out.print("Titulo: ");
				titulo = sc.nextLine();
				pos = buscarTitulo(titulo, prestables);
				if (pos >= 0) {
					System.out.println("Prestado: " + prestables.get(pos).isEntregado());
				} else {
					System.out.println("No encontrado");
				}
				break;
			default:
				break;
			}
		} while (opt != 5);
		System.out.println("Recaudado Series: " + Serie.getRecaudado());
		System.out.println("Recaudado Video Juegos: " + videoJuego.getRecaudado());
	}

	/*
	public static int buscarTitulo(String titulo, ArrayList<Prestable> prestables) {
		for (int i = 0; i < prestables.size(); i++) {
			if (prestables.get(i) instanceof Serie)
				if (((Serie) prestables.get(i)).getTitulo().equals(titulo)) {
					return i;
				}
			if (prestables.get(i) instanceof videoJuego)
				if (((videoJuego) prestables.get(i)).getTitulo().equals(titulo)) {
					return i;
				}
		}
		return -1;
	}
	*/

	public static int buscarTitulo(String titulo, ArrayList<Prestable> prestables) {
		for (int i = 0; i < prestables.size(); i++) {
			
				if (prestables.get(i).getTitulo().equals(titulo)) 
					return i;
			
		}
		return -1;
	}
	
}
