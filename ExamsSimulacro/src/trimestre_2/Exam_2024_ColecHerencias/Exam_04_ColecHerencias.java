package trimestre_2.Exam_2024_ColecHerencias;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Scanner;

public class Exam_04_ColecHerencias {
	static Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);

	public static void main(String[] args) {

		ArrayList<Empleado> empleados = new ArrayList<Empleado>();
		LinkedList<Arreglo> arreglosPendientes = new LinkedList<Arreglo>();
		HashMap<String, Integer> tiposArreglos = new HashMap<String, Integer>();

		System.out.print("Nº de empleados: ");
		int nEmple = sc.nextInt();
		String codEmple;
		sc.nextLine();
		for (int i = 0; i < nEmple; i++) {
			System.out.print("Código del empleado: ");
			codEmple = sc.nextLine();
			if (codEmple.matches("[A-Z][0-9]{1,3}")) {
				empleados.add(new Empleado(codEmple));
			} else {
				System.out.println("Formato código no válido");
				i--;
			}
		}
		mostrarAL(empleados);

		tiposArreglos.put("Normal", 0);
		tiposArreglos.put("Garantia", 0);
		tiposArreglos.put("Urgente", 0);

		int opt, pos, cont;
		final int optMax = 6;
		int tipo;
		LocalDate fechaEntrega;
		do {
			System.out.println("1. Alta arreglo pendiente");
			System.out.println("2. Empleado empieza a arreglar");
			System.out.println("3. Empleado termina de arreglar");
			System.out.println("4. Ordenar los Arreglos");
			System.out.println("5. Actualizar el precio de los arreglos normales");
			System.out.println("6. Salir");
			do {
				System.out.print("Opcíon: ");
				opt = sc.nextInt();
			} while (opt < 1 || opt > optMax);

			switch (opt) {
			case 1:
				tipo = pedirEntero2("Tipo de arreglo(1. Normal, 2. Garantia, 3. Urgente): ");
				if (tipo < 1 || tipo > 3) {
					System.out.println("Tipo incorrecto");
				} else {
					sc.nextLine();
					System.out.println("Código empleado: ");
					codEmple = sc.nextLine();

					pos = empleados.indexOf(new Empleado(codEmple));
					if (pos >= 0) {
						if (tipo == 3) {
							System.out.println("Fecha de entrega (dd/mm/yyyy): ");
							fechaEntrega = pedirFechaFormateada("dd/LL/yyyy");
							arreglosPendientes.add(new Arreglo(codEmple, tipo, fechaEntrega));
							
							cont = tiposArreglos.get("Urgente");
							tiposArreglos.put("Urgente", ++cont);
						} else {
							arreglosPendientes.add(new Arreglo(codEmple, tipo, null));
							if (tipo == 2) {
								cont = tiposArreglos.get("Garantia");
								tiposArreglos.put("Garantia", ++cont);
							} else {
								cont = tiposArreglos.get("Normal");
								tiposArreglos.put("Normal", ++cont);
							}
						}
					} else {
						System.out.println("Código de empleado no existe");
					}

				}
				mostrarLL(arreglosPendientes);
				break;
			case 2:
				break;
			case 3:
				break;
			case 4:

				break;
			case 5:
				break;
			}
		} while (opt != optMax);

		System.out.println(" == Fin del programa == ");
	}

	public static LocalDate pedirFechaFormateada(String patron) {

		LocalDate fecha = null;
		DateTimeFormatter patronFecha = DateTimeFormatter.ofPattern(patron);
		String fechaString;
		boolean correcto = false;
		do {
			// System.out.print("Anota una fecha" + patron + ": ");
			fechaString = sc.nextLine();
			try {
				fecha = LocalDate.parse(fechaString, patronFecha);
				correcto = true;
			} catch (DateTimeParseException e) {
				System.out.println("Formato de fecha incorrecta");
			}
		} while (!correcto);
		return fecha;
	}

	public static int pedirEntero2(String mensaje) {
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

	public static void mostrarLL(LinkedList<Arreglo> LL) {
		for (int i = 0; i < LL.size(); i++) {
			System.out.println(LL.get(i).toString());
		}
	}

	public static void mostrarAL(ArrayList<Empleado> AL) {
		for (int i = 0; i < AL.size(); i++) {
			System.out.println(AL.get(i));
		}
	}

}
