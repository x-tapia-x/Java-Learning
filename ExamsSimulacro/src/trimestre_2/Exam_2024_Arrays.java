package trimestre_2;

import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class Exam_2024_Arrays {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		sc.useLocale(Locale.ENGLISH);
		int notas[] = new int[10];
		int segundo[] = new int[10];
		int nota;
		int otraNota;
		for (int i = 0; i < notas.length; i++) {
			do {
				System.out.print((i + 1) + ". Escribe una nota: ");
				nota = sc.nextInt();
				if (!(nota >= 0 && nota <= 9)) {
					System.out.println("Escribe una nota entre 0 y 9");
				}

			} while (nota < 0 || nota > 9);
			notas[i] = nota;
		}

		System.out.print("Escribe otra nota: ");
		otraNota = sc.nextInt();

		int cont = 0;
		int pos;
		for (int i = 0; i < notas.length; i++) {
			if (notas[i] > otraNota) {
				try {
					pos = buscar(segundo, notas[i]);
				} catch (NoExiste e) {
					segundo[cont] = notas[i];
					cont++;
				}

			}
		}
		Arrays.sort(segundo, 0, cont);
		System.out.println("Notas Mayor que " + otraNota + " Sin repetir");
		for (int i = 0; i < cont; i++) {
			System.out.println(segundo[i]);
		}
		sc.close();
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
