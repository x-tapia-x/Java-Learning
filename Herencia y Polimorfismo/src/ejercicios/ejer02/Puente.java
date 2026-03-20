package ejercicios.ejer02;

public class Puente extends Alumno {
	private String cursoProcedencia;

	public Puente(String nombre, String apellido, String curso, double importeMatricula, String cursoProcedencia) {
		super(nombre, apellido, curso, importeMatricula);
		this.cursoProcedencia = cursoProcedencia;
	}

	@Override
	public String toString() {
		return "Puente [nombre=" + nombre + ", apellido=" + apellido + ", curso=" + curso + ", importeMatricula="
				+ importeMatricula + ", cursoProcedencia=" + cursoProcedencia + "]";
	}

}
