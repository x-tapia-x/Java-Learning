package trimestre_1;

import java.util.Locale;
import java.util.Scanner;

public class exam_2024_IF {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		char tipoVida, MEC, canarias;
		int edad, dias, mes, restoDias;
		double becaErasmus = 0;
		boolean error = false;

		System.out.print("Escribe tu tipo de vida: ");
		tipoVida = sc.nextLine().charAt(0);

		switch (tipoVida) {
		case 'A':
		case 'a':
			becaErasmus = 450;
			break;
		case 'B':
		case 'b':
			becaErasmus = 400;
			break;
		case 'C':
		case 'c':
			becaErasmus = 350;
			break;
		default:
			error = true;
		}
		if (error) {
			System.out.println("Error en el tipo");
		} else {

			System.out.print("Escribe tu edad: ");
			edad = sc.nextInt();

			System.out.print("Recibes Beca Mec? (s/n): ");
			sc.nextLine();
			MEC = sc.nextLine().charAt(0);
			System.out.print("Vives en Canarias? (s/n): ");
			canarias = sc.nextLine().charAt(0);

			if (edad < 18) {
				becaErasmus += 250;
			} else {
				if (MEC == 's' || MEC == 'S' || canarias == 's' || canarias == 'S') {
					becaErasmus += 100;
				} else {
					if (MEC != 'n' || MEC != 'N' || canarias != 'n' || canarias != 'N') {
						System.out.println("Error, no especificas ni 's' ni 'n'");
						error = true;
					} else {
						error = false;
					}
				}
			}
			if (error) {
				System.out.println("Error s/n");
			} else {
				System.out.print("Días de movilidad(60<=dias<=90): ");
				dias = sc.nextInt();
				if (dias >= 60 && dias <= 90) {
					mes = dias / 30;
					restoDias = dias % 30;

					becaErasmus = becaErasmus * mes + becaErasmus * restoDias / 30;

					System.out.println("Tu beca es: " + becaErasmus);

				} else {
					System.out.println("Error en el número de dias");
				}

			}

		}
		sc.close();
	}

}
