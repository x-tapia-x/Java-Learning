package Número_Oculto;

import java.util.InputMismatchException;
import java.util.Iterator;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class Número_Oculto_Oficial {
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
			// podria declarar numOculto y numsAleatorios como static y no enviarlos cada
			// vez que se usa la función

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
			// System.out.println("Lo siento, ha ganado el Ordenador");
			System.out.println(mensajeGanaOrdenador());
		} else {
			if (puntosOrdenador < puntosJugador) {
				System.out.println(mensajeGanaJugador());
			} else {
				System.out.println(mensajeEmpate());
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
				if (numero >= 0 && numero < rangoRandom) {
					correcto = true;
					// en principio no se debe validar esto
				}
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

	public static String mensajeGanaOrdenador() {
		String mensajes[] = { "Lo siento, ha ganado el Ordenador", "El ordenador se lleva la victoria",
				"Ordenador ganador", "El CPU ha vencido esta vez", "Has perdido contra la máquina",
				"La inteligencia artificial domina hoy", "Ordenador triunfa sobre ti",
				"El Ordenador celebra su victoria", "Partida para el Ordenador", "El rival virtual ha ganado",
				"Victoria automática del ordenador", "El Ordenador es imparable", "Has caído ante el Ordenador",
				"El CPU gana con estilo", "Ordenador: 1, Jugador: 0", "El sistema se impone",
				"La máquina se lleva el premio", "Has sido derrotado por la IA", "El Ordenador se alza con la victoria",
				"No fue suficiente para vencer al Ordenador" };
		int aleatorio = generador.nextInt(20);
		return mensajes[aleatorio];
	}

	public static String mensajeGanaJugador() {
		String mensajes[] = { "Enhorabuena, has ganado!", "¡Felicidades! Has ganado la partida", "¡Tú ganas!",
				"Victoria del jugador", "Has vencido al Ordenador", "Jugador triunfa con éxito",
				"Has superado a la máquina", "Partida ganada por ti", "¡Eres el campeón de esta ronda!",
				"El jugador celebra su victoria", "Has ganado contra la inteligencia artificial",
				"La máquina se queda atrás", "Tú eres el vencedor", "Has vencido al rival virtual",
				"Jugador: 1, Ordenador: 0", "Victoria humana asegurada", "Has derrotado al CPU",
				"El Ordenador ha sido superado", "Partida ganada con destreza", "Has logrado la victoria final" };
		int aleatorio = generador.nextInt(20);
		return mensajes[aleatorio];
	}

	public static String mensajeEmpate() {
		String mensajes[] = { "Ups, un empate", "Empate técnico, nadie gana", "¡Es un empate!",
				"Ninguno se lleva la victoria", "Tablas en la partida", "Igualdad perfecta",
				"Ni tú ni el ordenador ganan", "Empate entre jugador y CPU", "Partida cerrada en empate",
				"Ambos empatan en esta ronda", "Empate histórico", "La máquina y tú están igualados",
				"Ronda sin vencedor", "Empate justo", "Tablas, todos felices", "Empate inesperado",
				"No hay ganador esta vez", "Ronda equilibrada, empate", "Partida terminada en tablas",
				"Nadie se lleva el triunfo" };
		int aleatorio = generador.nextInt(20);
		return mensajes[aleatorio];
	}
}
