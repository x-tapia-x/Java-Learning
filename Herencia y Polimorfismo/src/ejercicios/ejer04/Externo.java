package ejercicios.ejer04;

public class Externo extends Empleado {
	private String empresaProcede;
	private static int externos;

	public Externo(String nombre, String dni, String direccion, int telef, String empresaProcede) {
		super(nombre, dni, direccion, telef);
		this.precioHora = 22;
		this.empresaProcede = empresaProcede;
	}
	
	public static int getExternos() {
		return externos;
	}

	@Override
	public String toString() {
		return "Externo [nombre=" + nombre + ", dni=" + dni + ", direccion=" + direccion + ", telef=" + telef
				+ ", empleId=" + empleId + ", horas=" + horas + ", salario=" + salario + ", beneficio=" + beneficio
				+ ", precioHora=" + precioHora + ", empresaProcede=" + empresaProcede + "]";
	}

}
