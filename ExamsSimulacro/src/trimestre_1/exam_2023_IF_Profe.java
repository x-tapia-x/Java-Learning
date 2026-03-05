package trimestre_1;

import java.util.Scanner;

public class exam_2023_IF_Profe {

	public static void main(String[] args) {
		boolean garaje;
		double precio;
		final double BASEGARAJE = 100, BASE = 75;
		int planta, dia = 0;
		char puerta;
		boolean correcto = true;

		char diaEntrada;
		int diaE = 0, noche, diaS;

		Scanner sc = new Scanner(System.in);
		System.out.println("Tiene garaje (true/false)?");
		garaje = sc.nextBoolean();
		if (garaje)
			precio = BASEGARAJE;
		else
			precio = BASE;
		System.out.println("Anota planta");
		planta = sc.nextInt();
		if (planta < 0 || planta > 10)
			System.out.println("Planta incorrecta");
		else {
			if (planta >= 3 && planta <= 5)
				precio += 5;
			else if (planta >= 6 && planta <= 9)
				precio += 7;
			else if (planta == 10)
				precio += 10;
			if (planta == 6) {
				System.out.println("Anota puerta");
				sc.nextLine(); // Limpio buffer
				puerta = sc.nextLine().charAt(0);
				if (puerta != 'A' && puerta != 'B' && puerta != 'C' && puerta != 'D') {
					System.out.println("Puerta incorrecta");
					// Se podría poner System.exit(0);
					// correcto=false
				} else if (puerta == 'A' || puerta == 'B')
					precio += 5;

			}
			if (correcto) {
				System.out.println("Días de alquiler");
				dia = sc.nextInt();
				precio = precio * dia;
				if (dia >= 14)
					precio = precio * 0.75;
				else if (dia >= 7)
					if (garaje)
						precio = precio * 0.8;
					else
						precio = precio * .85;
				System.out.println("Precio total alquiler:" + precio);
			}

			// Leer diaEntrada y noche
			sc.nextLine(); // Te faltó esto. Después de haber leido el día, para leer ahora un char tienes
							// que limpiar el buffer
			System.out.println("Introduce el día de entrada");
			diaEntrada = sc.nextLine().charAt(0);
			noche = dia;

			switch (diaEntrada) {

			case 'L':
			case 'l':
				diaE = 0;
				break;

			case 'M':
			case 'm':
				diaE = 1;
				break;
			case 'X':
			case 'x':
				diaE = 2;
				break;
			case 'J':
			case 'j':
				diaE = 3;
				break;
			case 'V':
			case 'v':
				diaE = 4;
				break;

			case 'S':
			case 's':
				diaE = 5;
				break;

			case 'D':
			case 'd':
				diaE = 6;
				break;
			}
			diaS = diaE + noche;
			diaS = diaS % 7;
			switch (diaS) {
			case 0:
				System.out.println(" Ha salido el Lunes");
				break;
			case 1:
				System.out.println(" Ha salido el martes");
				break;
			case 2:
				System.out.println("Ha salido el miercoles");
				break;
			case 3:
				System.out.println("Ha salido el jueves");
				break;
			case 4:
				System.out.println("Ha salido el viernes");
				break;
			case 5:
				System.out.println(" Ha salido el sabado");
				break;
			case 6:
				System.out.println("Ha salido el domingo");
				break;
			}
			sc.close();
		}

	}

}
