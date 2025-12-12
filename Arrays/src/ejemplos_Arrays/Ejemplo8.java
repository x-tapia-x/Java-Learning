package ejemplos_Arrays;

import java.util.Arrays;
import java.util.EnumSet;
import java.util.Locale;
import java.util.Scanner;

import ejercicios_Arrays.NoExiste;

public class Ejemplo8 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		final int nums = 10;
		int numeros[] = new int[nums];
		boolean continuar = false;
		int cont = 0;
		int num, pos;
		do {
			System.out.print("Introduce un número: ");
			numeros[cont] = sc.nextInt();
			cont++;
			if (cont < nums) {
				System.out.print("Quieres introducir otro?: ");
				continuar = sc.nextBoolean();
			} else {
				continuar = false;
			}
		} while (continuar);

		System.out.print("Introduce un num a buscar: ");
		num = sc.nextInt();

		try {
			pos = buscar(numeros, num);
			System.out.println("Está en la pos: " + pos);
		} catch (NoExiste e) {
			System.out.println("Error: " + e.getMessage());
		}

		System.out.println("====== Ordenadolo hasta CONT con SORT: ======");
		Arrays.sort(numeros, 0, cont);
		for (int i = 0; i < cont; i++) {
			System.out.print(numeros[i] + " - ");
		}
		
		System.out.println();
		System.out.println("====== Guardandolo en otro Array hasta CONT: ======");
		int resultado[] = new int[cont];
		for (int i = 0; i < resultado.length; i++) {
			resultado[i] = numeros[i];
		}
		Arrays.sort(resultado);
		for (int i = 0; i < resultado.length; i++) {
			System.out.print(resultado[i] + " - ");
		}
	}

	public static void burbuja(int v[]) {
		int j, k, aux;
		for (j = 1; j < v.length; j++) {
			for (k = 0; k < v.length - j; k++) {
				if (v[k] < v[k + 1]) {
					aux = v[k];
					v[k] = v[k + 1];
					v[k + 1] = aux;
				}
			}
		}
	}

	public static int buscar(int caja[], int valorBuscar) throws NoExiste {
		for (int i = 0; i < caja.length; i++) {
			if (caja[i] == valorBuscar) {
				return i;
			}
		}
		throw new NoExiste("No existe");
	}
}
