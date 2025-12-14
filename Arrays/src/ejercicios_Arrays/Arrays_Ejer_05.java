package ejercicios_Arrays;

import java.util.Locale;
import java.util.Scanner;

public class Arrays_Ejer_05 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		String comerciales[] = new String[6];
		int ventas[] = new int[6];
		String nombreC;
		boolean continuar = false;

		for (int i = 0; i < comerciales.length; i++) {
			System.out.print("Nombre comercial Nº" + (i + 1) + ": ");
			comerciales[i] = sc.nextLine();
		}

		System.out.println("Añadir ventas");

		do {
			System.out.print("Nombre Comercial: ");
			nombreC = sc.nextLine();
			int pos;
			
			try {
				pos = buscar(comerciales, nombreC);
				System.out.print("Escribe la venta: ");
				ventas[pos] += sc.nextInt();
			} catch (NoExiste e) {
				System.out.println("Comercial no encontrado");
			}
			
			System.out.println("Quieres añadir otra venta?? ");
			continuar = sc.nextBoolean();
			sc.nextLine();
		} while (continuar);

		for (int i = 0; i < comerciales.length; i++) {
			System.out.println("Comercial: " + comerciales[i]);
			System.out.println("Ventas: " + ventas[i]);
		}
		
		sc.close();
	}

	public static int buscar(String caja[], String valorBuscar) throws NoExiste {
		for (int i = 0; i < caja.length; i++) {
			if (caja[i].equalsIgnoreCase(valorBuscar)) {
				return i;
			}
		}
		throw new NoExiste("No existe");
	}

}
