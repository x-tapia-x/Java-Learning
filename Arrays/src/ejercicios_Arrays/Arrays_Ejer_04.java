package ejercicios_Arrays;

import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class Arrays_Ejer_04 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		String nombres[] = new String[5];
		int ventas[] = new int[5];

		for (int i = 0; i < nombres.length; i++) {
			System.out.print((i + 1) + ". Escribe un nombre: ");
			nombres[i] = sc.nextLine();
			System.out.print("Su venta: ");
			ventas[i] = sc.nextInt();
			sc.nextLine();
		}

		String otroNombre;
		System.out.println("Escribe Otro nombre: ");
		otroNombre = sc.nextLine();
		Arrays.sort(nombres);

		int pos = buscar(nombres, otroNombre);

		if (pos == -1) {
			System.out.println("No encontrado");
		} else {
			System.out.println("Nombre: " + nombres[pos]);
			int venta = ventas[pos];
			System.out.println("Venta: " + venta);
		}

		sc.close();

	}

	public static int buscar(String caja[], String valorBuscar) {
		for (int i = 0; i < caja.length; i++) {
			if (caja[i].equalsIgnoreCase(valorBuscar)) {
				return i;
			}
		}
		return -1;
	}

}
