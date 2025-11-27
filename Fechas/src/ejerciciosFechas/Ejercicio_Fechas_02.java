package ejerciciosFechas;

import java.time.LocalDate;
import java.util.Locale;
import java.util.Scanner;

public class Ejercicio_Fechas_02 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int año, mes, dia;
		LocalDate fecha1 = null, fecha2 = null;

		System.out.println(" --------------- Fecha 1 --------------- ");
		for (int i = 1; i <= 2; i++) {

			System.out.print("Escribe el dia: ");
			dia = sc.nextInt();
			System.out.print("Escribe el mes: ");
			mes = sc.nextInt();
			System.out.print("Escribe el año: ");
			año = sc.nextInt();

			if (i == 1) {
				fecha1 = LocalDate.of(año, mes, dia);
				System.out.println(" --------------- Fecha 2 --------------- ");
			} else {
				fecha2 = LocalDate.of(año, mes, dia);
			}
		}

		if (fecha1.isAfter(fecha2)) {
			System.out.println(fecha2); // f1 está despues de f2, el menor es f2
			System.out.println(fecha1);
		} else {
			System.out.println(fecha1);
			System.out.println(fecha2);
		}
		sc.close();
	}
}
