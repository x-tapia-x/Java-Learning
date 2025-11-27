package ejerciciosFechas;

import java.util.Locale;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Ejercicio_Fechas_04 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int año, mes, dia;
		long dias;
		LocalDate fecha1 = null, fecha2 = null, fchaMayor = null, fchaMenor = null;

		System.out.println(" --------------- Fecha 1 --------------- ");
		for (int i = 1; i <= 2; i++) {

			System.out.print("Dia: ");
			dia = sc.nextInt();
			System.out.print("Mes: ");
			mes = sc.nextInt();
			System.out.print("Año: ");
			año = sc.nextInt();

			if (i == 1) {
				fecha1 = LocalDate.of(año, mes, dia);
				System.out.println(" --------------- Fecha 2 --------------- ");
			} else {
				fecha2 = LocalDate.of(año, mes, dia);
			}
		}

		System.out.println(ChronoUnit.DAYS.between(fecha1, fecha2));

		if (fecha1.isAfter(fecha2)) {
			fchaMenor = fecha2;
			fchaMayor = fecha1;
		} else {
			fchaMenor = fecha1;
			fchaMayor = fecha2;
		}
		dias = ChronoUnit.DAYS.between(fchaMenor, fchaMayor);
		System.out.println("Hay " + dias + " dias entre la fecha " + fchaMenor + " y " + fchaMayor);

		sc.close();
	}
}
