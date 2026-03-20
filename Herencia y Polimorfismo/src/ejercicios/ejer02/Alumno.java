package ejercicios.ejer02;

public class Alumno {
	// nombre, apellidos, curso, e importe de la matricula.
	protected String nombre, apellido, curso;
	protected double importeMatricula;

	public Alumno(String nombre, String apellido, String curso, double importeMatricula) {
		this.nombre = nombre;
		this.apellido = apellido;
		this.curso = curso;
		this.importeMatricula = importeMatricula;
	}

	@Override
	public String toString() {
		return "Alumno [nombre=" + nombre + ", apellido=" + apellido + ", curso=" + curso + ", importeMatricula="
				+ importeMatricula + "]";
	}

}
