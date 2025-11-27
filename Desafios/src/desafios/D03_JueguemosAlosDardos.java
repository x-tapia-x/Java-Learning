package desafios;

import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class D03_JueguemosAlosDardos {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int puntosJ1 = 501, puntosJ2 = 501, puntos, turnos = 20, turno = 0;
		int dardo1, dardo2, dardo3, tirada;
		Random r = new Random();

		do {
			turno++;
			System.out.println("======= TURNO Nº " + turno + " =======");
			for (int i = 1; i <= 2; i++) {
				dardo1 = r.nextInt(20) + 1;
				dardo2 = r.nextInt(20) + 1;
				dardo3 = r.nextInt(20) + 1;
				tirada = dardo1 + dardo2 + dardo3;

				if (i == 1) {
					System.out.println("---- Jugador 1 ----");
					if ((puntosJ1 - tirada) < 0) {
						puntos = puntosJ1;
					} else {
						puntosJ1 -= tirada;
						puntos = puntosJ1;
					}
				} else {
					System.out.println("---- Jugador 2 ----");
					if ((puntosJ2 - tirada) < 0) {
						puntos = puntosJ2;
					} else {
						puntosJ2 -= tirada;
						puntos = puntosJ2;
					}
				}

				System.out.println("🎯 Dardo 1: " + dardo1);
				System.out.println("🎯 Dardo 2: " + dardo2);
				System.out.println("🎯 Dardo 2: " + dardo3);
				System.out.println("💥 Total Tirada: -" + tirada);
				System.out.println("Te quedan: " + puntos + " pts");

			}
			System.out.println();

		} while (puntosJ1 > 0 && puntosJ2 > 0 && turno < turnos);

		if (puntosJ1 == 0 && puntosJ2 == 0) {
			System.out.println("Empate");
		} else {
			if (puntosJ1 == 0) {
				System.out.println("Ha ganado el Jugador 1");
			} else {
				if (puntosJ2 == 0) {
					System.out.println("Ha ganado el Jugador 2");
				} else {
					if (puntosJ1 < puntosJ2) {
						System.out.println("Ha ganadoel jugador 1 con " + puntosJ1 + " pnts");
					} else {
						if (puntosJ1 > puntosJ2) {
							System.out.println("Ha ganadoel jugador 2 con " + puntosJ2 + " pnts");
						} else {
							System.out.println("Empate");
						}
					}
				}
			}
		}
		sc.close();
	}
}
