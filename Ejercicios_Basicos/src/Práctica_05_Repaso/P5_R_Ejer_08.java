package Práctica_05_Repaso;

import java.util.Locale;
import java.util.Scanner;

public class P5_R_Ejer_08 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		double salario;
		int cont = 0;
		final int Empleados = 10;

		for (int i = 1; i <= Empleados; i++) {
			System.out.print("Salario del empleado " + i + ": ");
			salario = sc.nextDouble();
			if (salario > 1000) {
				cont++;
			}
		}

		System.out.println("Empleados que ganan más de 1000€: " + cont);
		sc.close();
	}
}
