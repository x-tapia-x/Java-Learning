package trimestre_2.Exam_2023_ClasesArrays_Teatro;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Main_prueba {

	public static void main(String[] args) {
		LocalDate fecha1 = misFunciones.pedirFecha();
		System.out.println(fecha1);

		DateTimeFormatter formato1 = DateTimeFormatter.ofPattern("LL/yyyy");
		String fecha2 = formato1.format(fecha1);
		System.out.println(fecha2);

		LocalDate fecha3 = LocalDate.of(2005, 03, 1);
		System.out.println(fecha3);
	}

}
