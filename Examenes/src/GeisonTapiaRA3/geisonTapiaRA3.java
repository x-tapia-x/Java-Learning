package GeisonTapiaRA3;

import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class geisonTapiaRA3 {
	public static void main(String[] args) {

		// GeisonTapiaRA3

		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);
		Random r = new Random();

		String codProducto;
		double precioUnidad, precio = 0, acumulado, presupuesto, totalCompras = 0, totalCompra = 0, compras = 0,
				compraCara1 = 0, compraCara2 = 0;
		final double envioZona3 = 10, envioZona2 = 7, envioZona1 = 5;
		int unidades, enviosRealizados = 0, jubilados = 0;
		do {
			totalCompra = 0;
			acumulado = 0;
			System.out.print("Presupuesto máximo: ");
			presupuesto = sc.nextDouble();
			if (presupuesto != 0) {
				do {
					codProducto = "";
					sc.nextLine();
					do {
						System.out.print("Codigo del producto: ");
						codProducto = sc.nextLine();
						if (codProducto.equals("FIN")) {
							break;
						}
					} while (!validarCodigoP(codProducto));
					if (!codProducto.equals("FIN")) {
						unidades = r.nextInt(4) + 1;
						System.out.println("Unidades: " + unidades);
						do {
							System.out.print("Precio por unidad: ");
							precioUnidad = sc.nextDouble();
						} while (precioUnidad < 0);
						precio = calcularPrecio(precioUnidad, unidades, codProducto);
						System.out.println("Precio total Producto: " + precio + "€");
						if (presupuesto >= acumulado + precio) {
							acumulado += precio;
						} else {
							System.out.println("Supera el precio. Producto cancelado");
						}
						System.out.println("Total gastado: " + acumulado + "€");
					}
					System.out.println();
					if (acumulado == presupuesto) {
						break;
					}
				} while (!codProducto.equals("FIN"));
				totalCompra = acumulado;
				int zonaEnvio;
				double precioEnvio = 0;
				boolean envio = true, jubilado;

				System.out.print("Escribe la zona: ");
				zonaEnvio = sc.nextInt();
				switch (zonaEnvio) {
				case 1:
					precioEnvio = envioZona1;
					break;
				case 2:
					precioEnvio = envioZona2;
					break;
				case 3:
					precioEnvio = envioZona3;
					break;
				default:
					envio = false;
				}
				if (envio) {
					enviosRealizados++;
					System.out.print("Es usted jubilado?(true/false): ");
					jubilado = sc.nextBoolean();
					if (jubilado) {
						precioEnvio = 0;
						jubilados++;
					}
					totalCompra += precioEnvio;
					System.out.println("--------------------------------------");
					System.out.println("Total de la compra: " + totalCompra + "€");
					System.out.println("--------------------------------------");
					System.out.println();
					if (totalCompra > compraCara1) {
						compraCara2 = compraCara1;
						compraCara1 = totalCompra;
					} else {
						if (totalCompra > compraCara2) {
							compraCara2 = totalCompra;
						}
					}
					totalCompras += totalCompra;
					compras++;
				} else {
					System.out.println("--------------------------------------");
					System.out.println("Zona no permitida. Envio cancelado");
					System.out.println("--------------------------------------");
				}
			}
		} while (presupuesto != 0);
		System.out.println("==========================================================");
		System.out.println("Envios realizados: " + enviosRealizados);
		System.out.println("Porcentajes envios a Jubilados: " + ((double) jubilados / enviosRealizados * 100) + "%");
		System.out.println("Media de las compras: " + totalCompras / compras);
		System.out.println("Importe de la compra más cara: " + compraCara1 + "€");
		System.out.println("Importe de la segunda compra más cara: " + compraCara2 + "€");
		sc.close();
	}

	public static boolean validarCodigoP(String codigo) { // Funcion que valida el codigo del producto
		if (codigo.length() < 4 || codigo.length() > 5) {
			return false;
		} else {
			if (codigo.charAt(0) != 'P') {
				return false;
			} else {
				if (codigo.charAt(1) >= 'A' && codigo.charAt(1) <= 'Z') {
					for (int i = 2; i < codigo.length(); i++) {
						if (codigo.charAt(i) > '9' || codigo.charAt(i) < '0')
							return false;
					}
				} else {
					return false;
				}
			}

		}
		return true;
	}

	public static double calcularPrecio(double precioUnidad, int unidades, String codProducto) {
		// Funcion que calcula el precio del producto
		double precio = 0;
		char seccion;
		int tresXDos;
		precio = precioUnidad * unidades;
		seccion = codProducto.charAt(1);
		if (seccion == 'P') { // Si es Pescaderia
			precio -= precio * 0.2;
		} else {
			if (seccion == 'L') { // Si es Lacteos
				tresXDos = unidades / 3;
				precio -= tresXDos * precioUnidad;
			}
		}
		return precio;
	}
}
