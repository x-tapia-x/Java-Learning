package Ejer_06_AlumsAprobados_Clases;

import java.util.Scanner;

import Ejer_03_Alumnos_Clases.Alumno;

public class Ejer_04_AlumsAprobados {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		Alumno alum1 = new Alumno();

		Alumno[] alumnos = new Alumno[3];
		String matricula;
		int nota;

		for (int i = 0; i < alumnos.length; i++) {
			System.out.print("Matricula: ");
			matricula = sc.nextLine();
			int[] notas = new int[3];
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

		System.out.println(" ==== ");
		for (int i = 0; i < alumnos.length; i++) {
			alumnos[i].mostrarAlumnoNotas();
		}

		burbujaClase(alumnos);
		System.out.println(" ==== ");
		for (int i = 0; i < alumnos.length; i++) {
			alumnos[i].mostrarAlumnoNotas();
		}

		System.out.println("Alumos Aprobados: ");// +Alumno.ge);
	}

	public static void burbujaClase(Alumno[] arrayClase) {
		int j, k;
		Alumno aux;
		int tam = arrayClase.length;
		for (j = 1; j < tam; j++) {
			for (k = 0; k < tam - j; k++) {
				if (arrayClase[k].getMedia() > arrayClase[k + 1].getMedia()) {
					aux = arrayClase[k];
					arrayClase[k] = arrayClase[k + 1];
					arrayClase[k + 1] = aux;
				}
			}
		}

	}
}
