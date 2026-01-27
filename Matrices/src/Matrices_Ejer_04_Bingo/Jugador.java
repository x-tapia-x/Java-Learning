package Matrices_Ejer_04_Bingo;

import java.util.Arrays;
import java.util.Random;

public class Jugador {

	private String nombre;
	private int carton[][] = new int[4][5];

	public Jugador(String name) {
		nombre = name;
		rellenarCarton(carton);
	}

	private void rellenarCarton(int[][] carton) {
		Random r = new Random();

		int num;
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 5; j++) {
				do {
					num = r.nextInt(20) + 1;
					num = num + (i * 20);
					// System.out.println(num);
					// if (buscarNum(num, carton)) {
					// System.out.println("Se repite");
					// };
				} while (buscarNum(num, carton));
				carton[i][j] = num;
			}
			Arrays.sort(carton[i]);
		}
	}

	private boolean buscarNum(int n, int[][] carton) {
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 5; j++) {
				if (carton[i][j] == n) {
					return true;
				}
			}
		}
		return false;
	}

	boolean anotarBola(int n) {
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 5; j++) {
				if (carton[i][j] == n) {
					carton[i][j] = 0;
					return true;
				}
			}
		}
		return false;
	}

	boolean hayLinea() {
		int cont, i, j;
		for (i = 0; i < 4; i++) {
			cont = 0;
			for (j = 0; j < 5; j++) {
				if (carton[i][j] == 0) {
					cont++;
				}
			}
			if (cont == 5) {
				for (int j2 = 0; j2 < cont; j2++) {
					carton[i][j2] = -1;
				}
				return true;
			}
		}
		for (i = 0; i < 5; i++) {
			cont = 0;
			for (j = 0; j < 4; j++) {
				if (carton[j][i] == 0) {
					cont++;
				}
			}
			if (cont == 4) {
				for (int j2 = 0; j2 < cont; j2++) {
					carton[j2][i] = -1;
				}
				return true;
			}
		}
		return false;
	}

	boolean hayBingo() {
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 5; j++) {
				if (carton[i][j] != -1)
					return false;
			}
		}
		return true;
	}

	public String getNombre() {
		return nombre;
	}

	public int[][] getCarton() {
		return carton;
	}

	public void mostrarJugadorYCarton() {
		System.out.println("Nombre: " + nombre);
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 5; j++) {
				System.out.print(carton[i][j] + " ");
			}
			System.out.println();
		}
		System.out.println();
	}

	public void mostrarCarton() {
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 5; j++) {
				System.out.print(carton[i][j] + " ");
			}
			System.out.println();
		}
	}

	@Override
	public String toString() {
		return "Jugador [nombre=" + nombre + ", carton=" + Arrays.toString(carton) + "]";
	}

}
