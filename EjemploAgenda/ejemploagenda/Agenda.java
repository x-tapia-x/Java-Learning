/*
 * agenda: Programa principal.
 */

package ejemploagenda;

import java.io.*;
import java.util.*;

import bbdd.BD_Conector;
import modelos.Contacto;
import bbdd.*;

public class Agenda {

	public static void main(String[] args) throws IOException {

		Scanner sc = new Scanner(System.in);
		int opc = 0;
		String nombre = "", telefono = "", apellidos = "";
		Contacto ct;
		BD_Agenda bd = new BD_Agenda("agenda");

		do {
			System.out.println(
					"\n1. Nuevo Contacto\n2. Borrar Contacto\n3. Consultar teléfono\n4. Mostrar contactos\n5. Modificar un contacto\n6. Buscar el nombre y apellido de un contacto dado su telefono\n7. Salir");

			opc = sc.nextInt();
			int filas;
			switch (opc) {
			case 1:
				sc.nextLine();// Limpiando buffer
				System.out.println("Introduce nombre");
				nombre = sc.nextLine();
				System.out.println("Introduce apellidos");
				apellidos = sc.nextLine();
				System.out.println("Introduce telefono");
				telefono = sc.nextLine();
				ct = new Contacto(nombre, apellidos, telefono);
				if (bd.añadir(ct))
					System.out.println("Añadido");
				else
					System.out.println("No se ha podido añadir");
				break;

			case 2:
				sc.nextLine(); // Limpiando buffer
				System.out.println("Introduce telefono");
				telefono = sc.nextLine();
				filas = bd.borrar(telefono);
				switch (filas) {
				case 0:
					System.out.println("No es contacto");
					break;
				case 1:
					System.out.println("Contacto elimindado");
					break;
				default:
					System.out.println("En este momento no podemos eliminar. Inténtalo más tarde");
				}

				break;
			case 3:
				sc.nextLine(); // Limpiando buffer
				System.out.println("Introduce nombre");
				nombre = sc.nextLine();
				System.out.println("Introduce apellidos");
				apellidos = sc.nextLine();
				ct = new Contacto(nombre, apellidos);
				telefono = bd.buscarTelefono(ct);
				if (telefono == null)
					System.out.println("Por motivos técnicos no podemos obtener la información en este momento");
				else if (telefono.equals(""))
					System.out.println("No es contacto");
				else
					System.out.println("Su teléfono es: " + telefono);
				break;
			case 4:
				ArrayList<Contacto> v = bd.mostrarContactos();
				for (int i = 0; i < v.size(); i++)
					System.out.println(v.get(i));
			case 5:
				sc.nextLine(); // Limpiando buffer
				System.out.println("Introduce telefono");
				telefono = sc.nextLine();
				System.out.println("Introduce nuevo nombre");
				nombre = sc.nextLine();
				System.out.println("Introduce nuevos apellidos");
				apellidos = sc.nextLine();
				ct = new Contacto(nombre, apellidos, telefono);
				filas = bd.modificar(ct);
				switch (filas) {
				case 0:
					System.out.println("No es contacto");
					break;
				case 1:
					System.out.println("Contacto modificado");
					break;
				default:
					System.out.println("En este momento no podemos modificarlo. Inténtalo más tarde");
				}
				break;
			case 6:
				sc.nextLine(); // Limpiando buffer
				System.out.println("Introduce telefono");
				telefono = sc.nextLine();
				String[] nombreApellido = bd.buscarNombreApellido(telefono);
				if (nombreApellido == null)
					System.out.println("Por motivos técnicos no podemos obtener la información en este momento");
				else if (nombreApellido[0].equals(""))
					System.out.println("No es contacto");
				else {
					System.out.println("Su nombre es: " + nombreApellido[0]);
					System.out.println("Su apellido es: " + nombreApellido[1]);
				}
				break;
			}
		} while (opc != 7);

	}

}
