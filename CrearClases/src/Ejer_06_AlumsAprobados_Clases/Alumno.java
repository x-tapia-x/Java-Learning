package Ejer_06_AlumsAprobados_Clases;

public class Alumno {

	private String matricula;

	private int[] notas = new int[3];
	private int media;

	private static int alumnosAprobados = 0;

	public Alumno() {
	}

	public Alumno(String m, int[] n) {
		matricula = m;
		notas = n;
		media = 0;
		for (int i = 0; i < n.length; i++) {
			media += n[i];
		}
		media = media / n.length;

		if (media >= 5) {
			alumnosAprobados++;
		}

	}

	public void mostrarAlumnoNotas() {
		System.out.println("Matricula: " + matricula);
		for (int i = 0; i < notas.length; i++) {
			System.out.println((i + 1) + ". Nota: " + notas[i]);
		}
		System.out.println(" Media: " + media);
	}

	public String getMatricula() {
		return matricula;
	}

	public int getMedia() {
		return media;
	}

	public static int getAlumnosAprobados() {
		return alumnosAprobados;
	}

}
