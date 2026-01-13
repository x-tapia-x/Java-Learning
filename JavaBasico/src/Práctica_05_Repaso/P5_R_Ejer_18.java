package Práctica_05_Repaso;

import java.util.Locale;
import java.util.Scanner;

public class P5_R_Ejer_18 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int num1, num2, resultado;
		char operacion;
		boolean otraVez = true;

		do {
			System.out.println("----- Menú de opciones -----");
			System.out.println("s) suma");
			System.out.println("r) resta");
			System.out.println("m) multiplicación");
			System.out.println("d) division");

			System.out.print("Indica la opracion a realizar: ");
			operacion = sc.nextLine().charAt(0);

			System.out.print("Escribe un número: ");
			num1 = sc.nextInt();

			System.out.print("Escribe otro número: ");
			num2 = sc.nextInt();
			switch (operacion) {
			case 's':
				resultado = num1 + num2;
				System.out.println("Resultado de la Suma: " + resultado);
				break;
			case 'r':
				resultado = num1 - num2;
				System.out.println("Resultado de la Resta: " + resultado);
				break;
			case 'm':
				resultado = num1 * num2;
				System.out.println("Resultado de la Multiplicacion: " + resultado);
				break;
			case 'd':
				resultado = num1 / num2;
				System.out.println("Resultado de la division: " + resultado);
				break;
			default:
				System.out.println("Error al elegir la opción");
			}
			System.out.println();
			System.out.print("Quieres hacer otra operacion(true/false)?: ");
			otraVez = sc.nextBoolean();
			System.out.println();
			sc.nextLine();
		} while (otraVez);
		sc.close();
	}
}
