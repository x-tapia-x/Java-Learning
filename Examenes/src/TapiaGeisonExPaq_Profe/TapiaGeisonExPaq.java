package TapiaGeisonExPaq_Profe;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Random;
import java.util.Scanner;

// Geison Tapia

public class TapiaGeisonExPaq {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		Random r = new Random();

		String nombreCompleto;
		String codAlumno, codMejorNota = "";
		int nota, alumPenalizados = 0, mejorNota = 0;
		LocalDateTime fechaEntrega;

		do {
			System.out.print("Nombre alumno: ");
			nombreCompleto = sc.nextLine();
			if (!nombreCompleto.equalsIgnoreCase("FIN")) {
				codAlumno = codigoAlumno(nombreCompleto);
				System.out.println("Codigo del Alumno: " + codAlumno);
				nota = r.nextInt(11);
				System.out.println("Nota: " + nota);
				int dia;
				do {
					fechaEntrega = pedirFechaHora("Fecha entrega(dd HH:mm): ");
					dia = fechaEntrega.getDayOfMonth();
					if (dia != 16 && dia != 17) {
						System.out.println("La entrega debe ser el dia 16 o 17");
					}
				} while (dia != 16 && dia != 17);

				try {
					int newNota = penalizarNota(fechaEntrega, nota);
					System.out.println("Nota Final: " + newNota);
					if (nota > newNota) {
						alumPenalizados++;
					}
					if (newNota > mejorNota) {
						mejorNota = newNota;
						codMejorNota = codAlumno;
					}
				} catch (TapiaException e) {
					System.out.println(e.getMessage());
				}
			}
			System.out.println();
		} while (!nombreCompleto.equalsIgnoreCase("FIN"));
		System.out.println("Alumno con mejor nota(" + mejorNota + "): " + codMejorNota);
		System.out.println("Alumnos penalizados: " + alumPenalizados);
	}

	public static String codigoAlumno(String nombre) {
		String cod = "";
		char letra;
		nombre = nombre.toUpperCase();
		cod += nombre.charAt(0);
		for (int i = 0; i < nombre.length(); i++) {
			letra = nombre.charAt(i);
			if (letra == ' ') {
				cod += nombre.charAt(i + 1);
			}
		}
		return cod;
	}

	public static LocalDateTime pedirFechaHora(String mensaje) {
		LocalDateTime fechaHora = null;
		DateTimeFormatter patronFecha = DateTimeFormatter.ofPattern("yyyy/LL/dd HH:mm");
		boolean correcto = false;
		do {
			String fechaHoraString = "2025/12/";
			System.out.print(mensaje);
			fechaHoraString += sc.nextLine();
			try {
				fechaHora = LocalDateTime.parse(fechaHoraString, patronFecha);
				correcto = true;
			} catch (DateTimeParseException e) {
				System.out.println("Fecha Hora incorrecta");
			}
		} while (!correcto);
		return fechaHora;
	}

	public static int penalizarNota(LocalDateTime fechaEntrega, int nota) throws TapiaException {
		assert nota <= 10 && nota >= 0 : "Nota no válida";
		LocalDateTime fechaAbierto = LocalDateTime.of(LocalDate.of(2025, 12, 16), LocalTime.of(10, 00));
		LocalDateTime fechaCerrado = LocalDateTime.of(LocalDate.of(2025, 12, 17), LocalTime.of(10, 00));
		int penalizacion = 0;
		long horasRetraso;
		if (fechaEntrega.isBefore(fechaAbierto)) {
			throw new TapiaException("Error, lo estás entregando antes");
		}

		if (fechaEntrega.isAfter(fechaCerrado)) {
			horasRetraso = ChronoUnit.HOURS.between(fechaCerrado, fechaEntrega);
			penalizacion = (int) horasRetraso;
			nota -= penalizacion;
			if (nota < 0) {
				nota = 0;
			}
		}
		return nota;
	}
}
