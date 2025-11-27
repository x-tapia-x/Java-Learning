package Número_Oculto;

import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class Número_Oculto_Official {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int numAleatorioUno, numAleatorioDos, numOculto, contRondas = 0;
		int numJugador, numOrdenador, puntosJugador = 0, puntosOrdenador = 0;
		final int rangoRandom = 20, rondas = 5;

		Random generador = new Random();

		/*
		 * System.out.println("Bienvenido a “Encuentra el número oculto”");
		 * System.out.println(" - Se generan 3 números entre el 0 y " + (rangoRandom -
		 * 1)); System.out.println(" - Uno de ellos es el Oculto");
		 * System.out.println(" - Si adivinas el número Oculto tienes +6 puntos");
		 * System.out.println(" - Si adivinas cualquiera de los otros números +3 puntos"
		 * ); System.out.println(" - Si no adivinas ninguno -3");
		 * System.out.println(" - Juegas contra el ordenador");
		 * System.out.println(" - Gana el que tenga más puntos");
		 * System.out.println(" - Nº de rondas: " + rondas); System.out.println("");
		 */

		System.out.println("🎯 ¡Bienvenido a “Encuentra el Número Oculto”!");
		System.out.println("Prepárate para poner a prueba tu intuición.");
		System.out.println("En cada ronda se crean 3 números secretos entre 0 y " + (rangoRandom - 1)
				+ ", pero solo uno es el Número Oculto.");
		System.out.println("🔹 Adivina el Número Oculto y gana +6 puntos.");
		System.out.println("🔹 Acierta uno de los otros números y suma +3 puntos.");
		System.out.println("🔹 Si no aciertas ninguno, pierdes -3 puntos.");
		System.out.println(
				"Juegas contra el ordenador, y tras " + rondas + " rondas, el que tenga más puntos será el ganador.");
		System.out.println("");

		while (contRondas < rondas) {
			contRondas++;
			System.out.println("---------- RONDA Nº " + contRondas + " -------------");
			numAleatorioUno = generador.nextInt(rangoRandom);
			numAleatorioDos = generador.nextInt(rangoRandom);

			while (numAleatorioUno == numAleatorioDos) {
				numAleatorioDos = generador.nextInt(rangoRandom);
			}

			numOculto = generador.nextInt(rangoRandom);
			while (numAleatorioUno == numOculto || numAleatorioDos == numOculto) {
				numOculto = generador.nextInt(rangoRandom);

			}

			// LUEGO BORRAR
			/*
			 * System.out.println("Número aleatorio Uno: " + numAleatorioUno);
			 * System.out.println("Número aleatorio Dos " + numAleatorioDos);
			 * System.out.println("Número oculto: " + numOculto);
			 */

			// Turno Jugador
			do {
				System.out.print("Ingresa un número(0-19): ");
				numJugador = sc.nextInt();
			} while (numJugador < 0 || numJugador >= rangoRandom);
			// Si el jugador ingresa un número que no está en el rango permitido, le pedimos
			// otra vez el número

			if (numJugador == numAleatorioUno || numJugador == numAleatorioDos) {
				puntosJugador += 3;
			} else if (numJugador == numOculto) {
				puntosJugador += 6;
			} else {
				puntosJugador -= 3;
			}

			// Turno Ordenador
			numOrdenador = generador.nextInt(rangoRandom);
			// Se debe mostrar el número que introduce el ordenador?
			System.out.println("Número del ordenador: " + numOrdenador);

			if (numOrdenador == numAleatorioUno || numOrdenador == numAleatorioDos) {
				puntosOrdenador += 3;
			} else if (numOrdenador == numOculto) {
				puntosOrdenador += 6;
			} else {
				puntosOrdenador -= 3;
			}
			System.out.println("-------------------------");

			System.out.println("Puntos Jugador: " + puntosJugador);
			System.out.println("Puntos Ordenador: " + puntosOrdenador);
			System.out.println("-------------------------");
			System.out.println("Los números secretos eran: " + numAleatorioUno + " - " + numAleatorioDos);
			System.out.println("El número oculto era: " + numOculto);
			System.out.println(" ");
		}
		if (puntosOrdenador > puntosJugador) {
			System.out.println("Lo siento, ha ganado el Ordenador");
		} else {
			if (puntosOrdenador < puntosJugador) {
				System.out.println("Enhorabuena, has ganado!");
			} else {
				System.out.println("Ups, un empate");
			}
		}
		sc.close();

	}

}
