package ejercicioGymnasio;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Scanner;

public class Gymnasio {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
		ArrayList<Socio> socios = new ArrayList<Socio>();
		boolean preferente;
		int opt;

		socios.add(new Preferente("Geison", "Tapia", 623333011, "15/03/2004"));
		socios.add(new Preferente("Franklin", "Bonilla", 654321789, "26/02/2004"));
		socios.add(new Normal("Carlos", "Cardenas", 666555444, "04/02/2003"));
		socios.add(new Preferente("Fabricio", "Pozo", 611223344, "02/04/2004"));
		socios.add(new Normal("Franchesca", "Bonilla", 624072001, "24/07/2001"));

		do {
			System.out.println("OPCIONES: ");
			System.out.println("1. Dar de alta un socio");
			System.out.println("2. Entrada de un socio");
			System.out.println("3. Salida de un socio");
			System.out.println("4. Mostrar información de socios");
			System.out.println("5. Cobrar mensualidad");
			System.out.println("6. Salir");
			System.out.print("Opción: ");
			opt = sc.nextInt();

			String codSocio, nombre, apellidos, fechaNac;
			int telefono;

			int pos;
			switch (opt) {
			case 1:
				try {
					sc.nextLine();
					System.out.print("Nombre: ");
					nombre = sc.nextLine();
					System.out.print("Apellidos: ");
					apellidos = sc.nextLine();
					System.out.print("Fecha nacimiento: ");
					fechaNac = sc.nextLine();
					System.out.print("Telefono: ");
					telefono = sc.nextInt();
					System.out.print("Es preferente? (True/False): ");
					preferente = sc.nextBoolean();
					if (preferente) {
						socios.add(new Preferente(nombre, apellidos, telefono, fechaNac));
					} else {
						socios.add(new Normal(nombre, apellidos, telefono, fechaNac));
					}
				} catch (DateTimeParseException e) {
					System.out.println("Error en la fecha de nacimiento");
				}
				break;
			case 2:
				sc.nextLine();
				System.out.print("Código de socio: ");
				codSocio = sc.nextLine();
				pos = buscarSocio(codSocio, socios);
				if (socios.get(pos).entrarGimnasio()) {
					System.out.println("Socio ha entrado con éxito");
				} else {
					System.out.println("Cuidado!! El socio ya está dentro");
				}
				break;
			case 3:
				sc.nextLine();
				System.out.print("Código de socio: ");
				codSocio = sc.nextLine();
				try {
					pos = buscarSocioExc(codSocio, socios);
					if (socios.get(pos).entrarGimnasio()) {
						System.out.println("Socio ha entrado con éxito");
					} else {
						System.out.println("Cuidado!! El socio no está dentro");
					}
				} catch (socioNoEncontradoException e) {
					System.out.println(e.getMessage());
				}
				break;
			case 4:
				for (Socio socio : socios) {
					System.out.println(socio.toString());
				}
				break;
			case 5:
				for (Socio socio : socios) {
					System.out.println("Codigo de socio: \t" + socio.getCodSocio());
					System.out.println("Nombre completo: \t" + socio.getNombre() + " " + socio.getApellidos());
					System.out.println("Fecha Nacimiento: \t" + socio.getFechaNacimiento());
					System.out.println("Telefono: \t\t" + socio.getTeléfono());
					System.out.println("Mensualidad a pagar: \t" + socio.cobrarMensualidad() + "€");
					System.out.println("");
				}
				break;
			case 6:
				System.out.println("Saliendo...");
				break;
			default:
			}
		} while (opt != 6);
		System.out.println("Fin del programa");

	}

	public static int buscarSocio(String codSocio, ArrayList<Socio> socios) {
		for (int i = 0; i < socios.size(); i++) {
			if (codSocio.equals(socios.get(i).getCodSocio())) {
				return i;
			}
		}
		return -1;
	}

	public static int buscarSocioExc(String codSocio, ArrayList<Socio> socios) throws socioNoEncontradoException {
		for (int i = 0; i < socios.size(); i++) {
			if (codSocio.equals(socios.get(i).getCodSocio())) {
				return i;
			}
		}
		throw new socioNoEncontradoException("Error socio no encontrado");
	}

}
