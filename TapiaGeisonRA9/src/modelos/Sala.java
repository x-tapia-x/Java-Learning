package modelos;

public class Sala {
	private String pelicula;
	private int aforo, sala, plazasOcupadas, plazasDisponibles;

	public Sala(String pelicula, int aforo, int sala, int plazasOcupadas) {
		this.pelicula = pelicula;
		this.aforo = aforo;
		this.sala = sala;
		this.plazasOcupadas = plazasOcupadas;
	}

	public Sala(String pelicula, int aforo, int sala, int plazasOcupadas, int plazasDisponibles) {
		this.pelicula = pelicula;
		this.aforo = aforo;
		this.sala = sala;
		this.plazasOcupadas = plazasOcupadas;
		this.plazasDisponibles = plazasDisponibles;
	}

	public String getPelicula() {
		return pelicula;
	}

	public int getAforo() {
		return aforo;
	}

	public int getSala() {
		return sala;
	}

	public int getPlazasOcupadas() {
		return plazasOcupadas;
	}

	public int getPlazasDisponibles() {
		return plazasDisponibles;
	}

	@Override
	public String toString() {
		return "Sala [pelicula=" + pelicula + ", aforo=" + aforo + ", sala=" + sala + ", plazasOcupadas="
				+ plazasOcupadas + ", plazasDisponibles=" + plazasDisponibles + "]";
	}

}
