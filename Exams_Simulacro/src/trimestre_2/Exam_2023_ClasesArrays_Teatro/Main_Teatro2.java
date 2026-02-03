package trimestre_2.Exam_2023_ClasesArrays_Teatro;

import java.time.LocalDate;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class Main_Teatro2 {

	static Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
	static Representación[] representaciones = new Representación[10];
	static int contRepre;

	public static void main(String[] args) {
		representaciones[contRepre++] = new Representación("Escencia", LocalDate.of(2026, 3, 15));
		representaciones[contRepre++] = new Representación("Wicked", LocalDate.of(2026, 7, 7));
		representaciones[contRepre++] = new Representación("Hamlet", LocalDate.of(2026, 5, 4));
		representaciones[contRepre++] = new Representación("100", LocalDate.of(2026, 10, 10));
		
		menu();
	}

	public static void menu() {
		Random r = new Random();

		int opt = 0;
		do {
			opt = 0;
			System.out.println("Elige una opción");
			System.out.println("1. Dar de alta una representación");
			System.out.println("2. Ordenar las representaciones");
			System.out.println("3. Mostrar la información de todas las representaciones");
			System.out.println("4. Comprar entradas");
			System.out.println("5. Mostrar importe total recaudado");
			System.out.println("6. Dar de alta una representación en pos 2");
			System.out.println("7. Salir");
			do {
				System.out.print("Opción: ");
				opt = sc.nextInt();
				if (opt > 7 || opt < 1) {
					System.out.println("Opción no válida");
				}
			} while (opt > 7 || opt < 1);

			String titulo, codObra;
			LocalDate fecha;
			int eVIP, eNormal;
			double precioCompra;
			int pos;
			switch (opt) {
			case 1:
				if (contRepre > representaciones.length) {
					System.out.println("Total de presentaciones alcanzados");
				} else {
					sc.nextLine();
					System.out.print("Titulo: "); // Hamlet
					titulo = sc.nextLine();
					fecha = misFunciones.pedirFechaFormateada("dd/MM/yyyy"); // 04/05/2026
					pos = buscarFecha(fecha);
					if (pos == -1) {
						representaciones[contRepre++] = new Representación(titulo, fecha);
						System.out.println("Representación creada con éxito");
					} else {
						System.out.println("Esa fecha ya está usada");
						// DUDA: Se debe volver a pedir la fecha?
					}
				}
				break;
			case 2:
				ordenarPorFechas();
				break;
			case 3:
				for (int i = 0; i < contRepre; i++) {
					if (representaciones[i].entradasLibres())
						System.out.println(representaciones[i].toString());
				}
				break;
			case 4:
				sc.nextLine();
				System.out.print("Código de Obra: ");
				codObra = sc.nextLine();
				codObra = codObra.toUpperCase();
				if (!validarFormatoCodObra(codObra)) {
					System.out.println("Formato de código de obra incorrecto");
				} else {
					pos = buscarCod(codObra);
					if (pos >= -1) {
						eVIP = r.nextInt(5);
						// le pongo 5 para que haya la probabilidad de que salga 4 y se produzca el
						// >3
						eNormal = r.nextInt(5);
						System.out.println("Entradas Normales: " + eNormal);
						System.out.println("Entradas VIP: " + eVIP);

						if (eVIP <= 3 && eNormal <= 3)
							if (eVIP + eNormal <= 5) {
								precioCompra = representaciones[pos].comprarEntradas(eVIP, eNormal);
								if (precioCompra == 0) {
									System.out.println("No se ha podido realizar la compra");
								} else {
									System.out.println("Compra realizada de: " + precioCompra + "€");
								}
							} else
								System.out.println("No se puede superar las 5 entradas en total");
						else
							System.out.println("Por categoria no se debe superar las 3 entradas");
					} else {
						System.out.println("Codigo de obra no encontrado");
					}
				}
				break;
			case 5:
				System.out.println("Total Recaudado: " + Representación.getTotalRecaudado());
				break;
			case 6:
				if (contRepre > representaciones.length) {
					System.out.println("Total de presentaciones alcanzados");
				} else {
					sc.nextLine();
					System.out.print("Titulo: "); // Hamlet
					titulo = sc.nextLine();
					fecha = misFunciones.pedirFechaFormateada("dd/MM/yyyy"); // 04/05/2026
					pos = buscarFecha(fecha);
					if (pos == -1) {
						moverRepresentaciones();
						representaciones[1] = new Representación(titulo, fecha);
						System.out.println("Representación creada con éxito");
					}
				}
			}
			System.out.println();
		} while (opt != 7);
		System.out.println(" == FIN DEL PROGRAMA == ");
	}

	public static boolean validarFormatoCodObra(String cod) {
		if (cod.length() != 8)
			return false;
		String titulo = cod.substring(0, 3); // 0, 1, 2
		// System.out.println("Tit: " + titulo);
		// System.out.println("?: " + cod.substring(3, 4));
		if (!cod.substring(3, 4).equals("-")) // 3
			return false;
		int mes = Integer.parseInt(cod.substring(4, 6)); // 3, 4
		// System.out.println("Mes: " + mes);
		int dia = Integer.parseInt(cod.substring(6, 8)); // 6, 7
		// System.out.println("Dia: " + dia);

		return misFunciones.validarDiaMes(dia, mes);
	}

	public static int buscarFecha(LocalDate fecha) {
		for (int i = 0; i < contRepre; i++) {
			if (representaciones[i].getFecha().equals(fecha)) {
				return i;
			}
		}
		return -1;
	}

	public static int buscarCod(String cod) {
		for (int i = 0; i < contRepre; i++) {
			if (representaciones[i].getCod().equals(cod)) {
				return i;
			}
		}
		return -1;
	}

	public static void ordenarPorFechas() {
		int j, k;
		Representación aux;
		int tam = contRepre;
		for (j = 1; j < tam; j++) {
			for (k = 0; k < tam - j; k++) {
				if (representaciones[k].getFecha().isAfter(representaciones[k + 1].getFecha())) {
					aux = representaciones[k];
					representaciones[k] = representaciones[k + 1];
					representaciones[k + 1] = aux;
				}
			}
		}
	}

	public static void moverRepresentaciones() {
		int pos = 1;
		for (int i = contRepre; i >= pos; i--) {
			representaciones[i] = representaciones[i - 1];
		}
		representaciones[pos] = null;
		contRepre++;
	}

}
