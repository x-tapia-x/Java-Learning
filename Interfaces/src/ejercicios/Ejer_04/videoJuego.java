package ejercicios.Ejer_04;

public class videoJuego implements Prestable {

	private String titulo, genero, compañía;
	private int horasEstimadas = 10;
	private boolean prestado;
	private static double recaudado;

	public videoJuego(String titulo, String genero, String compañía, int horasEstimadas) {
		this.titulo = titulo;
		this.genero = genero;
		this.compañía = compañía;
		this.horasEstimadas = horasEstimadas;
	}

	public videoJuego(String titulo, String genero, String compañía) {
		this.titulo = titulo;
		this.genero = genero;
		this.compañía = compañía;
	}

	public String getTitulo() {
		return titulo;
	}

	public String getGenero() {
		return genero;
	}

	public int getHorasEstimadas() {
		return horasEstimadas;
	}

	@Override
	public boolean prestar() {
		if (prestado == false) {
			prestado = true;
			recaudado += 0.5 * horasEstimadas;
			return true;
		}
		return false;
	}

	@Override
	public boolean devolver() {
		if (prestado == true) {
			prestado = false;
			return true;
		}
		return false;
	}

	public static double getRecaudado() {
		return recaudado;
	}

	@Override
	public boolean isEntregado() {
		return prestado;
	}

	@Override
	public String toString() {
		return "videoJuego [titulo=" + titulo + ", genero=" + genero + ", compañía=" + compañía + ", horasEstimadas="
				+ horasEstimadas + ", prestado=" + prestado + "]";
	}

}
