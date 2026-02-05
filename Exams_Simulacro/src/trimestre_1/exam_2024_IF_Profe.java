package trimestre_1;

import java.util.Locale;
import java.util.Scanner;

public class exam_2024_IF_Profe {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		// TODO Auto-generated method stub
		double impMes = 0, total;
		int edad, dias;
		boolean becario, canarias;
		final double IMPA = 450, IMPB = 400, IMPC = 350;
		char nivel;

		System.out.println("Introduce nivel país destino  (a/b/c)");
		nivel = sc.nextLine().charAt(0);

		switch (nivel) {
		case 'a':
		case 'A':
			impMes = IMPA;
			break;
		case 'b':
		case 'B':
			impMes = IMPB;
			break;
		case 'c':
		case 'C':
			impMes = IMPC;
			break;
		default:
			System.out.println("Nivel incorrecto");
			// System.exit(0);
		}
		// Sólo continúo si el nivel es correcto
		if (impMes != 0) {
			System.out.println("Introduce la edad:");
			edad = sc.nextInt();
			if (edad < 18)
				impMes += 250;
			// impMes=impMes+250
			else {
				System.out.println("Eres becario MEC?(true/false)");
				becario = sc.nextBoolean();
				System.out.println("Eres de canaria?(true/false)");
				canarias = sc.nextBoolean();
				if (becario || canarias)
					impMes += 100;
			}

			System.out.println("Dias de tu movilidad:");
			dias = sc.nextInt();
			if (dias < 60 || dias > 90)
				System.out.println("Número de días incorrecto");
			// Si los días son correctos entro en el else
			else {
				total = (dias / 30) * impMes + (dias % 30) * impMes / 30;
				System.out.println("Va a cobrar:" + total + " euros");
				if (total != (int) total)
					System.out.println("Tiene decimales");
			}

		}
		sc.close();
	}

}
