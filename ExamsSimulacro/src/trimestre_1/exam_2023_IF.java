package trimestre_1;

import java.util.Locale;
import java.util.Scanner;

public class exam_2023_IF {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		double precioDepart = 75;
		boolean garaje = false;
		boolean error = false;

		System.out.print("Tiene garaje?(true/false): ");
		garaje = sc.nextBoolean();

		if (garaje) {
			precioDepart = 100;
		}

		System.out.print("¿En qué planta?(0-10): ");
		int planta = sc.nextInt();

		if (planta < 0 || planta > 10) {
			System.out.println("Error al anotar la planta");
		} else {

			if (planta >= 3 && planta <= 5) {
				precioDepart += 5;
			} else if (planta >= 6 && planta <= 9) {
				precioDepart += 7;
				System.out.println("Puerta(A-D): ");
				sc.nextLine();
				char puerta = sc.nextLine().charAt(0);
				if (puerta == 'A' || puerta == 'B') {
					precioDepart += 5;
				} else if (puerta != 'C' && puerta != 'D') {
					System.out.println("Error");
					error = true;
					// System.exit(0);
				}
			} else if (planta == 10) {
				precioDepart += 10;
			}

			if (error) {
				System.out.println("Error en la puerta");
			} else {
				System.out.print("Dias que te vas a quedar: ");
				int dias = sc.nextInt();

				precioDepart *= dias;

				if (dias >= 14) {
					precioDepart -= precioDepart * 0.25;
				} else if (dias >= 7) {
					if (garaje) {
						precioDepart -= precioDepart * 0.20;
					} else {
						precioDepart -= precioDepart * 0.15;
					}
				}

				System.out.print("Dia entrada(L-D): ");
				sc.nextLine();

				char diaEntrada = sc.nextLine().charAt(0);
				int diaSemana = 0;

				// int semanas = dias / 7;
				int restoDias = dias % 7;

				switch (diaEntrada) {
				case 'L':
					diaSemana = 1;
					break;
				case 'M':
					diaSemana = 2;
					break;
				case 'X':
					diaSemana = 3;
					break;
				case 'J':
					diaSemana = 4;
					break;
				case 'V':
					diaSemana = 5;
					break;
				case 'S':
					diaSemana = 6;
					break;
				case 'D':
					diaSemana = 7;
					break;
				default:
					error = true;
					System.out.println("Error en el dia de semana");
				}

				if (!error) {
					diaSemana += restoDias;
					if (diaSemana > 7) {
						diaSemana -= 7;
					}

					char diaSalida = ' ';
					switch (diaSemana) {
					case 0:
						diaSalida = diaEntrada;
						break;
					case 1:
						diaSalida = 'L';
						break;
					case 2:
						diaSalida = 'M';
						break;
					case 3:
						diaSalida = 'X';
						break;
					case 4:
						diaSalida = 'J';
						break;
					case 5:
						diaSalida = 'V';
						break;
					case 6:
						diaSalida = 'S';
						break;
					case 7:
						diaSalida = 'D';
						break;
					}
					System.out.println("Precio ALquiler: " + precioDepart + "€");
					System.out.println("Dia Salida: " + diaSalida);

				}
			}
		}
		sc.close();
	}

}
