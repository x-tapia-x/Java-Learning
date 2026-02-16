package Practica_15.Colec_Ejer_02_Cargamentos;

import java.util.Objects;

public class Cargamento {

	private String nombreFruta, procedencia;
	private int kilos; // seria mejor un double, no?
	private double precioCosteKilo, precioVentaKilo;

	private static double beneficio = 0;

	public static double getBeneficio() {
		return beneficio;
	}

	public Cargamento() {
	};

	public Cargamento(String nombreFruta, String procedencia) {
		this.nombreFruta = nombreFruta;
		this.procedencia = procedencia;
	};

	public Cargamento(String nombreFruta, String procedencia, int kilos, double precioCosteKilo,
			double precioVentaKilo) {
		this.nombreFruta = nombreFruta;
		this.procedencia = procedencia;
		this.kilos = kilos;
		this.precioCosteKilo = precioCosteKilo;
		this.precioVentaKilo = precioVentaKilo;
		// deberia comprobar aqui que el coste no sea mayor que el de venta???

	}

	public void mostrarFruta() {
		System.out.println(" --> " + nombreFruta);
		System.out.println("Procedencia: " + procedencia);
		System.out.println("Kilos: " + kilos);
		System.out.println("Coste: " + precioCosteKilo + "€");
		System.out.println("Venta: " + precioVentaKilo + "€");
	}

	public boolean rebajar(double imp) {

		if (precioVentaKilo - imp < precioCosteKilo) {
			return false;
		}
		precioVentaKilo -= imp;
		return true;
	}

	public double vender(int cantidadKilos) {
		double precio = 0;
		if (kilos >= cantidadKilos) {
			kilos -= cantidadKilos;
			precio = cantidadKilos * precioVentaKilo;
			beneficio += cantidadKilos * (precioVentaKilo - precioCosteKilo);
			return precio;
		}
		return 0;

	}

	public boolean equalsProcedencia(Cargamento f2) {
		if (this.procedencia.equalsIgnoreCase(f2.procedencia))
			return true;
		return false;
	}

	public String getNombreFruta() {
		return nombreFruta;
	}

	public String getProcedencia() {
		return procedencia;
	}

	@Override
	public String toString() {
		return "Cargamento [nombreFruta=" + nombreFruta + ", procedencia=" + procedencia + ", kilos=" + kilos
				+ ", precioCosteKilo=" + precioCosteKilo + ", precioVentaKilo=" + precioVentaKilo + "]";
	}

	public int getKilos() {
		return kilos;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Cargamento other = (Cargamento) obj;
		return Objects.equals(nombreFruta, other.nombreFruta) && Objects.equals(procedencia, other.procedencia);
	}

}
