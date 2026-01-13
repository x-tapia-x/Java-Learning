package Ejer_01_Satelite_Clases;

public class Satelite {

	private double distancia;
	private int meridiano, paralelo;

	public Satelite() {
	}

	public Satelite(int m, int p) {
		meridiano = m;
		paralelo = p;
	}

	public Satelite(int m, int p, int d) {
		meridiano = m;
		paralelo = p;
		distancia = d;
	}

	public boolean estaOrbita() {
		return distancia > 0;
	}

	public void setDistancia(double d) {
		// no se suele usar, no se recomienda
		distancia = d;
	}

	public void setMeridiano(int m) {
		meridiano = m;
	}

	public void setParalelo(int p) {
		paralelo = p;
	}

	@Override
	public String toString() {
		return "Satelite [distancia=" + distancia + ", meridiano=" + meridiano + ", paralelo=" + paralelo + "]";
	}

}
