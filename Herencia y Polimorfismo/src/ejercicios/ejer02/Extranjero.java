package ejercicios.ejer02;

public class Extranjero extends Alumno {
	private String paisOrigen;
	private static double tasas;

	public Extranjero(String nombre, String apellido, String curso, double importeMatricula, String paisOrigen) {
		super(nombre, apellido, curso, importeMatricula + (importeMatricula * tasas));
		this.paisOrigen = paisOrigen;
	}

	@Override
	public String toString() {
		return "Extranjero [nombre=" + nombre + ", apellido=" + apellido + ", curso=" + curso + ", importeMatricula="
				+ importeMatricula + ", paisOrigen=" + paisOrigen + "]";
	}

}
