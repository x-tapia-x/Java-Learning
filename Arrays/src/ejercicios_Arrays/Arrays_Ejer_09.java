package ejercicios_Arrays;

import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class Arrays_Ejer_09 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);
		String peliculas[] = { "Los Ilusionistas", "Del Revés", "Titanic", "Jurassic Park", "Jurassic World",
				"Toy Story", "Frozen", "Blanca Nieves", "Rápidos y Furiosos", "El Conjuro", "Annabelle",
				"Buscando a Nemo", "El Rey León", "Godzilla", "El Show de Truman", "Escape Room", "Narnia", "Zootopia",
				
				"Yo Antes de Ti", "Moana" };
		int oportunidades = 5;
		Random r = new Random();
		int numR = r.nextInt(20);

		String palabra = peliculas[numR].toUpperCase();
		char primeraLetra = palabra.charAt(0);
		char ultimaLetra = palabra.charAt(palabra.length() - 1);
		System.out.println(primeraLetra + " ... " + ultimaLetra);
		System.out.println(vecesLetra(palabra, primeraLetra) + " ... " + vecesLetra(palabra, ultimaLetra));
		char letra;
		for (int i = 0; i < oportunidades; i++) {
			System.out.print("Escribe una letra: ");
			letra = sc.nextLine().charAt(0);
			System.out.println("Aparece: " + vecesLetra(palabra, letra) + " veces");
		}

		sc.close();
	}

	public static int vecesLetra(String cadena, char l) {
		char letra;
		int cont = 0;
		l = Character.toUpperCase(l);
		for (int i = 0; i < cadena.length(); i++) {
			letra = cadena.charAt(i);
			if (letra == l) {
				cont++;
			}
		}
		return cont;
	}

}
