package repaso_Bucles;

import java.util.Locale;
import java.util.Scanner;

public class ejer_01 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);
		String texto = "1231AA";
		String regex = "[0-9][0-9][0-9][A-Z][A-Z]{1,2}";

		if (texto.matches(regex)) {
			System.out.println("Solo tiene números");
		} else {
			System.out.println("extraño");
		}

		sc.close();
	}
}
