package Practica_15.Colec_Ejer_03_UsuariosCine_v2;

public class Cine {
	private int entrDisp;

	public Cine() {
	}

	public Cine(int entrDisp) {
		this.entrDisp = entrDisp;
	}

	public int comprarEntradas(int entradas) {
		if (entrDisp - entradas >= 0) {
			entrDisp -= entradas;
			return entrDisp;
		}
		return -1;
	}

	public int getEntrDisp() {
		return entrDisp;
	}

	
	@Override
	public String toString() {
		return "Cine [entrDisp=" + entrDisp + "]";
	}

}
