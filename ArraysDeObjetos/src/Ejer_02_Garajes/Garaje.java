package Ejer_02_Garajes;

public class Garaje {
	int numId, m2, planta;
	double precioAlq = 18;

	public Garaje() {
	}

	public Garaje(int numId, int m2, int planta) {
		this.numId = numId;
		this.m2 = m2;
		this.planta = planta;

		this.precioAlq += precioPorPlanta(planta);
		this.precioAlq += precioPorM2(m2);

	}

	private double precioPorPlanta(int planta) {
		if (planta == 1)
			return 3;

		if (planta == 2)
			return 1.5;
		// cuidado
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

}
