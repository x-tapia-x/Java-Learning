package ejercicios.ejer04;

public class Propio extends Empleado {
	private double acordado;

	public Propio(String nombre, String dni, String direccion, int telef, double acordado) {
		super(nombre, dni, direccion, telef);
		this.precioHora = 16;
		this.acordado = acordado;
	}

	@Override
	public String toString() {
		return "Propio [acordado=" + acordado + ", nombre=" + nombre + ", dni=" + dni + ", direccion=" + direccion
				+ ", telef=" + telef + ", empleId=" + empleId + ", horas=" + horas + ", salario=" + salario
				+ ", beneficio=" + beneficio + ", precioHora=" + precioHora + "]";
	}

	
}
