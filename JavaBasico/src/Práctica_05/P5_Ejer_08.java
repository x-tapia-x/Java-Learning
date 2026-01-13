package Práctica_05;

import java.util.Locale;
import java.util.Scanner;

public class P5_Ejer_08 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int contador=0, contEmpleados=0;
		double salario;
		final int empleados = 10;
		
		do {
			contador++;
			System.out.print("Introduce el salario del empleado Nº"+contador+": ");
			salario = sc.nextDouble();
			if(salario >1000) {
				contEmpleados++;
			}
		} while (contador < empleados);
		
		System.out.println(contEmpleados+" empleados gana más de 1000€");
		
		sc.close();
	}
}

