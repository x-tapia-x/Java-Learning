package Clases_Ejer_03_Alumnos;

public class Alumno {

	private String matricula;

	private int[] notas = new int[3];

	public Alumno() {
	}

	public Alumno(String m, int[] n) {
		matricula = m;
		notas = n;
	}

	public void mostrarAlumnoNotas() {
		System.out.println("Matricula: " + matricula);
		for (int i = 0; i < notas.length; i++) {
			System.out.println((i + 1) + ". Nota: " + notas[i]);
		}
	}

	public String getMatricula() {
		return matricula;
	}

}
