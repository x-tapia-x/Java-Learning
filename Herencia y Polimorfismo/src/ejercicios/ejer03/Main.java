package ejercicios.ejer03;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		LinkedList<Cuenta> cuentas = new LinkedList<Cuenta>();
		Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
		int opt = 0;
		do {
			System.out.println("1) Dar de alta una cuenta");
			System.out.println("2) Borrar una cuenta");
			System.out.println("3) Calcuar interes por dia");
			System.out.println("4) Sortee un viaje entre");
			System.out.println("5) Salir");
			System.out.print("Opción: ");
			opt = sc.nextInt();
			HashSet<String> titulares = new HashSet<String>();
			String titular;
			double saldo;
			boolean cuentón;
			switch (opt) {
			case 1:
				sc.nextLine();
				for (int i = 1; titulares.size() < 3; i++) {
					System.out.print("Titular Nº" + i + ": ");
					titular = sc.nextLine();
					if (titular.equalsIgnoreCase("FIN")) {
						break;
					}
					titulares.add(titular);
				}
				System.out.print("Saldo: ");
				saldo = sc.nextDouble();
				System.out.print("¿Cuenton?: ");
				cuentón = sc.nextBoolean();
				try {
					if (cuentón) {
						cuentas.add(new Cuentón(saldo, titulares));
					} else {
						cuentas.add(new Cuenta(saldo, titulares));
					}
				} catch (crearCuentaException e) {
					System.out.println(e.getMessage());
				}
				for (Cuenta c : cuentas) {
					System.out.println(c);
				}
				break;
			case 2:
				System.out.println("NIF: ");
				titular = sc.nextLine();
				for (int i = 0; i <= cuentas.size(); i++) {
					titulares = cuentas.get(i).getTitulares();
					for (String nif : titulares) {
						if (titular.equals(nif)) {
							cuentas.remove(i);
						}
					}
				}
				for (Cuenta c : cuentas) {
					System.out.println(c);
				}
				break;

			case 3:
				break;

			case 4:
				break;

			default:
				System.out.println("Saliendo... ");
				break;
			}
		} while (opt != 5);
	}

}
