package escudosEjercitoRomano;

import java.util.InputMismatchException;
import java.util.Scanner;

public class EscudosEjercitoRomano {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		int legionarios, tam, sobra, escudos = 0;
		do {
			System.out.print("Legionarios: ");
			legionarios = sc.nextInt();
			if (legionarios > 10000000) {
				System.out.println("No se pueden superar los 10 Millones de legionarios");
			}
		} while (legionarios > 10000000);

		while (legionarios > 0) {
			tam = (int) Math.sqrt(legionarios);
			legionarios = legionarios - (tam * tam);

			escudos += calculo(tam);
		}
		System.out.println("Escudos: " + escudos);
	}

	public static int calculo(int tam) {
		int escudos = 0;
		escudos += (tam - 2) * 4 * 2; // los del borde centro
		escudos += 4 * 3; // los del borde esquinas
		if (tam > 1) { // todos los del centro
			escudos += (tam - 2) * (tam - 2);
		} else {
			escudos+=1;
		}
		return escudos;
	}
}
