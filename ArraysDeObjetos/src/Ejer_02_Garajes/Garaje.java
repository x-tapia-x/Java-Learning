package Ejer_02_Garajes;

public class Garaje {
	int numId, m2, planta;
	double precioAlq = 18;
	boolean alquilado;

	static double gananciaTotal;
	private static int garajes;

	public Garaje() {
	}

	public Garaje(int m2, int planta) {

		garajes++;
		this.numId = garajes;

		this.m2 = m2;
		this.planta = planta;

		this.precioAlq += precioPorPlanta(planta);
		this.precioAlq += precioPorM2(m2);

	}

	public boolean alquilar() {
		if (alquilado) {
			return false;
		}
		gananciaTotal += precioAlq;
		alquilado = true;
		return true;
	}

	private double precioPorPlanta(int planta) {
		if (planta == 1)
			return 3;

		if (planta == 2)
			return 1.5;
		// cuidado ES CUANDO SON <0 o >2? o ambas?
		return 1;
	}

	private double precioPorM2(int m2) {
		if (m2 > 4)
			// mas de 4
			return 1.5;
		else
			// menos o igual a 3
			return -1;
	}

	public int getNumId() {
		return numId;
	}

	public double getPrecioAlq() {
		return precioAlq;
	}

	public boolean subirPrecioAlq(int porciento) {
		if (alquilado)
			return false;
		precioAlq += precioAlq * porciento / 100;
		return true;
	}

	public boolean estaAlquilado() {
		return alquilado;
	}

	public void mostrarInfoGaraje() {
		System.out.println(" --- Garaje Nº" + numId + " ---");
		System.out.println("m2: " + m2);
		System.out.println("planta: " + planta);
		System.out.println("Precio Alquiler: " + precioAlq);
	}

	public static double getGananciaTotal() {
		return gananciaTotal;
	}

}
