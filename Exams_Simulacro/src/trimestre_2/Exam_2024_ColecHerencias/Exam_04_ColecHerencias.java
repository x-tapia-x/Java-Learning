package trimestre_2.Exam_2024_ColecHerencias;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Scanner;

public class Exam_04_ColecHerencias {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);

		ArrayList<Empleado> empleados = new ArrayList<Empleado>();
		LinkedList<Arreglo> arreglos = new LinkedList<Arreglo>();
		HashMap<String, Integer> tiposArreglos = new HashMap<String, Integer>();

		int opt, pos;
		final int optMax = 6;
		do {
			System.out.println("1. Alta arreglo");
			System.out.println("2. Empleado empieza a arreglar");
			System.out.println("3. Empleado termina de arreglar");
			System.out.println("4. Ordenar los Arreglos");
			System.out.println("5. Actualizar el precio de los arreglos normales");
			System.out.println("6. Salir");
			do {
				System.out.print("Opcíon: ");
				opt = sc.nextInt();
			} while (opt < 1 || opt > optMax);

			switch (opt) {
			case 1:

				break;
			case 2:
				break;
			case 3:
				break;
			case 4:

				break;
			case 5:
				break;
			}
		} while (opt != optMax);

		System.out.println(" == Fin del programa == ");
	}

}
