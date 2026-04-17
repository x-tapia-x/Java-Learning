package examen;

import java.util.Comparator;
import java.util.HashMap;

public abstract class Comercial {
	protected String nombre;
	protected int numEmpleado;
	protected double totalVendido;
	protected int unidadesVende;
	protected int ventas;
	HashMap<String, Integer> unidadesVendidas = new HashMap<String, Integer>();

	private static int empleados = 0;

	public Comercial(String nombre) {
		super();
		this.nombre = nombre;
		this.numEmpleado = ++empleados;
		unidadesVendidas.put("A", 0);
		unidadesVendidas.put("B", 0);
		unidadesVendidas.put("C", 0);
	}

	public void vender(int unidades, String marca) {
		unidadesVende += unidades;
		int unids = unidades + unidadesVendidas.get(marca);
		unidadesVendidas.put(marca, unids);
	}

	public abstract void pagar();

	public String getNombre() {
		return nombre;
	}

	public int getNumEmpleado() {
		return numEmpleado;
	}

	public int cantidadVendidaMarca(String marca) {
		return unidadesVendidas.get(marca);
	}

}
