package ejercicios_Arrays;

import java.util.Arrays;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class Arrays_Ejer_09_v2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);
		String peliculas[] = { "Los Ilusionistas", "Del Revés", "Titanic", "Jurassic Park", "Jurassic World",
				"Toy Story", "Frozen", "Blanca Nieves", "Rápidos y Furiosos", "El Conjuro", "Annabelle",
				"Buscando a Nemo", "El Rey León", "Godzilla", "El Show de Truman", "Escape Room", "Narnia", "Zootopia",
				"Yo Antes de Ti", "Avatar", "Vengadores", "Iron Man", "Capitán América", "Spider-Man", "Batman",
				"Superman", "Wonder Woman", "Harry Potter", "El Señor de los Anillos", "El Hobbit", "Star Wars",
				"Inception", "Interstellar", "Creed", "Piratas del Caribe", "Indiana Jones", "Transformers",
				"Misión Imposible", "Kung Fu Panda", "Ratatouille", "Los juegos del hambre", "Buscando a Dory",
				"La Monja", "Divergente", "La sirenita", "Cómo Entrenar a tu Dragón", "Madagascar", "El Gato con Botas",
				"La Era de Hielo", "Big Hero", "Destino Final", "Insidious", "La Matanza de Texas", "Titanic",
				"El Diario de Noa", "Crepúsculo", "Diario de una Pasión" };

		int intentosMax = 5;
		Random r = new Random();
		String arrayPeli[];
		String arrayAdivinado[];
		int numsAntes[] = new int[peliculas.length];
		// El numero random puede hacer que la pelicula vuelva a ser la
		// misma, si este
		// se repite, por lo que lo vamos a controlar
		int puntos = 0;

		do {

			int numR = r.nextInt(peliculas.length);
			int intentos = 0;

			String palabra = peliculas[numR].toUpperCase();
			String letra;

			arrayPeli = palabra.split("");
			arrayAdivinado = new String[arrayPeli.length];

			rellenarArrayAdivinado(arrayAdivinado, arrayPeli);

			mostrarAcertado(arrayAdivinado);

			System.out.println();
			do {
				System.out.print("Escribe una letra: ");
				letra = sc.nextLine();
				if (!verificarLetra(arrayPeli, arrayAdivinado, letra)) {
					intentos++;
				}
				;
				mostrarAcertado(arrayAdivinado);
				if (comprobarAcertado(arrayAdivinado, arrayPeli)) {
					break;
				}
				System.out.println(" Intentos: " + (intentosMax - intentos));
			} while (intentos < intentosMax);

			if (comprobarAcertado(arrayAdivinado, arrayPeli)) {
				System.out.println("Haz acertado la palabra!");
				System.out.println("Seguimos jugando");
				System.out.println("-----------------------------");
				puntos += 3;
				System.out.println();
			} else {
				System.out.println("Lo lamento, se acabaron tus intentos");
				System.out.println("La palabra era: " + palabra);
				System.out.println("Fin del juego");
			}
		} while (comprobarAcertado(arrayAdivinado, arrayPeli));
		System.out.println("=====================================");
		System.out.println("Puntos Obtenidos: " + puntos);
		sc.close();
	}

	public static void rellenarArrayAdivinado(String acertado[], String peli[]) {
		acertado[0] = peli[0];
		acertado[peli.length - 1] = peli[peli.length - 1];
		for (int i = 1; i < acertado.length - 1; i++) {
			if (peli[i].equals(" ")) {
				acertado[i] = " ";
			} else {
				acertado[i] = "_";
			}
		}
	}

	public static boolean verificarLetra(String peli[], String acertado[], String l) {
		int cont = 0;
		// for (int i = 1; i < acertado.length - 1; i++) {
		// verificar si la letra ya ha sido introducida antes validandola en las letras
		// del array acertado, eso se controlará con excepciones, PREGUNTAR a begoña si
		// se tiene que controlar eso y si se cuenta como intento fallido o como 0;
		// Sería una excepcion propia que se retorne y afuera decirle un mensaje de esa
		// letra ya se ha introducido anterior mente
		// }

		for (int i = 1; i < peli.length - 1; i++) {
			if (!peli[i].equals(" ")) {
				if (peli[i].equalsIgnoreCase(l)) {
					acertado[i] = peli[i];
					cont++;
				}
			}
		}
		if (cont == 0) {
			return false;
		} else {
			return true;
		}

	}

	public static void mostrarAcertado(String acertado[]) {
		System.out.print(" ");
		for (int i = 0; i < acertado.length; i++) {
			System.out.print(acertado[i] + " ");
		}
		System.out.println();
	}

	public static boolean comprobarAcertado(String acertado[], String peli[]) {
		for (int i = 0; i < peli.length; i++) {
			if (!peli[i].equalsIgnoreCase(acertado[i])) {
				return false;
			}
		}
		return true;
	}
}
