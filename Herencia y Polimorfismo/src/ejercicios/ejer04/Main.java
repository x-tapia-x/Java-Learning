package ejercicios.ejer04;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
		System.out.println("Menu: ");
		System.out.println(" 1) Dar de alta un empleado");
		System.out.println(" 2) Fichar un empleado");
		System.out.println(" 3) Reparto de beneficios");
		System.out.println(" 4) Pagar a todos los empleados");
		System.out.println(" 5) Información de todos los empleados");
		System.out.println(" 6) Salir");

		String nombre, dni, direccion, empresaProcede;
		int telef, empleId, horas;
		boolean externo;
		double beneficio, beneficioIndividual;
		int opt = 0, pos, empPropios;

		LinkedList<Empleado> empleados = new LinkedList<Empleado>();

		do {
			switch (opt) {
			case 1:
				sc.nextLine();
				System.out.println("Nomnre: ");
				nombre = sc.nextLine();
				System.out.println("DNI: ");
				dni = sc.nextLine();
				System.out.println("Dirección: ");
				direccion = sc.nextLine();
				System.out.println("Telefono: ");
				telef = sc.nextInt();
				System.out.println("Empleado externo? ");
				externo = sc.nextBoolean();
				if (externo) {
					System.out.println("Empresa procedencia: ");
					empresaProcede = sc.nextLine();
					empleados.add(new Externo(nombre, dni, direccion, telef, empresaProcede));
				} else {
					empleados.add(new Propio(nombre, dni, direccion, telef));
				}
				break;
			case 2:
				System.out.println("Identificador Empleado: ");
				empleId = sc.nextInt();
				System.out.println("Horas: ");
				horas = sc.nextInt();
				pos = buscarEmpleId(empleados, empleId);
				if (pos != -1) {
					if (empleados.get(pos).ficharHoras(horas)) {
						System.out.println("Horas fichadas");
						System.out.println(empleados.get(pos));
					} else {
						System.out.println("No se aceptan horas negativas");
					}
				} else {
					System.out.println("Empleado no encontrado");
				}
				break;
			case 3:
				System.out.println("Beneficio: ");
				beneficio = sc.nextDouble();
				if (beneficio < 0) {
					System.out.println("Beneficio NO puede ser negativo");
				} else {
					empPropios = contrarEmpleadosPropios(empleados);
					beneficioIndividual = beneficio / empPropios;
					System.out.println("Empleados Propios: " + empPropios);
					System.out.println("Le toca a cada uno: " + beneficioIndividual);
					for (Empleado empleado : empleados) {
						if (empleado instanceof Propio) {
							empleado.setBeneficio(beneficioIndividual);
						}
					}
				}
				break;
			case 4:

				break;
			case 5:

				break;
			case 6:
				System.out.println("Adeu");
				break;
			default:
				break;
			}
		} while (opt != 6);
		System.out.println("Fin del programa");
	}

	public static int buscarEmpleId(LinkedList<Empleado> empleados, int empleId) {
		for (int i = 0; i < empleados.size(); i++) {
			if (empleados.get(i).getEmpleId() == empleId) {
				return i;
			}
		}
		return -1;
	}

	public static int contrarEmpleadosPropios(LinkedList<Empleado> empleados) {
		int cont = 0;
		for (int i = 0; i < empleados.size(); i++) {
			if (empleados.get(i) instanceof Propio) {
				cont++;
			}
		}
		return cont;
	}
}
