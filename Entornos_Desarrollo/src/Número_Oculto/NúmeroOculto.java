package Número_Oculto;

import java.util.InputMismatchException;
import java.util.Iterator;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class NúmeroOculto {
	static Scanner sc = new Scanner(System.in);
	static Random generador = new Random();
	static final int rangoRandom = 20, rondas = 5;;

	public static void main(String[] args) {
		sc.useLocale(Locale.ENGLISH);

		int aleatorios = 3, numOculto;
		int numJugador, numOrdenador, puntosJugador = 0, puntosOrdenador = 0;

		if (rangoRandom < aleatorios) {
			System.out.println("La cantidad de números aleatorios no puede ser mayor o igual al rango de aleatorio");
			System.exit(0);
		}

		mostrarTemática();

		for (int i = 1; i <= rondas; i++) {
			int numsAleatorios[] = new int[aleatorios];
			numsAleatorios = generarNumsAleat(aleatorios);
			numOculto = numsAleatorios[0];

			System.out.println("=============== RONDA Nº " + i + " ===============");

			numJugador = pedirNumero();
			puntosJugador += puntos(numJugador, numOculto, numsAleatorios);

			numOrdenador = generador.nextInt(rangoRandom);
			System.out.println("Número del ordenador: " + numOrdenador);
			puntosOrdenador += puntos(numOrdenador, numOculto, numsAleatorios);

			System.out.println("-----------------------------");

			System.out.println("Puntos Jugador: " + puntosJugador);
			System.out.println("Puntos Ordenador: " + puntosOrdenador);
			System.out.println("------------------------------");
			System.out.println("Los números secretos eran: ");
			mostrarNumerosSecretos(numsAleatorios);
			System.out.println("El número oculto era: " + numOculto);
			System.out.println(" ");
		}

		System.out.println("==========================================");
		System.out.println("PUNTUACIÓN FINAL");
		System.out.println("Jugador: " + puntosJugador);
		System.out.println("Ordenador: " + puntosOrdenador);
		if (puntosOrdenador > puntosJugador) {
			System.out.println("Gana el Ordenador");
		} else {
			if (puntosOrdenador < puntosJugador) {
				System.out.println("Gana el Jugador");
			} else {
				System.out.println("Empate!");
			}
		}

	}

	public static void mostrarTemática() {
		System.out.println("🎯 ¡Bienvenido a \"Encuentra el Número Oculto\"!");
		System.out.println("Prepárate para poner a prueba tu intuición.");
		System.out.println("En cada ronda se crean 3 números secretos entre 0 y " + (rangoRandom - 1)
				+ ", pero solo uno es el Número Oculto.");
		System.out.println("🔹 Adivina el Número Oculto y gana +6 puntos.");
		System.out.println("🔹 Acierta uno de los otros números y suma +3 puntos.");
		System.out.println("🔹 Si no aciertas ninguno, pierdes -3 puntos.");
		System.out.println(
				"Juegas contra el ordenador, y tras " + rondas + " rondas, el que tenga más puntos será el ganador.");
		System.out.println("");
	}

	public static int[] generarNumsAleat(int cantidad) {
		int numsAleat[] = new int[cantidad];
		int num;
		for (int i = 0; i < numsAleat.length; i++) {
			do {
				num = generador.nextInt(rangoRandom);
			} while (buscarEnArray(numsAleat, num, i));
			numsAleat[i] = num;
		}

		return numsAleat;
	}

	public static boolean buscarEnArray(int array[], int num, int limite) {
		boolean encontrado = false;
		int n;
		// se puede optimizar cuando sepamos más de arrays
		for (int i = 0; i < limite; i++) {
			n = array[i];
			if (num == n) {
				encontrado = true;
			}
		}
		return encontrado;
	}

	public static int pedirNumero() {
		int numero = 0;
		boolean correcto = false;
		do {
			System.out.print("Anota un número: ");
			try {
				numero = sc.nextInt();
			} catch (InputMismatchException e) {
				System.out.println("No es un Entero");
				sc.nextLine();
			}
		} while (!correcto);
		return numero;
	}

	public static int puntos(int num, int numOculto, int secretos[]) {
		for (int i = 1; i < secretos.length; i++) {
			if (num == secretos[i]) {
				return 3;
			}
		}
		if (num == numOculto) {
			return 6;
		}
		return -3;
	}

	public static void mostrarNumerosSecretos(int secretos[]) {
		for (int i = 1; i < secretos.length; i++) {
			System.out.println(" --> " + secretos[i]);
		}
	};
}
