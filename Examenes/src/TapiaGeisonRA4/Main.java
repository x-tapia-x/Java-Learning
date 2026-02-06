package TapiaGeisonRA4;

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class Main {

	static Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
	static Random r = new Random();

	static CocheTap coches[] = new CocheTap[10];
	static int contCoches;

	public static void main(String[] args) {

		String matricula;
		boolean alquilarOtro = false;

		coches[contCoches++] = new CocheTap("1234ABC");
		coches[contCoches++] = new CocheTap("1111AAA");
		coches[contCoches++] = new CocheTap("2222BBB");
		coches[contCoches++] = new CocheTap("3333CCC");
		coches[contCoches++] = new CocheTap("4444DDD");
		coches[contCoches++] = new CocheTap("5555FFF");
		for (int i = 0; i < coches.length; i++) {

			System.out.println("Alta vehiculo");
			System.out.print("Escribe matricula: ");
			matricula = sc.nextLine();
			matricula = matricula.toUpperCase();

			if (matricula.matches("\\d{4}[A-Z]{3}")) {
				coches[contCoches++] = new CocheTap(matricula);
				if (contCoches >= 2 && contCoches < coches.length) {
					System.out.print("Quieres alquilar otro vehiculo?(true/false): ");
					alquilarOtro = sc.nextBoolean();
					sc.nextLine();
					if (!alquilarOtro)
						break;
				}
			} else {
				System.out.println("Error FORMATRO MATRICULA");
			}
		}
		int opt = 0;
		do {
			opt = 0;
			System.out.println("Elige una opción");
			System.out.println("1. Reservar un vehículo libre");
			System.out.println("2. Alquilar un vehiculo reservado");
			System.out.println("3. Acabar el trayecto con un vehiculo");
			System.out.println("4. Poner a libres todos los vehiculos");
			System.out.println("5. Salir");
			do {
				opt = pedirEnteroMensaje("Opción: ");
				if (opt > 5 || opt < 1) {
					System.out.println("Opción no válida");
				}
			} while (opt > 5 || opt < 1);

			String codReserva;
			int pos, alea;
			switch (opt) {
			case 1:
				System.out.println(" ==== COCHES LIBRES ==== ");
				for (int i = 0; i < contCoches; i++) {
					System.out.println("Coche Nº" + i);
					System.out.println(coches[i]);
				}
				System.out.println();

				pos = pedirEnteroMensaje("Posición Vehiculo: ");
				try {
					comprobar(pos);
					if (coches[pos].estado() == 0) {
						codReserva = coches[pos].reservar();
						if (!codReserva.equals("")) {
							System.out.println("Coche reservado correctamente");
							System.out.println("Cógio de Reserva: " + codReserva);
						} else {
							System.out.println("No se ha podido reservar");
						}
					} else {
						System.out.println("Ya está reservado");
					}
				} catch (PropiaException e) {
					System.out.println(e.getMessage());
				}

				break;
			case 2:
				sc.nextLine();
				System.out.println("Matricula: ");
				matricula = sc.nextLine();
				pos = buscarMatricula(matricula);
				if (pos > -1) {
					if (coches[pos].estado() == 1) {
						System.out.println("Código de reserva: ");
						codReserva = sc.nextLine();
						if (coches[pos].alquilar(codReserva)) {
							System.out.println("Coche alquilado CORRECTAMENTE");
						} else {
							coches[pos].liberar();
							System.out.println("Error al alquilar, Se cancela la reserva");
						}
					} else {
						System.out.println("Error no está reservado");
					}
				} else {
					System.out.println("No se ha encontrado la matricula");
				}
				break;
			case 3:
				sc.nextLine();
				System.out.println("Matricula: ");
				matricula = sc.nextLine();
				pos = buscarMatricula(matricula);
				if (pos > -1) {
					if (coches[pos].estado() == 2) {
					} else {
						System.out.println("Error no está alquilado");
					}
				} else {
					System.out.println("Error, no encontrado");
				}
				break;
			case 4:
				ponerLibres();
				break;
			}
			System.out.println();
		} while (opt != 5);
		System.out.println("Reservados: " + CocheTap.getContReservados());
		System.out.println("Alquilados: " + CocheTap.getContAlquilados());
	}

	public static int pedirEnteroMensaje(String mensaje) {
		int numero = 0;
		boolean correcto = false;
		do {
			System.out.print(mensaje);
			try {
				numero = sc.nextInt();
				correcto = true;
			} catch (InputMismatchException e) {
				System.out.println("No es un Entero");
				sc.nextLine();
			}
		} while (!correcto);
		return numero;
	}

	public static int buscarMatricula(String matricula) {
		for (int i = 0; i < contCoches; i++) {
			if (coches[i].getMatricula().equals(matricula)) {
				return i;
			}
		}
		return -1;
	}

	public static void ponerLibres() {
		LocalTime time = LocalTime.now();
		long segundos;
		for (int i = 0; i < contCoches; i++) {
			if (coches[i].estado() == 1) {
				segundos = ChronoUnit.SECONDS.between(coches[i].getTimeReseva(), time);
				if (segundos > 20) {
					coches[i].liberar();
				}
			}
		}
	}

	public static void comprobar(int pos) throws PropiaException {
		if (pos > contCoches) {
			throw new PropiaException("Fuerra de rango del array");
		}
	}
}
