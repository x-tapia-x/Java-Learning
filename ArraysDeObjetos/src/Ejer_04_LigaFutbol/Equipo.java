package Ejer_04_LigaFutbol;

public class Equipo {
	private String nombre;
	private int victorias, derrotas, partidos;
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
		} else {
			if (goles1 < goles2) {
				eq2.victorias++;
				eq2.puntos += 3;
				this.derrotas++;
			} else {
				this.empates++;
				eq2.empates++;
				this.puntos++;
				eq2.puntos++;
			}
		}

		this.partidos++;
		eq2.partidos++;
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
