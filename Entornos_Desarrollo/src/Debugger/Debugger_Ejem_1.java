package Debugger;

import java.util.Locale;
import java.util.Scanner;

public class Debugger_Ejem_1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int cociente, divisor;
		System.out.print("Introduce un cociente: ");
		cociente = sc.nextInt();

		do {
			System.out.print("Introduce un divisor distinto de cero: ");
			divisor = sc.nextInt();
		} while (divisor == 0);

		int resultado = dividir(cociente, divisor);
		System.out.println("Resultado: " + resultado);
		sc.close();
	}

	public static int dividir(int cociente, int divisor) {
		return cociente / divisor;
	}

}