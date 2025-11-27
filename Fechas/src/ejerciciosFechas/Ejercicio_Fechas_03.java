package ejerciciosFechas;

import java.time.LocalDate;
import java.util.Locale;
import java.util.Scanner;

public class Ejercicio_Fechas_03 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int año, mes, dia, dias;
		LocalDate fecha1 = null, fecha2 = null;

		System.out.print("Dia: ");
		dia = sc.nextInt();
		System.out.print("Mes: ");
		mes = sc.nextInt();
		System.out.print("Año: ");
		año = sc.nextInt();

		fecha1 = LocalDate.of(año, mes, dia);
		System.out.println(fecha1);

		System.out.print("Dias trans currido?: ");
		dias = sc.nextInt();

		fecha2 = fecha1.plusDays(dias);
		System.out.println("Fecha transcurridos " + dias + " dias: " + fecha2);
		sc.close();
	}
}
