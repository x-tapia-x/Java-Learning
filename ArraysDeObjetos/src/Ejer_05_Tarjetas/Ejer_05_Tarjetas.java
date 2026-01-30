package Ejer_05_Tarjetas;

import java.util.Locale;
import java.util.Scanner;

public class Ejer_05_Tarjetas {

	static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

	static Tarjeta[] tarjetas = new Tarjeta[10];
	static int contTarjetas = 0;

	public static void main(String[] args) {
		tarjetas[contTarjetas++] = new Tarjeta(12345, "Geison Tapia", "0234", 10);
		tarjetas[contTarjetas++] = new Tarjeta(12346, "Geison Tapia", "0000", 3);
		tarjetas[contTarjetas++] = new Tarjeta(54321, "Franklin Bonilla", "0000", 12);
		tarjetas[contTarjetas++] = new Tarjeta(12121, "Karoll Trejos", "1212", 9);

		int opt = 0;
		do {
			System.out.println("Elije una opción: ");
			System.out.println(" 1. Dar de alta una tarjeta ");
			System.out.println(" 2. Realizar un pago");
			System.out.println(" 3. Comprobar misma tarjeta");
			System.out.println(" 4. Recargar");
			System.out.println(" 5. Bloquear o Desbloquear una tarjeta");
			System.out.println(" 6. Mostrar la información de todas las tarjetas");
			System.out.println(" 7. Mostrar el número de tajeras bloqueadas");
			System.out.println(" 8. Salir");
			do {
				System.out.print("Opción: ");
				opt = sc.nextInt();
				if (opt < 1 || opt > 8)
					System.out.println("Opción no válida");
			} while (opt < 1 || opt > 8);

			int numTarjeta, pos, pos2, mes, año, mes2, año2;
			String titurlar, clave;
			double saldo, importe;

			switch (opt) {
			case 1:
				if (contTarjetas < tarjetas.length) {
					System.out.print("Número de Tarjeta: ");
					numTarjeta = sc.nextInt();
					sc.nextLine();
					System.out.print("Titular: ");
					titurlar = sc.nextLine();
					System.out.print("Clave: ");
					clave = sc.nextLine();
					System.out.print("Saldo: ");
					saldo = sc.nextDouble();

					tarjetas[contTarjetas++] = new Tarjeta(numTarjeta, titurlar, clave, saldo);
				} else
					System.out.println("Se han superado el max de tarjetas");
				break;
			case 2:
				System.out.print("Número de Tarjeta: ");
				numTarjeta = sc.nextInt();
				sc.nextLine();
				System.out.print("Clave: ");
				clave = sc.nextLine();
				System.out.print("Importe a pagar: ");
				importe = sc.nextDouble();
				System.out.print("Mes: ");
				mes = sc.nextInt();
				System.out.print("Año: ");
				año = sc.nextInt();
				pos = buscarNumTarjeta(numTarjeta);
				if (pos > -1)
					if (tarjetas[pos].pagar(importe, clave, mes, año))
						System.out.println("Pagado con exito");
					else
						System.out.println("Error al pagar");
				else
					System.out.println("Tarjeta no encontrada");

				break;
			case 3:
				System.out.print("Número de Tarjeta: ");
				numTarjeta = sc.nextInt();
				pos = buscarNumTarjeta(numTarjeta);
				if (pos > -1) {
					System.out.print("Número de Tarjeta 2: ");
					numTarjeta = sc.nextInt();
					pos2 = buscarNumTarjeta(numTarjeta);
					if (pos2 < -1) {
						System.out.println("Segunda tarjeta no encontrada");
					} else {
						if (Tarjeta.mismaTarjeta(tarjetas[pos], tarjetas[pos2])) {
							año = tarjetas[pos].getAño();
							año2 = tarjetas[pos2].getAño();
							if (año > año2) {
								tarjetas[pos] = null;
								reemoverTarjetas(pos);
							} else {
								if (año < año2) {
									tarjetas[pos2] = null;
									reemoverTarjetas(pos2);
								} else {
									mes = tarjetas[pos].getMes();
									mes2 = tarjetas[pos2].getMes();
									if (mes > mes2) {
										tarjetas[pos] = null;
										reemoverTarjetas(pos);
									} else {
										if (mes < mes2) {
											tarjetas[pos2] = null;
											reemoverTarjetas(pos2);
										} else {
											System.out.println("Casualmente Tienen la misma antiguedad");
										}
									}
								}
							}

						} else
							System.out.println("No son la misma");
					}
				} else {
					System.out.println("Tarjeta no encontrada");
				}
				break;
			case 4:
				System.out.print("Número de Tarjeta: ");
				numTarjeta = sc.nextInt();
				sc.nextLine();
				System.out.print("Clave: ");
				clave = sc.nextLine();
				System.out.print("Importe a pagar: ");
				importe = sc.nextDouble();
				System.out.print("Mes: ");
				mes = sc.nextInt();
				System.out.print("Año: ");
				año = sc.nextInt();
				pos = buscarNumTarjeta(numTarjeta);
				if (pos > -1)
					if (tarjetas[pos].recargar(importe, clave, mes, año))
						System.out.println("Pagado con exito");
					else
						System.out.println("Error al pagar");
				else
					System.out.println("Tarjeta no encontrada");

				break;
			case 5:
				System.out.print("Número de Tarjeta: ");
				numTarjeta = sc.nextInt();
				pos = buscarNumTarjeta(numTarjeta);
				if (pos > -1)
					tarjetas[pos].bloquearDesbloquear();
				else
					System.out.println("Tarjeta no encontrada");
				break;
			case 6:
				for (int i = 0; i < contTarjetas; i++) {
					System.out.println(tarjetas[i].toString());
				}
				break;
			case 7:
				System.out.println("Tarjetas bloqueadas: " + Tarjeta.getTarjetasBloqueadas());
				break;
			}
		} while (opt != 8);
		System.out.println(" ==== FIN DEL PROGRAMA ====");
	}

	public static void reemoverTarjetas(int pos) {
		// Esto solo sirve si solo se elimina una tarjeta, y le pasamos la posicion en
		// la que ha sido eliminada
		for (int i = pos; i < contTarjetas - 1; i++) {
			tarjetas[i] = tarjetas[i + 1];
		}
		tarjetas[pos] = null;
		contTarjetas--;
	}

	public static int buscarNumTarjeta(int numT) {
		for (int i = 0; i < contTarjetas; i++) {
			if (tarjetas[i].getNumero() == numT) {
				return i;
			}
		}
		return -1;
	}
}
