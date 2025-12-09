// GEISON TAPIA
package TapiaGeisonRA2RA3;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class TapiaGeisonRA2RA3 {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		String cod_emple;
		LocalTime entrada, salida;
		int incidencias = 0;
		final int dias = 5;
		long horasTotales = 0, minutosTotales = 0;
		cod_emple = pedirCodigo();
		LocalTime entradaFijada, salidaFijada;

		String depart = cod_emple.substring(0, 3);

		// La pongo aquí porque no entiendo el enunciado de la funcion calulaHoras // a
		// ultimo minuto caí en cuenta que había que poner todo lo del enunciado dentro
		// de la funcion
		assert depart.equalsIgnoreCase("MKT") || depart.equalsIgnoreCase("DES") || depart.equalsIgnoreCase("RRH")
				: "Departamento no válido";

		if (depart.equalsIgnoreCase("MKT")) {
			entradaFijada = LocalTime.of(10, 00);
			salidaFijada = LocalTime.of(18, 00);
		} else {
			if (depart.equalsIgnoreCase("DES")) {
				entradaFijada = LocalTime.of(8, 30);
				salidaFijada = LocalTime.of(16, 00);
			} else {
				entradaFijada = LocalTime.of(9, 00);
				salidaFijada = LocalTime.of(16, 30);
			}
		}

		for (int i = 1; i <= dias; i++) {
			switch (i) {
			case 1:
				System.out.println("---- Lunes ----");
				break;
			case 2:
				System.out.println("---- Martes ----");
				break;
			case 3:
				System.out.println("---- Miercoles ----");
				break;
			case 4:
				System.out.println("---- Jueves ----");
				break;
			case 5:
				System.out.println("---- Viernes----");
				break;
			}
			entrada = pedirHoraEntrada();
			salida = pedirHoraSalida(entrada);

			try {
				if (entrada.isAfter(entradaFijada) || salida.isBefore(salidaFijada)) {
					if (salida.isBefore(salidaFijada)) {
						throw new GeisonTapia("Sale muy temprano");
					} else {
						throw new GeisonTapia("Entra tarde");
					}

				} else {
					horasTotales += ChronoUnit.HOURS.between(entrada, salida);
					minutosTotales += calculaMinutos(entrada, salida);
				}
			} catch (GeisonTapia e) {
				horasTotales += 6;
				incidencias++;
				System.out.println("Incidencia: " + e.getMessage());
			}
		}

		System.out.println("Horas totales: " + horasTotales);
		System.out.println("Minutos totales: " + minutosTotales);
		System.out.println("Incidecnias: " + incidencias);
	}

	public static String pedirCodigo() {
		String regex = "^[A-Za-z]{3}[0-9]{3,4}$";
		String cod_emple, num_emple;
		int num_empleado;
		boolean correcto = false;
		do {
			System.out.print("Codigo de empleado: ");
			
			
			
			
			
			
			
			
			
			cod_emple = sc.nextLine();
			if (cod_emple.matches(regex)) {
				String depart = cod_emple.substring(0, 3);
				depart = depart.toUpperCase();
				if (depart.equalsIgnoreCase("MKT") || depart.equalsIgnoreCase("DES")
						|| depart.equalsIgnoreCase("RRH")) {
					num_emple = cod_emple.substring(3, cod_emple.length());
					try {
						num_empleado = Integer.parseInt(num_emple);
						if (num_empleado >= 100 && num_empleado <= 500) {
							correcto = true;
						}
					} catch (NumberFormatException e) {
						// correcto = false // no sabia que poner ya que correcto ya está como false, y
						// volverlo a poner seria repetitivo igual funciona si o dejo vacio
					}
				}
			}
		} while (!correcto);

		return cod_emple;
	};

	public static LocalTime pedirHoraEntrada() {
		LocalTime entrada = null;
		String horaS;
		boolean correcto = false;
		DateTimeFormatter patron = DateTimeFormatter.ofPattern("HH:mm");
		do {
			System.out.print("Entrada(HH:ss): ");
			horaS = sc.nextLine();
			try {
				entrada = LocalTime.parse(horaS, patron);
				correcto = true;
			} catch (DateTimeParseException e) {
				System.out.println("Hora incorrecta");
			}
		} while (!correcto);
		return entrada;
	}

	public static LocalTime pedirHoraSalida(LocalTime entrada) {
		LocalTime salida = null;
		String horaS;
		boolean correcto = false;
		DateTimeFormatter patron = DateTimeFormatter.ofPattern("HH:mm");
		do {
			System.out.print("Salida(HH:ss): ");
			horaS = sc.nextLine();
			try {
				salida = LocalTime.parse(horaS, patron);
				if (salida.isAfter(entrada)) {
					correcto = true;
				} else {
					System.out.println("La hora de salida debe ser posterior a la hora de entrada");
				}
			} catch (DateTimeParseException e) {
				System.out.println("Hora incorrecta");
			}
		} while (!correcto);
		return salida;
	}

	public static long calculaMinutos(LocalTime entrada, LocalTime salida) {
		long horas = 0, minutos, mins = 0;
		horas = ChronoUnit.HOURS.between(entrada, salida);
		minutos = ChronoUnit.MINUTES.between(entrada, salida);
		try {
			mins = minutos % (horas * 60);
		} catch (ArithmeticException e) {
			mins = minutos;
		}
		return mins;
	}
}
