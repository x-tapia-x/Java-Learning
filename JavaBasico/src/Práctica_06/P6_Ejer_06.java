package Práctica_06;

import java.util.Locale;
import java.util.Scanner;

public class P6_Ejer_06 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int x = 2;
		int y = 3;
		x *= y + x++;
		System.out.println(x);

		int edad, cerrar = 0;
		char teatro;
		double precio = 0, importe = 0;
		System.out.println("======= PARQUE DE ATRACCIONES =======");

		do {
			do {
				System.out.println(" - Comprar entrada (1)");
				System.out.println(" - Cerrar taquilla (2)");
				System.out.print("Elije una opción(1/2): ");
				cerrar = sc.nextInt();
			} while (cerrar != 1 && cerrar != 2);
			if (cerrar == 2) {
				System.out.println("---------------------------");
				System.out.println("El importe recaudado es: " + importe + "€");
				break;
			}
			System.out.println(" ");
			System.out.print("Escribe tu edad: ");
			edad = sc.nextInt();

			if (edad < 7 || edad > 65) {
				precio = 16;
			} else {
				precio = 25;
				if (edad >= 18) {
					do {
						sc.nextLine();
						System.out.print("Deseas ver el teatro(s/n)?: ");
						teatro = sc.nextLine().charAt(0);
					} while (teatro != 's' && teatro != 'n');
					if (teatro == 's') {
						precio += 3;
					}
				}
			}
			importe += precio;
			System.out.println("Tienes que pagar: " + precio + "€");
			System.out.println(" ");
		} while (cerrar == 1);

		sc.close();
	}
}
