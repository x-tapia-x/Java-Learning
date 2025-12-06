package zapping;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Zapping {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		int canalActual, canalDeseado, canal, derecha, izquierda;

		do {
			derecha = 0;
			izquierda = 0;
			canalActual = pedirCanal("Canal Actual: ");
			canalDeseado = pedirCanal("Canal Deseado: ");
			if (canalActual != 0 || canalDeseado != 0) {
				canal = canalActual;
				do {
					if (canal == 99) {
						canal = 1;
					} else {
						canal++;
					}
					derecha++;
				} while (canal != canalDeseado);

				canal = canalActual;
				do {
					if (canal == 1) {
						canal = 99;
					} else {
						canal--;
					}
					izquierda++;
				} while (canal != canalDeseado);
				// System.out.println("Derecha: " + derecha);
				// System.out.println("Izquierda: " + izquierda);
				if (derecha < izquierda) {
					System.out.println("Tiene que avanzar " + derecha + " veces");
				} else {
					if (derecha > izquierda) {
						System.out.println("Tiene que retroceder " + izquierda + " veces");
					} else {
						System.out.println("Tiene que saltar " + derecha + " veces");
					}
				}
			}
		} while (canalActual != 0 || canalDeseado != 0);
		System.out.println("Fin del programa");
	}

	public static int pedirCanal(String mensaje) {
		int canal = 0;
		boolean correcto = false;
		do {
			System.out.print(mensaje);
			try {
				canal = sc.nextInt();
				correcto = true;
			} catch (InputMismatchException e) {
				sc.nextLine();
				System.out.println("Error: Debe ser un número");
			}
		} while (!correcto);
		return canal;
	};

}
