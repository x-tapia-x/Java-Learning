package pruebas;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import funciones_Excep.*;

public class prueba_01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/**
		 * LocalDate fecha = misFunciones.pedirFecha(); System.out.println(fecha);
		 * 
		 * LocalDate fecha1 = misFunciones.pedirFechaFormateada("dd-MM-yyyy");
		 * System.out.println(fecha1); int num = misFunciones.pedirEntero();
		 * System.out.println(num);
		 */
		double numD = misFunciones.pedirDecimal();
		System.out.println(numD);
		// char letra = misFunciones.pedirChar();
		// System.out.println(letra);

		// LocalTime hora = misFunciones.pedirHoraFormateada("HH:mm");
		// System.out.println(hora);

		// LocalTime hora = misFunciones.pedirHoraFormateada("HH:mm");
		// System.out.println(hora);

		LocalDateTime fechaHora = misFunciones.pedirFechaHoraFormateada("dd/yyyy HH:mm");
		System.out.println(fechaHora);

	}

}
