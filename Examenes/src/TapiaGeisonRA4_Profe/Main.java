package TapiaGeisonRA4_Profe;

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class Main {

	static Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
	static Random r = new Random();

	static CocheTap coches[];
	static int contCoches;

	public static void main(String[] args) {

		String matricula;

		coches[contCoches++] = new CocheTap("1234ABC");
		coches[contCoches++] = new CocheTap("1111AAA");
		coches[contCoches++] = new CocheTap("2222BBB");
		coches[contCoches++] = new CocheTap("3333CCC");
		coches[contCoches++] = new CocheTap("4444DDD");
		coches[contCoches++] = new CocheTap("5555FFF");

		do {
			System.out.print("Numero de coches: ");
			contCoches = sc.nextInt();
		} while (contCoches < 2 || contCoches > 10);

		coches = new CocheTap[contCoches];

		for (int i = 0; i < contCoches; i++) {
			System.out.print("Matricula ");
			matricula = sc.nextLine();
			if (matricula.matches("[0-9]{4}[A-Z]{3}")) {
				coches[i] = new CocheTap(matricula);
			} else {
				System.out.println("Matricula incorrecta");
				i--;
			}
		}

		int opt, pos;
		do {
			System.out.println("Elige una opción");
			System.out.println("1. Reservar un vehículo libre");
			System.out.println("2. Alquilar un vehiculo reservado");
			System.out.println("3. Acabar el trayecto con un vehiculo");
			System.out.println("4. Poner a libres todos los vehiculos");
			System.out.println("5. Salir");
			opt = sc.nextInt();

			switch (opt) {
			case 1:
				for (int i = 0; i < contCoches; i++) {
					if (coches[i].estado() == 0)
						System.out.println(coches[i].toString());
				}
				System.out.println("Posicion: ");
				pos = sc.nextInt();
				
			}
		} while (opt != 5);

	}
}
