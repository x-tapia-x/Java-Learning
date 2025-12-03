package escudosEjercitoRomano;

import java.util.InputMismatchException;
import java.util.Scanner;

public class EscudosEjercitoRomano {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		int canalActual, canalDeseado, sumaCanales;

		do {
			canalActual = pedirCanal("Canal Actual: ");
			canalDeseado = pedirCanal("Canal Deseado: ");

			sumaCanales = canalActual + canalDeseado;
			if (sumaCanales > 99) {
				System.out.println("Resto: " + sumaCanales % 99);
			} else {
				System.out.println(canalDeseado - canalActual);
			}
		} while (canalActual != 0 || canalDeseado != 0);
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
