package Ejer_03_Alumnos_Clases;

import java.util.Scanner;

public class Clases_Ejer_03_Alumnos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		Alumno[] alumnos = new Alumno[3];
		String matricula;
		int nota;

		for (int i = 0; i < alumnos.length; i++) {
			System.out.print("Matricula: ");
			matricula = sc.nextLine();
			int[] notas = new int[3]; // noté que se hacía el paso por referencia con el array, así que tomé la
										// decision de crear un array para cara alumno
			for (int n = 0; n < notas.length; n++) {
				do {
					System.out.print((n + 1) + ". Nota: ");
					nota = sc.nextInt();
					if (nota < 0 || nota > 10) {
						System.out.println("Nota no válida");
					}
				} while (nota < 0 || nota > 10);
				notas[n] = nota;
			}
			sc.nextLine();
			alumnos[i] = new Alumno(matricula, notas);

			alumnos[i].mostrarAlumnoNotas();

		}

		/*
		 * int aux[]; for (int j = 1; j < alumnos.length; j++) { for (int k = 0; k <
		 * alumnos.length - j; k++) if (alumnos[k].getMedia() > alumnos[k +
		 * 1].getMedia()) { aux = alumnos[k]; alumnos[k] = alumnos[k + 1]; alumnos[k +
		 * 1] = ; } }
		 * 
		 * for (int j = 0; j < notas.length; j++) { alumnos[j].mostrarAlumnoNotas(); }
		 */

		System.out.println(" ==== ");
		for (int i = 0; i < alumnos.length; i++) {
			alumnos[i].mostrarAlumnoNotas();
		}

		burbujaClase(alumnos);
		System.out.println(" ==== ");
		for (int i = 0; i < alumnos.length; i++) {
			alumnos[i].mostrarAlumnoNotas();
		}
	}

	public static void burbujaClase(Alumno[] arrayClase) {
		int j, k;
		Alumno aux;
		int tam = arrayClase.length;
		for (j = 1; j < tam; j++) {
			// Doy tantas vueltas como elementos tenga mi array menos 1
			for (k = 0; k < tam - j; k++) {
				// En cada vuelta llevo el elemento mayor al final del array.
				if (arrayClase[k].getMedia() > arrayClase[k + 1].getMedia()) {
					// Si un elemento es mayor que el siguiente, los intercambio
					aux = arrayClase[k];
					arrayClase[k] = arrayClase[k + 1];
					arrayClase[k + 1] = aux;
				}
			}
		}

	}
}
