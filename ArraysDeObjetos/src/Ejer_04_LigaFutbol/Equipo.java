package Ejer_04_LigaFutbol;

public class Equipo {
	private String nombre;
	private int victorias, derrotas;
	private int empates, golesFavor, golesContra;
	private int puntos;

	public Equipo() {
	}

	public Equipo(String nombre) {
		this.nombre = nombre;
	}

	public void anotarPartido(Equipo eq2, int goles1, int goles2) {
		this.golesFavor += goles1;
		this.golesContra += goles2;

		eq2.golesFavor += goles2;
		eq2.golesContra += goles1;

		if (goles1 > goles2) {
			this.victorias++;
			this.puntos += 3;
			eq2.derrotas++;
			eq2.puntos += 0;
		} else {
			if (goles1 < goles2) {
				eq2.victorias++;
				this.puntos += 3;
				this.derrotas++;
				this.puntos += 0;
			} else {
				this.empates++;
				eq2.empates++;
			}
		}

	}

	public int getPuntos() {
		return puntos;
	}
	
	public String getNombre() {
		return nombre;
	}

	@Override
	public String toString() {
		return "Equipo [nombre=" + nombre + ", victorias=" + victorias + ", derrotas=" + derrotas + ", empates="
				+ empates + ", golesFavor=" + golesFavor + ", golesContra=" + golesContra + ", puntos=" + puntos + "]";
	}
	
}
