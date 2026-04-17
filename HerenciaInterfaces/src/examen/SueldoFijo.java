package examen;

public class SueldoFijo extends Comercial {
	public static double importeFijo;

	public SueldoFijo(String nombre) {
		super(nombre);
	}

	public void pagar() {
		totalVendido += importeFijo + (5 * ventas);
	}

	public static void establecerImporteFijo(double importeFijo) {
		SueldoFijo.importeFijo = importeFijo;
	}

	@Override
	public String toString() {
		return "SueldoFijo [nombre=" + nombre + ", numEmpleado=" + numEmpleado + ", totalVendido=" + totalVendido
				+ ", unidadesVende=" + unidadesVende + ", unidadesVendidas=" + unidadesVendidas + "]";
	}

}
