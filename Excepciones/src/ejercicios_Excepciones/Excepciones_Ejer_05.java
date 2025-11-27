package ejercicios_Excepciones;

import java.util.Scanner;

public class Excepciones_Ejer_05 {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		char tipoDistintivo;
		int Km;
		double emisiones = 0;
		System.out.println("===== Emisiones de CO2 =====");
		do {
			System.out.print("Tipo de Distintivo: ");
			tipoDistintivo = sc.nextLine().charAt(0);
			System.out.print("Km recorridos: ");
			Km = sc.nextInt();
			try {
				emisiones = calcularEmisiones(tipoDistintivo, Km);
			} catch (DistintivoErroneoException e) {
				System.out.println("Error al recibir el distintivo");
				System.out.println(e.getMessage());
			}
			System.out.println("Emisiones: " + emisiones);
			System.out.println("---------------------------");
			sc.close();
		} while (tipoDistintivo != 'F');

	}

	public static double calcularEmisiones(char distintivo, int Km) throws DistintivoErroneoException {
		double emisiones = 0;
		switch (distintivo) {
		case '0':
			emisiones = 0;
			break;
		case 'E':
			emisiones = 0.001 * Km;
			break;
		case 'C':
			emisiones = 0.02 * Km;
			break;
		case 'B':
			emisiones = 0.05 * Km;
			break;
		default:
			throw new DistintivoErroneoException("Distintivo No permitido");
		}
		return emisiones;

	}
}
