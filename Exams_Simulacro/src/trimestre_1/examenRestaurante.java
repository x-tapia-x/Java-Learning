package trimestre_1;

import java.util.Locale;
import java.util.Scanner;

public class examenRestaurante {
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		final int plazasMax = 80;

		int plazas = 0, personas, menu;

		do {
			System.out.print("¿Cuantas personas son?: ");
			personas = sc.nextInt();

			if (personas <= (plazasMax - plazas) && personas > 0) {
				do {
					menu();
					menu = sc.nextInt();
				} while (validarMenu(menu));
				// plazas = plazas + personas;
				plazas += personas;
				System.out.println("Plazas ocupadas: " + plazas);
			} else {
				System.out.println("Reserva no efectuada. Siguiente cliente.");
			}
		} while (plazas < plazasMax && personas != -1);
		System.out.println("------- RESTAURANTE CERRADO -------");
		sc.close();
	}

	public static void menu() {
		System.out.println("----------- Menu -----------");
		System.out.println("1. Menú económico (25€)");
		System.out.println("2. Menú degustación (35€)");
		System.out.println("3. Menú estrella (50€)");
		System.out.print("Elige el menu: ");
	}

	public static boolean validarMenu(int m) {
		if (m == 1 || m == 2 || m == 3) {
			return false;
		}
		return true;
	}
}
