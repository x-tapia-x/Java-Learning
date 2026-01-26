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
		
		
		eq2.golesFavor += goles1;
		eq2.golesContra += goles2;
		
	}

	public String getNombre() {
		return nombre;
	}

}
