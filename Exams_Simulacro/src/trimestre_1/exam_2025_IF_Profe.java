package trimestre_1;

import java.util.Locale;
import java.util.Scanner;

public class exam_2025_IF_Profe {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		char tipoCombustible;
		int billete20, billete10, billete5, eleccion;

		double importePagar, gasolina = 1.52, diesel = 1.38, biodiesel = 1.71, precio = 0, importeGastar,
				litrosRepostar = 0, vuelto, sobrante;
		boolean correcto = true;

		System.out.print("Anota el tipo de carburante: ");
		tipoCombustible = sc.nextLine().charAt(0);
		switch (tipoCombustible) {
		case 'd':
		case 'D':
			precio = diesel;
			break;
		case 'g':
		case 'G':
			precio = gasolina;
			break;

		case 'b':
		case 'B':
			precio = biodiesel;
			break;
		default:
			correcto = false;
			System.out.println("Error al elegir el tipo");
		}
		if (correcto) {
			System.out.println("¿Qué desea?");
			System.out.println("1. Depósito lleno");
			System.out.println("2. Importe concreto");
			System.out.print("Elije una opción: ");
			eleccion = sc.nextInt();
			if (eleccion == 1) {
				System.out.print("Cuantos litros tiene su depósito?: ");
				litrosRepostar = sc.nextDouble();
				if (litrosRepostar > 100) {
					System.out.println("Error. No debe superar los 100L máx");
					correcto = false;
				} else {
					precio = precio * litrosRepostar;
					System.out.println("Importe a pagar: " + precio + "€");
				}
			} else if (eleccion == 2) {
				System.out.print("Qué importe quiere gastar?: ");
				importeGastar = sc.nextDouble();
				if (importeGastar % 5 == 0 && importeGastar >= 10 && importeGastar <= 150) {
					litrosRepostar = importeGastar / precio;
					precio = importeGastar;
				} else {
					System.out.print("Error, no cumple con los requisitos");
					correcto = false;
				}
			} else {
				System.out.println("Error. Opción no válida");
			}
			if (correcto) {
				if (litrosRepostar >= 10 && litrosRepostar <= 20) {
					switch (tipoCombustible) {
					case 'b':
					case 'B':
					case 'd':
					case 'D':
						precio -= precio * 0.1;
						System.out.println("Se aplica 10% de descuento");
						break;
					case 'g':
					case 'G':
						precio -= precio * 0.05;
						System.out.println("Se aplica 5% de descuento");
						break;
					}
				} else if (litrosRepostar >= 20) {
					precio -= precio * 0.15;
					System.out.println("Se aplica 15% de descuento");
				}
				System.out.println("Precio Final: " + precio);
				System.out.print("Importe con el que va a pagar: ");
				importePagar = sc.nextDouble();
				if (importePagar >= precio) {
					vuelto = importePagar - precio;
					System.out.println("Vuelto: " + vuelto);
					billete20 = (int) (vuelto / 20);
					billete10 = (int) ((vuelto % 20) / 10);
					billete5 = (int) (((vuelto % 20) % 10) / 5);
					sobrante = (((vuelto % 20) % 10) % 5);
					System.out.println("Billetes:");
					if (billete20 != 0) {
						System.out.println("De 20€: " + billete20);
					}
					if (billete10 != 0) {
						System.out.println("De 10€: " + billete10);
					}
					if (billete5 != 0) {
						System.out.println("De 5€: " + billete5);
					}
					if (sobrante != 0) {
						System.err.println("Y sobra: " + sobrante + "€");
					}
				} else {
					System.out.println("Error. Dinero insuficiente para pagar");
				}
			}
		}
		sc.close();
	}

}
