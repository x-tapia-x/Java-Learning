package ejercicios.ejer04;

public class Propio extends Empleado {
	private double acordado;
	private static int propios;

	public Propio(String nombre, String dni, String direccion, int telef, double acordado) {
		super(nombre, dni, direccion, telef);
		this.precioHora = 16;
		this.acordado = acordado;
	}

	public static int getPropios() {
		return propios;
	}

	public static void setPropios(int propios) {
		Propio.propios = propios;
	}



	@Override
	public String toString() {
		return "Propio [acordado=" + acordado + ", nombre=" + nombre + ", dni=" + dni + ", direccion=" + direccion
				+ ", telef=" + telef + ", empleId=" + empleId + ", horas=" + horas + ", salario=" + salario
				+ ", beneficio=" + beneficio + ", precioHora=" + precioHora + "]";
	}

}
