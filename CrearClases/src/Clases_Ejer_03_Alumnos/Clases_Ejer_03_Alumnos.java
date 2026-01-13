package Clases_Ejer_03_Alumnos;

import java.util.Scanner;

public class Clases_Ejer_03_Alumnos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		Alumno[] alumnos = new Alumno[3];
		String matricula;
		int nota;
		int[] notas = new int[3];

		for (int i = 0; i < alumnos.length; i++) {
			System.out.print("Matricula: ");
			matricula = sc.nextLine();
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

		int aux[];
		for (int j = 1; j < alumnos.length; j++) {
			for (int k = 0; k < alumnos.length - j; k++)
				if (alumnos[k].getMedia() > alumnos[k + 1].getMedia()) {
					aux = alumnos[k];
					alumnos[k] = alumnos[k + 1];
					alumnos[k + 1] = ;
				}
		}
		
		for (int j = 0; j < notas.length; j++) {
			alumnos[j].mostrarAlumnoNotas();
		}
	}

}
