package trimestre_2.controlFicheros;

public class Propietario {
	String nombre, apellido, DNI;

	public Propietario() {
	}

	public Propietario(String nombre, String apellido, String DNI) {
		this.nombre = nombre;
		this.apellido = apellido;
		this.DNI = DNI;
	}

	public Propietario(String[] datos) {
		this.nombre = datos[2];
		this.apellido = datos[1];
		this.DNI = datos[0];
	}

	public String getDNI() {
		return DNI;
	}

	public String nombreApellido() {
		return nombre + "," + apellido;
	}

	@Override
	public String toString() {
		return "Propietario [nombre=" + nombre + ", apellido=" + apellido + ", DNI=" + DNI + "]";
	}

}
