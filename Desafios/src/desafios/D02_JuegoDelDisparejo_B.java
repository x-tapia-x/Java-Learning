package desafios;

import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class D02_JuegoDelDisparejo_B {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);
		int moneda, tiradas = 5;
		char jugador1 = ' ', jugador2 = ' ', jugador3 = ' ', monedaX = ' ';

		Random r = new Random();

		for (int t = 1; t <= tiradas; t++) {
			System.out.println("--- Tirada Nº "+t+" ---");
			for (int i = 1; i <= 3; i++) {
				moneda = r.nextInt(2) + 1;
				if (moneda == 1) {
					monedaX = 'C';
				} else {
					monedaX = 'S';
				}
				if (i == 1) {
					jugador1 = monedaX;
					System.out.println("Jugador 1: " + monedaX);
				} else {
					if (i == 2) {
						jugador2 = monedaX;
						System.out.println("Jugador 2: " + monedaX);
					} else {
						jugador3 = monedaX;
						System.out.println("Jugador 3: " + monedaX);
					}
				}
			}

			if (jugador1 == jugador2) {
				if (jugador1 != jugador3) {
					System.out.println("Gana el jugador 3");
				} else {
					System.out.println("Empate");
				}
			} else {
				if (jugador1 == jugador3) {
					if (jugador1 != jugador2) {
						System.out.println("Gana el jugador 2");
					} else {
						System.out.println("Empate");
					}
				} else {
					if (jugador2 == jugador3) {
						if (jugador2 != jugador1) {
							System.out.println("Gana el jugador 1");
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
