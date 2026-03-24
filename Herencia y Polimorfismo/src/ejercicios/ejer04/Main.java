package ejercicios.ejer04;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);

		String nombre, dni, direccion, empresaProcede;
		int telef, empleId, horas;
		boolean externo;
		double beneficio, beneficioIndividual, acordado;
		int opt = 0, pos, empPropios;

		LinkedList<Empleado> empleados = new LinkedList<Empleado>();

		empleados.add(new Propio("Samuel", "S12355", "Calle San benido", 696969696, 30.0));
		empleados.add(new Externo("Pilar", "P12345", "Calle felipe III", 909090901, "Salesianas"));
		empleados.add(new Propio("Pedro", "P99955", "Calle Agustin", 666777888, 10));
		empleados.add(new Propio("Jose", "J7711", "Calle Agustin", 666777888, 10));
		empleados.add(new Externo("Maria", "M33333", "Calle Libetad", 633364445, "Axiliadora"));
		System.out.println("Menu: ");
		System.out.println(" 1) Dar de alta un empleado");
		System.out.println(" 2) Fichar un empleado");
		System.out.println(" 3) Reparto de beneficios");
		System.out.println(" 4) Pagar a todos los empleados");
		System.out.println(" 5) Información de todos los empleados");
		System.out.println(" 6) Salir");

		do {
			System.out.print("Opción: ");
			opt = sc.nextInt();
			switch (opt) {
			case 1:
				sc.nextLine();
				System.out.print("Nombre: ");
				nombre = sc.nextLine();
				System.out.print("DNI: ");
				dni = sc.nextLine();
				System.out.print("Dirección: ");
				direccion = sc.nextLine();
				System.out.print("Telefono: ");
				telef = sc.nextInt();
				System.out.print("Empleado externo? ");
				externo = sc.nextBoolean();
				if (externo) {
					System.out.print("Empresa procedencia: ");
					empresaProcede = sc.nextLine();
					empleados.add(new Externo(nombre, dni, direccion, telef, empresaProcede));
				} else {
					System.out.print("Cantidad acordada: ");
					acordado = sc.nextDouble();
					empleados.add(new Propio(nombre, dni, direccion, telef, acordado));
				}
				break;
			case 2:
				System.out.print("Identificador Empleado: ");
				empleId = sc.nextInt();
				pos = buscarEmpleId(empleados, empleId);
				if (pos != -1) {
					System.out.print("Horas: ");
					horas = sc.nextInt();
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
				System.out.print("Beneficio: ");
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
				for (Empleado empleado : empleados) {
					System.out.println(empleado);
					System.out.println("Salario pagado: " + empleado.salarioPagar());
					empleado.reinciarSalario();
				}
				break;
			case 5:
				for (Empleado empleado : empleados) {
					System.out.println(empleado);
				}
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
