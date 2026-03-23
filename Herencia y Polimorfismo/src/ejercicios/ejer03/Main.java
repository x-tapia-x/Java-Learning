package ejercicios.ejer03;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

import Utilidades.noExisteFicheroException;
import Utilidades.utilidades;

public class Main {

	public static void main(String[] args) throws IOException {
		LinkedList<Cuenta> cuentas = new LinkedList<Cuenta>();
		Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
		int opt = 0;

		try {
			String[] linea;
			Double sal;
			HashSet<String> nifs;
			ArrayList<String> lineas = utilidades.leerFichero("Directorio/cuentas.txt");
			for (String l : lineas) {
				linea = l.split(",");
				sal = Double.parseDouble(linea[0]);
				nifs = new HashSet<String>();
				for (int i = 1; i < linea.length; i++) {
					nifs.add(linea[i]);
				}
				try {
					cuentas.add(new Cuenta(sal, nifs));
				} catch (crearCuentaException e) {
					System.out.println("Error: " + e.getMessage());
				}
			}

			lineas = utilidades.leerFichero("Directorio/cuentones.txt");
			for (String l : lineas) {
				linea = l.split(",");
				sal = Double.parseDouble(linea[0]);
				nifs = new HashSet<String>();
				for (int i = 1; i < linea.length; i++) {
					nifs.add(linea[i]);
				}
				try {
					cuentas.add(new Cuentón(sal, nifs));
				} catch (crearCuentaException e) {
					System.out.println("Error: " + e.getMessage());
				}
			}

		} catch (noExisteFicheroException e) {
			System.out.println(e.getMessage());
			System.exit(0);
		} catch (IOException e) {
			System.out.println(e.getMessage());
			System.exit(0);
		}

		for (Cuenta c : cuentas) {
			System.out.println(c);
		}

		do {
			System.out.println("1) Dar de alta una cuenta");
			System.out.println("2) Borrar una cuenta");
			System.out.println("3) Calcuar interes por dia");
			System.out.println("4) Sorte un viaje entre cuentones");
			System.out.println("5) Salir");
			System.out.print("Opción: ");
			opt = sc.nextInt();
			HashSet<String> titulares = new HashSet<String>();
			String titular;
			double saldo;
			int dias;
			boolean cuentón;
			switch (opt) {
			case 1:
				sc.nextLine();
				for (int i = 1; titulares.size() < 3; i++) {
					System.out.print("Titular Nº" + i + ": ");
					titular = sc.nextLine();
					if (titular.equalsIgnoreCase("FIN")) {
						break;
					}
					titulares.add(titular);
				}
				System.out.print("Saldo: ");
				saldo = sc.nextDouble();
				System.out.print("¿Cuenton?: ");
				cuentón = sc.nextBoolean();
				try {
					if (cuentón) {
						cuentas.add(new Cuentón(saldo, titulares));
					} else {
						cuentas.add(new Cuenta(saldo, titulares));
					}
				} catch (crearCuentaException e) {
					System.out.println(e.getMessage());
				}
				break;
			case 2:
				sc.nextLine();
				System.out.print("NIF: ");
				titular = sc.nextLine();
				Iterator<Cuenta> it0 = cuentas.iterator();

				while (it0.hasNext()) {
					Cuenta cuenta = it0.next();
					titulares = cuenta.getTitulares();
					if (titulares.contains(titular)) {
						it0.remove();
					}
				}
				for (Cuenta c : cuentas) {
					System.out.println(c);
				}
				break;
			case 3:
				System.out.print("Dias: ");
				dias = sc.nextInt();
				Iterator<Cuenta> it = cuentas.iterator();
				while (it.hasNext()) {
					Cuenta c = it.next();
					System.out.println((c.getSaldo() * c.getInteres() * dias) / 365);
				}
				break;
			case 4:
				ArrayList<Integer> posCuentones = new ArrayList<Integer>();
				Iterator<Cuenta> it2 = cuentas.iterator();
				int cont = 0;
				while (it2.hasNext()) {
					Cuenta c = it2.next();
					// System.out.println(c.getClass().getName());
					if (c.getClass().getSimpleName().equals("Cuentón")) {
						posCuentones.add(cont);
					}
					cont++;
				}
				Random r = new Random();
				// System.out.println("Cuentones: " + posCuentones.size());
				int alea = r.nextInt(0, posCuentones.size());
				System.out.println("Ganador: " + cuentas.get(posCuentones.get(alea)));
				break;
			default:
				System.out.println("Saliendo... ");
				break;
			}
		} while (opt != 5);
	}
}
