package ejerciciosFechas;

import java.time.LocalTime;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class Ejercicio_Fechas_08 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		LocalTime tiempo = LocalTime.now();
		LocalTime tiempoTermina;
		tiempoTermina = tiempo.plusSeconds(1);

		Random r = new Random();
		int dado, cont = 0, contSeis = 0;

		System.out.println("Vamos a lanzar el dado!");
		// System.out.println("Empieza: " + tiempo);
		do {
			tiempo = LocalTime.now();
			dado = r.nextInt(6) + 1;
			// System.out.println(dado);
			if (dado == 6) {
				contSeis++;
			}
			cont++;
		} while (tiempo.isBefore(tiempoTermina));
		System.out.println("Se ha lanzado el dado " + cont + " veces");
		System.out.println("Ha salido " + contSeis + " veces el número 6");
		// System.out.println("Termina: " + tiempoTermina);
		sc.close();
	}
}
