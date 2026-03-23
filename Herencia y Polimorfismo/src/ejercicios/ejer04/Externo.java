package ejercicios.ejer04;

public class Externo extends Empleado {
	private String empresaProcede;

	public Externo(String nombre, String dni, String direccion, int telef, String empresaProcede) {
		super(nombre, dni, direccion, telef);
		this.empresaProcede = empresaProcede;
	}

	@Override
	public String toString() {
		return "Externo [getNombre()=" + getNombre() + ", getDni()=" + getDni() + ", getDireccion()=" + getDireccion()
				+ ", getTelef()=" + getTelef() + ", getEmpleId()=" + getEmpleId() + ", toString()=" + super.toString()
				+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", empresaProcede=" + empresaProcede
				+ "]";
	}

}
