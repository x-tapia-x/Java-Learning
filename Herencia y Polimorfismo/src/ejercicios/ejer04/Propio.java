package ejercicios.ejer04;

public class Propio extends Empleado {
	
	public Propio(String nombre, String dni, String direccion, int telef) {
		super(nombre, dni, direccion, telef);
	}

	@Override
	public String toString() {
		return "Propio [getNombre()=" + getNombre() + ", getDni()=" + getDni() + ", getDireccion()=" + getDireccion()
				+ ", getTelef()=" + getTelef() + ", getEmpleId()=" + getEmpleId() + ", toString()=" + super.toString()
				+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + "]";
	}


}
