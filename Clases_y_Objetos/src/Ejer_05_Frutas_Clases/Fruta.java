package Ejer_05_Frutas_Clases;

public class Fruta {
	private String nombreFruta, procedencia;
	private int kilos; // seria mejor un double, no?
	private double precioCosteKilo, precioVentaKilo;

	private static double beneficio = 0;

	public static double getBeneficio() {
		return beneficio;
	}

	public Fruta(String nombreFruta, String procedencia, int kilos, double precioCosteKilo, double precioVentaKilo) {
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

	public double vender(int cantidadKilos) throws ventaException {
		double precio = 0;
		if (kilos >= cantidadKilos) {
			kilos -= cantidadKilos;
			precio = cantidadKilos * precioVentaKilo;
			beneficio += cantidadKilos * (precioVentaKilo - precioCosteKilo);
			return precio;
		}
		throw new ventaException("Error, insuficiente " + nombreFruta);

	}

	public boolean equalsProcedencia(Fruta f2) {
		if (this.procedencia.equalsIgnoreCase(f2.procedencia))
			return true;
		return false;
	}

	public String getNombreFruta() {
		return nombreFruta;
	}

}
