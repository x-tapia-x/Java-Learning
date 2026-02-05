package trimestre_2.Exam_2023_ClasesArrays_Teatro;

import java.time.LocalDate;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class Main_Teatro3 {
	static Scanner sc = new Scanner(System.in).useLocale(Locale.ENGLISH);
	static Representación[] representaciones = new Representación[10];
	// a que se referia con lo de actualizar ???
	static int contRepre;

	public static void main(String[] args) {
		representaciones[contRepre++] = new Representación("Hamlet", LocalDate.of(2026, 5, 4));
		representaciones[contRepre++] = new Representación("100", LocalDate.of(2026, 10, 10));
		representaciones[contRepre++] = new Representación("Escencia", LocalDate.of(2026, 3, 15));
		representaciones[contRepre++] = new Representación("Wicked", LocalDate.of(2026, 7, 7));

		menu();
	}

	public static void menu() {
		Random r = new Random();

		int opt = 0;
		boolean repetir;
		do {
			repetir = false;
			opt = 0;
			System.out.println("Elige una opción");
			System.out.println("1. Dar de alta una representación");
			System.out.println("2. Ordenar las representaciones");
			System.out.println("3. Mostrar la información de todas las representaciones");
			System.out.println("4. Comprar entradas");
			System.out.println("5. Mostrar importe total recaudado");
			System.out.println("6. Salir");
			System.out.print("Opción: ");
			opt = sc.nextInt();

			String titulo, codObra;
			LocalDate fecha;
			int eVIP, eNormal;
			double precioCompra;
			int pos;
			switch (opt) {
			case 1:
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
				break;
			case 2:
				ordenarPorFechas();
				break;
			case 3:
				int totalLibres = 0;
				for (int i = 0; i < contRepre; i++) {
					if (representaciones[i].entradasLibres()) {
						totalLibres++;
						System.out.println(representaciones[i].toString());
					}
				}
				if (totalLibres == 0)
					System.out.println("No hay ninguna Representación Libre");
				break;
			case 4:
				sc.nextLine();
				System.out.print("Código de Obra: ");
				codObra = sc.nextLine();
				codObra = codObra.toUpperCase();
				if (!validarFormatoCodObra(codObra)) {
					System.out.println("Formato de código de obra incorrecto");
				} else {
					try {
						pos = buscarCod(codObra);
						eVIP = r.nextInt(4);
						// le pongo 5 para que haya la probabilidad de que salga 4 y se produzca el
						// >3
						eNormal = r.nextInt(5);
						System.out.println("Entradas Normales: " + eNormal);
						System.out.println("Entradas VIP: " + eVIP);

						if (eVIP <= 3 && eNormal <= 3)
							if (eVIP + eNormal <= 5 && eVIP + eNormal != 0) {
								precioCompra = representaciones[pos].comprarEntradas(eVIP, eNormal);
								if (precioCompra == 0) {
									System.out.println("No se ha podido realizar la compra");
								} else {
									System.out.println("Compra realizada de: " + precioCompra + "€");
									for (int i = 0; i < eNormal; i++) {
										elegirButaca("Normal", pos);
									}
									for (int i = 0; i < eVIP; i++) {
										elegirButaca("VIP", pos);
									}
								}
							} else
								System.out
										.println("No se puede superar las 5 entradas en total, ni tener un total de 0");
						else
							System.out.println("Por categoria no se debe superar las 3 entradas");
					} catch (NoEncontradoException e) {
						System.out.println(e.getMessage());
					}
				}
				break;
			case 5:
				System.out.println("Total Recaudado: " + Representación.getTotalRecaudado());
				break;
			case 6:
				System.out.println("Adios!");
				break;
			default:
				System.out.println("Opción no válida");
				repetir = true;
			}
			System.out.println();
		} while (opt != 6 || repetir);
		System.out.println(" == FIN DEL PROGRAMA == ");
	}

	public static void elegirButaca(String tipo, int pos) {
		String posBut;
		boolean entradaOcupada = false, tipoIncorrecto;
		int[] posButaca = new int[2];
		representaciones[pos].mostrarButacas();
		do {
			do {
				tipoIncorrecto = true;
				System.out.print("Elije una butaca(f-c): ");
				posBut = sc.nextLine();
				if (posBut.substring(1, 2).equals("-")) {
					posButaca[0] = Integer.parseInt(posBut.split("-")[0]);
					posButaca[1] = Integer.parseInt(posBut.split("-")[1]);
					if (tipo.equals("Normal")) {
						if (posButaca[0] < 3) {
							System.out.println("Tipo de entrada no coincide");
						} else {
							tipoIncorrecto = false;
						}
					} else {
						if (tipo.equals("VIP")) {
							if (posButaca[0] >= 3) {
								System.out.println("Tipo de entrada no coincide");
							} else {
								tipoIncorrecto = false;
							}
						}
					}
				} else {
					System.out.println("Butaca incorrecta");
				}
			} while (posButaca[0] >= 8 || posButaca[1] >= 5 || tipoIncorrecto);
			if (!representaciones[pos].elegirButaca(posButaca[0], posButaca[1])) {
				entradaOcupada = true;
			} else {
				System.out.println("Butaca elegida con exito!");
			}
		} while (entradaOcupada);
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
			if (representaciones[i].getFecha().isEqual(fecha)) {
				return i;
			}
		}
		return -1;
	}

	// Hay forma de hacer la anterior funcion y la siguiente en una???
	// Aunque sea con cosas que desconocemos
	public static int buscarCod(String cod) throws NoEncontradoException {
		for (int i = 0; i < contRepre; i++) {
			if (representaciones[i].getCod().equals(cod)) {
				return i;
			}
		}
		throw new NoEncontradoException("Código de obra no encontrado");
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
}
