package desafios;

import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class D01_PiedraPapelTijera {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.ENGLISH);

		int ordenador, opcion;

		System.out.println("---- OPCIONES ----");
		System.out.println(" 1) Piedra");
		System.out.println(" 2) Papel");
		System.out.println(" 3) Tijera");
		System.out.println(" 4) Lagarto");
		System.out.println(" 5) Spock");
		System.out.print("Opcion elegida: ");
		opcion = sc.nextInt();

		Random r = new Random();
		ordenador = r.nextInt(5) + 1;

		int opt;
		for (int i = 1; i <= 2; i++) {
			if (i == 1) {
				System.out.print(" - Tú: ");
				opt = opcion;
			} else {
				System.out.print(" - Ordenador: ");
				opt = ordenador;
			}
			switch (opt) {
			case 1:
				System.out.println("Piedra");
				break;
			case 2:
				System.out.println("Papel");
				break;
			case 3:
				System.out.println("Tijera");
				break;
			case 4:
				System.out.println("Lagarto");
				break;
			case 5:
				System.out.println("Spock");
				break;
			default:
				System.out.println("Opcion no válida");
				System.exit(0);
				break;
			}
		}

		if (ordenador == opcion) {
			System.out.println("Empate!");
		} else {
			if (opcion == 1 || ordenador == 1) {
				if (opcion == 2 || ordenador == 2) {
					System.out.println("El papel cubre a la Piedra");
					if (opcion == 1) {
						System.out.println("Gana el Ordenador");
					} else {
						System.out.println("Ganas tú");
					}
				} else {
					if (opcion == 3 || ordenador == 3) {
						System.out.println("La piedra aplasta las Tijeras");
						if (opcion == 1) {
							System.out.println("Ganas tú");
						} else {
							System.out.println("Gana el ordenador");
						}
					} else {
						if (opcion == 4 || ordenador == 4) {
							System.out.println("La piedra aplasta al Lagarto");
							if (opcion == 1) {
								System.out.println("Ganas tú");
							} else {
								System.out.println("Gana el ordenador");
							}
						} else {
							if (opcion == 5 || ordenador == 5) {
								System.out.println("El Spock vaporiza la Piedra");
								if (opcion == 1) {
									System.out.println("Gana el Ordenador");
								} else {
									System.out.println("Ganas tú");
								}
							}
						}
					}
				}
			} else {
				if (opcion == 2 || ordenador == 2) {
					if (opcion == 3 || ordenador == 3) {
						System.out.println("Las tijeras cortan el Papel");
						if (opcion == 2) {
							System.out.println("Gana el Ordenador");
						} else {
							System.out.println("Ganas tú");
						}
					} else {
						if (opcion == 4 || ordenador == 4) {
							System.out.println("El Lagarto se come al papel");
							if (opcion == 2) {
								System.out.println("Gana el Ordenador");
							} else {
								System.out.println("Ganas tú");
							}
						} else {
							if (opcion == 5 || ordenador == 5) {
								System.out.println("El papel refuta a Spock");
								if (opcion == 2) {
									System.out.println("Ganas tú");
								} else {
									System.out.println("Ganas el ordenador");
								}
							}
						}
					}
				} else {
					if (opcion == 3 || ordenador == 3) {
						if (opcion == 4 || ordenador == 2) {
							System.out.println("Las tijeras decapitan al Lagarto");
							if (opcion == 3) {
								System.out.println("Ganas tú");
							} else {
								System.out.println("Ganas el ordenador");
							}
						} else {
							if (opcion == 5 || ordenador == 5) {
								System.out.println("El Spock destroza las Tijeras");
								if (opcion == 3) {
									System.out.println("Gana el Ordenador");
								} else {
									System.out.println("Ganas tú");
								}
							}
						}
					} else {
						if (opcion == 4 || ordenador == 4) {
							if (opcion == 5 || ordenador == 5) {
								System.out.println("El Lagarto envenena a Spock");
								if (opcion == 4) {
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