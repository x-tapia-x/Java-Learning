/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package EjemplosCoche;

import java.util.*;

public class EjemClases2 {

	/**
	 * @param args the command line arguments
	 */
	public static void main(String[] args) {
		// TODO code application logic here
		int op, c, v;
		Scanner sc = new Scanner(System.in);
		Coche miCoche1, miCoche2;
		miCoche1 = new Coche("1234AAA");
		miCoche2 = new Coche("4444ZZZ");

		do {
			System.out.println("1. Acelerar");
			System.out.println("2. Frenar");
			System.out.println("3. Salir");
			System.out.println("Anota opcion:");
			op = sc.nextInt();
			switch (op) {
			case 1:
				System.out.println("Aumentar velocidad:");
				v = sc.nextInt();

				do {
					System.out.println("Coche 1 ó 2?");
					c = sc.nextInt();
				} while (c != 1 && c != 2);

				if (c == 1) {
					System.out.println(miCoche1.getMatricula());
					miCoche1.acelerar(v);
				} else {
					System.out.println(miCoche2.getMatricula());
					miCoche2.acelerar(v);
				}
				break;
			case 2:
				System.out.println("Disminuir velocidad:");
				v = sc.nextInt();

				do {
					System.out.println("Coche 1 ó 2?");
					c = sc.nextInt();
				} while (c != 1 && c != 2);

				if (c == 1) {
					System.out.println(miCoche1.getMatricula());
					if (miCoche1.frenar(v) == false) {
						System.out.println("No puede tener velocidad menor que 0");
					} else {
						System.out.println("Velocidad aumentada");
					}					
				} else {
					System.out.println(miCoche1.getMatricula());
					if (miCoche2.frenar(v) == false) {
						System.out.println("No puede tener velocidad menor que 0");
					} else {
						System.out.println("Velocidad aumentada");
					}					
				}
				break;
			case 3:
				System.out.println(miCoche1.toString());
				System.out.println(miCoche2.toString());
				break;
			default:
				System.out.println("Opción incorrecta");
			}
		} while (op != 3);

	}

}
