package examen;

public class Comisión extends Comercial {
	public static final double xVenta = 10;

	public Comisión(String nombre) {
		super(nombre);
	}

	public void pagar() {
		totalVendido += (unidadesVende * xVenta) + ((unidadesVende / 5) * 20);
	}

	@Override
	public String toString() {
		return "Comisión [nombre=" + nombre + ", numEmpleado=" + numEmpleado + ", totalVendido=" + totalVendido
				+ ", unidadesVende=" + unidadesVende + ", unidadesVendidas=" + unidadesVendidas + "]";
	}

}
