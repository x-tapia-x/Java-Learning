package examenes_IA;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.Scanner;

public class Ex_Paquetes_y_Excepciones {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		sc.useLocale(Locale.ENGLISH);
		String idPaciente;
		LocalDate fechaCita;
		LocalTime horaCita;
		LocalDateTime fechaCita1, fechaCita2, fechaCita3;
		do {
			System.out.print("Paciente: ");
			idPaciente = sc.nextLine();
			idPaciente = idPaciente.toUpperCase();
			if (!validarIdPaciente(idPaciente)) {
				System.out.println("❌ ERROR: Formato inválido. Use ESP-NNN-AA");
			}
		} while (!validarIdPaciente(idPaciente));
		if (idPaciente.substring(0, 3).equals("CAR")) {
			System.out.println("✅ Paciente registrado: CARDIOLOGÍA");
		} else {
			if (idPaciente.substring(0, 3).equals("DER")) {
				System.out.println("✅ Paciente registrado: DERMATOLOGÍA");
			} else {
				if (idPaciente.substring(0, 3).equals("PED")) {
					System.out.println("✅ Paciente registrado: PEDIATRÍA");
				} else {
					System.out.println("✅ Paciente registrado: GINECOLOGÍA");
				}
			}
		}
		System.out.println();
		LocalDateTime fechaHoraAnt = null;
		LocalDateTime fechaHora = null;
		boolean siguiente = false;
		for (int i = 1; i <= 3; i++) {
			do {
				System.out.println("REGISTRO CITA #" + i + ":");

				// Todo esto se puede ahorrar si lo hago solo con LocalDate
				do {
					fechaCita = pedirFecha("Fecha de cita: ");
					if (!(validarFechaCita(fechaCita))) {
						System.out.println("Error, la cita debe ser de año 2024 y los meses del 1 al 6");
					}
				} while (!validarFechaCita(fechaCita));
				do {
					horaCita = pedirHora("Hora de cita: ");
					if (!(validarHoraCita(horaCita))) {
						System.out.println("Error, el laboratorio solo abre de 08:00 a 20:00");
					}
				} while (!validarHoraCita(horaCita));
				// Hasta aquí
				if (i == 1) {
					fechaHoraAnt = LocalDateTime.of(fechaCita, horaCita);
					System.out.println("✅ Cita registrada");
					System.out.println();
				} else {
					fechaHora = LocalDateTime.of(fechaCita, horaCita);
					long dias = ChronoUnit.DAYS.between(fechaHoraAnt, fechaHora);
					if (dias >= 15) {
						fechaHoraAnt = fechaHora;
						siguiente = false;
						System.out.println("✅ Cita registrada");
						System.out.println();
					} else {
						System.out.println(dias);
						System.out.println("Debe haber min 15 dias de diferencia");
						siguiente = true;
					}
				}
			} while (siguiente);

		}
	}

	public static boolean validarIdPaciente(String id) {

		if (id.length() != 8) {
			return false;
		}
		String especialidad = id.substring(0, 3);
		String nnn = id.substring(3, 6);
		String aa = id.substring(6, id.length());
		int numPaciente, añoRegistro;

		if (!(especialidad.equals("CAR") || especialidad.equals("DER") || especialidad.equals("PED")
				|| especialidad.equals("GIN")))
			return false;

		try {
			numPaciente = Integer.parseInt(nnn);
			añoRegistro = Integer.parseInt(aa);
			if (añoRegistro < 20 || añoRegistro > 24) {
				return false;
			}
		} catch (NumberFormatException e) {
			return false;
		}
		return true;
	}

	public static LocalDate pedirFecha(String mensaje) {
		LocalDate fecha = null;
		DateTimeFormatter patronFecha = DateTimeFormatter.ofPattern("dd/LL/yyyy");
		String fechaString;
		boolean correcto = false;
		do {
			System.out.print(mensaje);
			fechaString = sc.nextLine();
			try {
				fecha = LocalDate.parse(fechaString, patronFecha);
				correcto = true;
			} catch (DateTimeParseException e) {
				System.out.println("Fecha incorrecta");
			}
		} while (!correcto);
		return fecha;
	}

	public static boolean validarFechaCita(LocalDate fecha) {
		if (fecha.getYear() != 2024) {
			return false;
		}
		if (fecha.getMonthValue() < 1 || fecha.getMonthValue() > 6) {
			return false;
		}
		return true;
	}

	public static LocalTime pedirHora(String mensaje) {
		LocalTime hora = null;
		DateTimeFormatter patronHora = DateTimeFormatter.ofPattern("HH:mm");
		String horaString;
		boolean correcto = false;
		do {
			System.out.print(mensaje);
			horaString = sc.nextLine();
			try {
				hora = LocalTime.parse(horaString, patronHora);
				correcto = true;
			} catch (DateTimeParseException e) {
				System.out.println("Hora incorrecta");
			}
		} while (!correcto);
		return hora;
	}

	public static boolean validarHoraCita(LocalTime hora) {
		if (hora.getHour() < 8 || hora.getHour() > 20) {
			return false;
		}
		return true;
	}
}
