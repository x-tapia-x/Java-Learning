package Matrices_Ejercicios;
import java.util.Scanner;
import java.util.Random;
public class Matriz_Ejer_05_Barcos {
	public static final String ANSI_CYAN = "\u001B[36m";
	public static final String ANSI_RED = "\u001B[31m";
	public static final String ANSI_BLACK = "\u001B[30m";
	public static final String ANSI_GREEN = "\u001B[32m";
	public static final String ANSI_YELLOW = "\u001B[33m";
	public static final String ANSI_BLUE = "\u001B[34m";
	public static final String ANSI_ORANGE = "\u001B[38;5;208m";
	public static final String ANSI_PURPLE = "\u001B[35m";
	public static final String ANSI_WHITE = "\u001B[37m";
	public static final String ANSI_RESET = "\u001B[0m";
	public static final String BG_WHITE = "\u001B[47m";
	public static final String BG_BLACK = "\u001B[40m";
	public static final String BG_RED = "\u001B[41m";
	public static final String BG_GREEN = "\u001B[42m";
	public static final String BG_YELLOW = "\u001B[43m";
	public static final String BG_BLUE = "\u001B[44m";
	public static final String BG_PURPLE = "\u001B[45m";
	public static final String BG_CYAN = "\u001B[46m";
	public static final String BG_ORANGE = "\u001B[48;5;208m";
	static Scanner sc = new Scanner(System.in);
	static Random r = new Random();
	public static void main(String[] args) {
		final int f = 8, c = 8;
		char matrizJugador[][] = new char[f][c];
		int matrizBarcos[][] = new int[f][c];
		int matrizBarcosCopia[][] = new int[f][c];
		int filaJugador = -1, columnaJugador = -1, intentosMax = 20;
		boolean continuar;
		continuar = false;
		
		// Porqué tengo que inicilizarlo?? 
		for (int i = 0; i < f; i++) {
		    for (int j = 0; j < c; j++) {
		        matrizJugador[i][j] = ' ';
		    }
		}

		do {
			try {
				crearBarcos(f, c, matrizBarcos);
				continuar = true;
			} catch (ArrayIndexOutOfBoundsException e) {
				vaciarBarcos(f, c, matrizBarcos);
			}
		} while (!continuar);
		copiarBarcos(f, c, matrizBarcos, matrizBarcosCopia);
		// mostrarBarcos(f, c, matrizBarcos);
		int intentos = 0;
		boolean ganado = true;
		do {
			int cont = 0;
			continuar = false;
			do {
				System.out.println();
				System.out.print("Ingresa una fila y columna(f-c): ");
				String cadena = sc.nextLine();
				int pos = cadena.indexOf("-", 1);
				if (pos != -1) {
					String datos[] = cadena.split("-");
					try {
						filaJugador = Integer.parseInt(datos[0]);
						columnaJugador = Integer.parseInt(datos[1]);
						if (filaJugador >= 0 && filaJugador < f)
							// la fila introducida no puede ser mayor que la fila
							if (columnaJugador >= 0 && columnaJugador < c)
								continuar = true;
							else
								System.out.println("La columna debe estar entre 0 y " + (c - 1));
						else
							System.out.println("La fila debe estar entre 0 y " + (c - 1));
					} catch (NumberFormatException e) {
						System.out.println("No son números");
					}
				} else {
					System.out.println("Error en la fila y columna");
				}
			} while (!continuar);
			int celdaBarco = matrizBarcos[filaJugador][columnaJugador];
			char celdaJugador = matrizJugador[filaJugador][columnaJugador];
			if (celdaBarco == 1) {
//				// corregir si ys está puesto como T o H, no hacer , nada
				if (comprobarBarcos(filaJugador, columnaJugador, f, c, matrizBarcos)) {
					matrizJugador[filaJugador][columnaJugador] = 'H';
					mensajePintado(BG_GREEN, ANSI_WHITE, "Has Hundido un Barco!");
				} else {
					matrizJugador[filaJugador][columnaJugador] = 'T';
					mensajePintado(BG_ORANGE, ANSI_WHITE, "Has Tocado un Barco!");
				}
				matrizBarcos[filaJugador][columnaJugador] = 0;
			} else {
				if (celdaJugador == 'H') {
					mensajePintado(BG_YELLOW, ANSI_RED, "Ya lo has hundido");
				} else if (celdaJugador == 'T') {
					mensajePintado(BG_YELLOW, ANSI_RED, "Ya lo has tumbado");
				} else if (celdaJugador == 'A') {
					mensajePintado(BG_YELLOW, ANSI_RED, "Ya has encontrado agua");
				} else {
					matrizJugador[filaJugador][columnaJugador] = 'A';
					mensajePintado(BG_RED, ANSI_WHITE, "Ups, has encontrado agua");
					intentos++;
					System.out.println("Intentos: " + (intentosMax - intentos));
				}
			}
			for (int i = 0; i < f; i++) {
				for (int j = 0; j < c; j++) {
					System.out.print(matrizJugador[i][j] + " - ");
				}
				System.out.println();
			}
			ganado = true;
			for (int i = 0; i < f; i++) {
				for (int j = 0; j < c; j++) {
					// si encuentra un número diferente a 0, no ha ganado
					if (matrizBarcos[i][j] != 0) {
						ganado = false;
						// solo entra si ha encontrado algo diferente a 0
						break;
					}
				}
				if (!ganado) {
					// si sale con que NO ha ganado TERMINA el bucle
					break;
				}
			}
			if (ganado) {
				break;
			}
		} while (intentos < intentosMax);
		if (ganado) {
			System.out.println("Has ganado!");
		} else {
			System.out.println("Has perdido :( !");
			mostrarBarcos(f, c, matrizBarcosCopia);
		}
		sc.close();
	}
	public static void crearBarcos(int f, int c, int matrizBarcos[][]) {
		int barcoDe1 = 3, barcoDe2 = 2, barcoDe3 = 1;
		int fB, cB, masFila = 0, masColumna = 0;
		boolean continuar;
		for (int i = 0; i < barcoDe3; i++) {
			continuar = false;
			do {
				fB = r.nextInt(8);
				cB = r.nextInt(8);
				// System.out.println(fB + " " + cB);
				try {
					if (comprobarBarcos(fB, cB, f, c, matrizBarcos)) {
						masFila = r.nextInt(2);
						if (masFila == 1) {
							masColumna = 0;
						} else {
							masColumna = 1;
						}
						if (comprobarBarcos(fB + masFila, cB + masColumna, f, c, matrizBarcos)) {
							if (masFila == 1) {
								masFila++;
							} else {
								masColumna++;
							}
							if (comprobarBarcos(fB + masFila, cB + masColumna, f, c, matrizBarcos)) {
								continuar = true;
							}
						}
					}
				} catch (ArrayIndexOutOfBoundsException e) {
					// System.out.println("Sobrepasa");
				}
			} while (!continuar);
			matrizBarcos[fB][cB] = 1;
			matrizBarcos[fB + masFila][cB + masColumna] = 1;
			matrizBarcos[fB + masFila / 2][cB + masColumna / 2] = 1;
		}
		for (int i = 0; i < barcoDe2; i++) {
			continuar = false;
			do {
				fB = r.nextInt(8);
				cB = r.nextInt(8);
				// System.out.println(fB + " " + cB);
				try {
					if (comprobarBarcos(fB, cB, f, c, matrizBarcos)) {
						masFila = r.nextInt(2);
						if (masFila == 1) {
							masColumna = 0;
						} else {
							masColumna = 1;
						}
						if (comprobarBarcos(fB + masFila, cB + masColumna, f, c, matrizBarcos)) {
							continuar = true;
						}
					}
				} catch (ArrayIndexOutOfBoundsException e) {
					// System.out.println("Sobrepasa");
				}
			} while (!continuar);
			matrizBarcos[fB][cB] = 1;
			matrizBarcos[fB + masFila][cB + masColumna] = 1;
		}
		for (int i = 0; i < barcoDe1; i++) {
			continuar = false;
			do {
				fB = r.nextInt(8);
				cB = r.nextInt(8);
				// System.out.println(fB + " " + cB);
				if (comprobarBarcos(fB, cB, f, c, matrizBarcos)) {
					continuar = true;
				}
			} while (!continuar);
			matrizBarcos[fB][cB] = 1;
		}
	}
	public static void vaciarBarcos(int fila, int colum, int matriz[][]) {
		for (int i = 0; i < fila; i++) {
			for (int j = 0; j < colum; j++) {
				matriz[i][j] = 0;
			}
		}
	}
	public static boolean comprobarBarcos(int fila, int columna, int fMax, int cMax, int matrizBarcos[][]) {
		if (!comprobarCarcano(fila - 1, columna, fMax, cMax, matrizBarcos))
			return false;
		if (!comprobarCarcano(fila + 1, columna, fMax, cMax, matrizBarcos))
			return false;
		if (!comprobarCarcano(fila, columna - 1, fMax, cMax, matrizBarcos))
			return false;
		if (!comprobarCarcano(fila, columna + 1, fMax, cMax, matrizBarcos))
			return false;
		if (!comprobarCarcano(fila + 1, columna + 1, fMax, cMax, matrizBarcos))
			return false;
		if (!comprobarCarcano(fila - 1, columna + 1, fMax, cMax, matrizBarcos))
			return false;
		if (!comprobarCarcano(fila + 1, columna - 1, fMax, cMax, matrizBarcos))
			return false;
		if (!comprobarCarcano(fila - 1, columna - 1, fMax, cMax, matrizBarcos))
			return false;
		return true;
	}
	public static boolean comprobarCarcano(int fila, int columna, int fMax, int cMax, int matrizBarcos[][]) {
		if (fila >= 0 && columna >= 0 && fila < fMax && columna < cMax) {
			if (matrizBarcos[fila][columna] != 0) {
				return false;
			}
		}
		return true;
	}
	public static void mostrarBarcos(int f, int c, int matrizBarcos[][]) {
		int num;
		for (int i = 0; i < f; i++) {
			for (int j = 0; j < c; j++) {
				num = matrizBarcos[i][j];
				if (num == 0) {
					System.out.print(num + " - ");
				} else {
					System.out.print(BG_WHITE + ANSI_ORANGE + num + ANSI_RESET + " - ");
				}
			}
			System.out.println();
		}
	}
	public static void mensajePintado(String bg, String color, String mensaje) {
		if (bg == null || bg.isEmpty()) {
			bg = ANSI_RESET;
		}
		System.out.println(bg + color + mensaje + ANSI_RESET);
	}
	public static void copiarBarcos(int f, int c, int barcos[][], int copia[][]) {
		for (int i = 0; i < f; i++) {
			for (int j = 0; j < c; j++) {
				copia[i][j] = barcos[i][j];
			}
		}
	}

}

