package Matrices_Ejer_04_Bingo;

import java.util.Random;

public class Matriz_Ejer_04 {

	public static void main(String[] args) {

		Jugador[] jugadores = new Jugador[10];
		int bolas[] = new int[80];

		jugadores[0] = new Jugador("Geison");
		jugadores[1] = new Jugador("Franklin");
		jugadores[2] = new Jugador("Karoll");
		jugadores[3] = new Jugador("Edwin");
		jugadores[4] = new Jugador("Pablo");
		jugadores[5] = new Jugador("Nico");
		jugadores[6] = new Jugador("Rodrigo");
		jugadores[7] = new Jugador("Jenny");
		jugadores[8] = new Jugador("Salma");
		jugadores[9] = new Jugador("Lucía");

		for (int i = 0; i < jugadores.length; i++) {
			// AQUI MUESTRO USANDO EL GET NOMBRE Y GET CARTON
			System.out.println("Nombre: " + jugadores[i].getNombre());
			int cartonJugador[][] = jugadores[i].getCarton();
			System.out.println("Carton: ");
			jugadores[i].mostrarCarton();
			System.out.println();
		}

		Random r = new Random();
		int bola;
		int contBolas = 0;
		boolean jugadorHaGanado = false;

		do {
			do {
				bola = r.nextInt(80) + 1;
				// System.out.println("Bola: " + bola);
			} while (buscarNumArray(bola, bolas));
			// System.out.println("Bola Agregada: " + bola);
			bolas[contBolas] = bola;
			contBolas++;
			System.out.println(contBolas + ". Bola: " + bola);
			for (int i = 0; i < jugadores.length; i++) {
				if (jugadores[i].anotarBola(bola)) {
					System.out.println("- "+jugadores[i].getNombre());
					// Estos jugadores tenian esa bola
					if (jugadores[i].hayLinea()) {
						System.out.println(" Ha hecho una línea");
						if (jugadores[i].hayBingo()) {
							System.out.println(" BINGO!!");
							jugadorHaGanado = true;
						}
					}
				}

				// if (jugadorHaGanado)
				// break; // considera solo al primer jugador que hace GINGO
			}
			System.out.println();
		} while (contBolas < 80 && !jugadorHaGanado);

		for (int i = 0; i < jugadores.length; i++) {
			// AQUI MUESTRO USANDO UN OBJETO
			jugadores[i].mostrarJugadorYCarton();
		}

	}

	public static boolean buscarNumArray(int n, int[] array) {
		for (int i = 0; i < array.length; i++) {
			if (array[i] == n) {
				return true;
			}
		}
		return false;
	}

}
