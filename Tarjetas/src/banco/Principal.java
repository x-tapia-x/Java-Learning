package banco;

import java.io.*;
import java.time.LocalDate;
import java.util.*;
import java.sql.*;

import bbdd.*;
import modelos.*;

public class Principal {

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
		Random r = new Random();
		int opc = 0;

		BD_Banco bd = new BD_Banco("mysql-properties.xml");

		int opt;
		do {
			System.out.println(" ******************* BANCO ******************* ");
			System.out.println("1. Dar de alta una tarjeta de crédito");
			System.out.println("2. Dar de alta una tarjeta de débito");
			System.out.println("3. Sacar dinero de una tarjeta de débito.");
			System.out.println("4. Sacar dinero de una tarjeta de crédito.");
			System.out.println("5. Cargar movimientos de tarjeta");
			System.out.println("6. Mostrar info de cuenta de titular");
			System.out.println("7. Leer movimientos de fichero");
			System.out.println("8. Salir");
			System.out.print("Elige una opción: ");
			opt = sc.nextInt();
			String dni, dni2, dni3;
			int opción, filas;
			int numTarjeta, numCuenta, bloqueada;
			String titular1, titular2, titular3, nombreTitular;
			double saldo, limite, dinero;
			LocalDate fecha;
			char tipo;
			String clave;

			ArrayList<Cuenta> listaCuentas = null;
			Tarjeta tarjeta;
			Cuenta cuenta;

			switch (opt) {
			case 1:
				sc.nextLine();
				System.out.print("DNI: ");
				dni = sc.nextLine();
				try {
					listaCuentas = bd.infoCuentas(dni);
					if (listaCuentas.size() == 0) {
						System.out.println("No hay cuentas para listar");
					} else {
						for (int i = 0; i < listaCuentas.size(); i++) {
							System.out.println((i + 1) + ") " + listaCuentas.get(i));
						}
						System.out.print("Elige una Cuenta: ");
						opción = sc.nextInt();
						if (opción > listaCuentas.size() || opción < 0) {
							System.out.println("Opción no válida");
						} else {
							opción--;
							numTarjeta = r.nextInt(1000) + 1000;
							System.out.println("Número de tarjeta: " + numTarjeta);
							sc.nextLine();
							System.out.print("Titular: ");
							nombreTitular = sc.nextLine();

							System.out.print("Limite: ");
							limite = sc.nextDouble();

							sc.nextLine();
							System.out.print("Clave: ");
							clave = sc.nextLine();
							tarjeta = new Credito(numTarjeta, listaCuentas.get(opción).getNúmero(), nombreTitular,
									limite, clave);
							System.out.println(tarjeta);
							filas = bd.altaTajeta(tarjeta);
							switch (filas) {
							case 0:
								System.out.println("No se ha podido añadir la tarjeta");
								break;
							case 1:
								System.out.println("Tajeta añadida con exito");
								break;
							default:
								break;
							}

						}
					}
				} catch (ErrorBaseDatos e) {
					System.out.println("Contactar con sistemas: " + e.getMessage());
				}
				break;
			case 2:
				System.out.print("Número de cuenta: ");
				numCuenta = sc.nextInt();
				try {
					cuenta = bd.consultarCuenta(numCuenta);
					if (cuenta == null) {
						System.out.println("No existe la cuenta");
					} else {
						System.out.println(cuenta);
						numTarjeta = bd.maxNumTarjeta() + 1;
						sc.nextLine();
						System.out.print("Nombre titular: ");
						nombreTitular = sc.nextLine();
						System.out.print("Clave: ");
						clave = sc.nextLine();
						tarjeta = new Debito(numTarjeta, numCuenta, nombreTitular, clave);
						filas = bd.altaTajeta(tarjeta);
						switch (filas) {
						case 0:
							System.out.println("No se ha podido añadir la tarjeta");
							break;
						case 1:
							System.out.println("Tajeta añadida con exito");
							break;
						default:
							break;
						}
					}
				} catch (ErrorBaseDatos e) {
					System.out.println("Contactar con sistemas: " + e.getMessage());
				}
				break;
			case 3:
				System.out.print("Numéro de tarjeta: ");
				numTarjeta = sc.nextInt();
				sc.nextLine();
				System.out.print("Clave: ");
				clave = sc.nextLine();
				System.out.print("Dinero: ");
				dinero = sc.nextDouble();
				try {
					tarjeta = bd.consultarTarjeta(numTarjeta);
					if (tarjeta == null) {
						System.out.println("Tarjeta no encontrada");
					} else {
						int num;
						if (!(tarjeta instanceof Debito)) {
							num = 0;
						} else {
							num = tarjeta.validaciónTarjeta(clave, dinero);
						}
						switch (num) {
						case -1:
							System.out.println("Saldo insuficiente");
							break;
						case 0:
							System.out.println("No es Débito");
							break;
						case 1:
							Movimiento m = new Movimiento(tarjeta.getNumero(), dinero);
							filas = bd.sacarDineroDebito(m);
							switch (filas) {
							case -1:
								System.out.println("Saldo insuficiente");
								break;
							case 0:
								System.out.println("Tarjeta Débito no encontrada");
								break;
							case 1:
								System.out.println("Se ha sacado dinero con exito");
								break;
							}
							break;
						case 2:
							System.out.println("Clave incorrecta");
							break;
						case 3:
							System.out.println("Lo sentimos! Su tarjeta está bloqueada");
							break;
						}

					}
				} catch (ErrorBaseDatos e) {
					System.out.println("Contactar con sistemas: " + e.getMessage());
				}
				break;
			case 4:
				System.out.print("Numéro de tarjeta: ");
				numTarjeta = sc.nextInt();
				sc.nextLine();
				System.out.print("Clave: ");
				clave = sc.nextLine();
				System.out.print("Dinero: ");
				dinero = sc.nextDouble();
				try {
					tarjeta = bd.consultarTarjeta(numTarjeta);
					if (tarjeta == null) {
						System.out.println("Tarjeta no encontrada");
					} else {
						int num;
						if (!(tarjeta instanceof Credito)) {
							num = 0;
						} else {
							num = tarjeta.validaciónTarjeta(clave, dinero);
						}
						switch (num) {
						case 0:
							System.out.println("No es Crédito");
							break;
						case 1:
							Movimiento m = new Movimiento(tarjeta.getNumero(), dinero);
							filas = bd.registrarMovimiento(m);
							switch (filas) {
							case 0:
								System.out.println("Tarjeta Débito no encontrada");
								break;
							case 1:
								System.out.println("Se ha registrado el movimiento correctamente");
								break;
							}
							break;
						case 2:
							System.out.println("Clave incorrecta");
							break;
						case 3:
							System.out.println("Lo sentimos! Su tarjeta está bloqueada");
							break;
						case 4:
							System.out.println("No puedes superar el limite");
							break;
						}
					}
				} catch (ErrorBaseDatos e) {
					System.out.println("Contactar con sistemas: " + e.getMessage());
				}
				// continuar
				break;
			case 5:
				System.out.print("Número Tarjeta: ");
				numTarjeta = sc.nextInt();
				try {
					filas = bd.cargarMovimientos(numTarjeta);
					switch (filas) {
					case 0:
						System.out.println("Sin movimientos NO CARGADOS en la tarjeta");
						break;
					case 1:
						System.out.println("Cargado con exito");
						break;
					}
				} catch (ErrorBaseDatos e) {
					e.printStackTrace();
				}
				break;
			case 6:
				sc.nextLine();
				System.out.print("Nombre titular: ");
				nombreTitular = sc.nextLine();
				ArrayList<Tarjeta> listaTarjetas;
				try {
					listaTarjetas = bd.tarjetarPorNombreTitular(nombreTitular);
					if (listaTarjetas.size() == 0) {
						System.out.println("No hay tarjetas para ese usuario");
					} else {
						for (Tarjeta tarjet2 : listaTarjetas) {
							System.out.println(tarjet2);
						}
					}
				} catch (ErrorBaseDatos e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				break;
			case 7:

				break;
			}
		} while (opt != 8);

	}

}
