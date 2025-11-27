package desafios;

import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class D01_PiedraPapelTijera_B {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		char opcion, opcionOrdenador = ' ';
		int ordenador;

		System.out.println("---- OPCIONES ----");
		System.out.println(" a) Piedra");
		System.out.println(" b) Papel");
		System.out.println(" c) Tijera");
		System.out.println(" d) Lagarto");
		System.out.println(" e) Spock");
		System.out.print("Opcion elegida: ");
		opcion = sc.nextLine().charAt(0);

		switch (opcion) {
		case 'a':
		case 'A':
			opcion = 'a';
			System.out.println(" - Tú: Piedra");
			break;
		case 'b':
		case 'B':
			opcion = 'b';
			System.out.println(" - Tú: Papel");
			break;
		case 'c':
		case 'C':
			opcion = 'c';
			System.out.println(" - Tú: Tijera");
			break;
		case 'd':
		case 'D':
			opcion = 'd';
			System.out.println(" - Tú: Lagarto");
			break;
		case 'e':
		case 'E':
			opcion = 'e';
			System.out.println(" - Tú: Spock");
			break;
		default:
			System.out.println("Opcion no válida");
			break;
		}

		Random r = new Random();
		ordenador = r.nextInt(5) + 1;

		switch (ordenador) {
		case 1:
			opcionOrdenador = 'a';
			System.out.println(" - Ordenador: Piedra");
			break;
		case 2:
			opcionOrdenador = 'b';
			System.out.println(" - Ordenador: Papel");
			break;
		case 3:
			opcionOrdenador = 'c';
			System.out.println(" - Ordenador: Tijera");
			break;
		case 4:
			opcionOrdenador = 'd';
			System.out.println(" - Ordenador: Lagarto");
			break;
		case 5:
			opcionOrdenador = 'e';
			System.out.println(" - Ordenador: Spock");
			break;
		default:
			System.out.println("Opcion no válida");
			break;
		}

		if (opcionOrdenador == opcion) {
			System.out.println("Empate!");
		} else {
			if (opcion == 'a' || opcionOrdenador == 'a') {
				if (opcion == 'b' || opcionOrdenador == 'b') {
					System.out.println("El papel cubre a la Piedra");
					if (opcion == 'a') {
						System.out.println("Gana el Ordenador");
					} else {
						System.out.println("Ganas tú");
					}
				} else {
					if (opcion == 'c' || opcionOrdenador == 'c') {
						System.out.println("La piedra aplasta las Tijeras");
						if (opcion == 'a') {
							System.out.println("Ganas tú");
						} else {
							System.out.println("Gana el ordenador");
						}
					} else {
						if (opcion == 'd' || opcionOrdenador == 'd') {
							System.out.println("La piedra aplasta al Lagarto");
							if (opcion == 'a') {
								System.out.println("Ganas tú");
							} else {
								System.out.println("Gana el ordenador");
							}
						} else {
							if (opcion == 'e' || opcionOrdenador == 'e') {
								System.out.println("El Spock vaporiza la Piedra");
								if (opcion == 'a') {
									System.out.println("Gana el Ordenador");
								} else {
									System.out.println("Ganas tú");
								}
							}
						}
					}
				}
			} else {
				if (opcion == 'b' || opcionOrdenador == 'b') {
					if (opcion == 'c' || opcionOrdenador == 'c') {
						System.out.println("Las tijeras cortan el Papel");
						if (opcion == 'b') {
							System.out.println("Gana el Ordenador");
						} else {
							System.out.println("Ganas tú");
						}
					} else {
						if (opcion == 'd' || opcionOrdenador == 'd') {
							System.out.println("El Lagarto se come al papel");
							if (opcion == 'b') {
								System.out.println("Gana el Ordenador");
							} else {
								System.out.println("Ganas tú");
							}
						} else {
							if (opcion == 'e' || opcionOrdenador == 'e') {
								System.out.println("El papel refuta a Spock");
								if (opcion == 'b') {
									System.out.println("Ganas tú");
								} else {
									System.out.println("Ganas el ordenador");
								}
							}
						}
					}
				} else {
					if (opcion == 'c' || opcionOrdenador == 'c') {
						if (opcion == 'd' || opcionOrdenador == 'b') {
							System.out.println("Las tijeras decapitan al Lagarto");
							if (opcion == 'c') {
								System.out.println("Ganas tú");
							} else {
								System.out.println("Ganas el ordenador");
							}
						} else {
							if (opcion == 'e' || opcionOrdenador == 'e') {
								System.out.println("El Spock destroza las Tijeras");
								if (opcion == 'c') {
									System.out.println("Gana el Ordenador");
								} else {
									System.out.println("Ganas tú");
								}
							}
						}
					} else {
						if (opcion == 'd' || opcionOrdenador == 'd') {
							if (opcion == 'e' || opcionOrdenador == 'e') {
								System.out.println("El Lagarto envenena a Spock");
								if (opcion == 'd') {
									System.out.println("Ganas tú");
								} else {
									System.out.println("Gana el ordenador");
								}
							}
						}
					}
				}
			}
		}
		sc.close();
	}

}
