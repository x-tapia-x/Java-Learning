package ejercicios.Ejer_04;

public class Serie implements Prestable {

	private String titulo, genero;
	private int temporadas = 3;
	private boolean prestado = false;
	private static double recaudado;

	public Serie(String titulo, String genero, int temporadas) {
		this.titulo = titulo;
		this.genero = genero;
		this.temporadas = temporadas;
	}

	public Serie(String titulo, String genero) {
		this.titulo = titulo;
		this.genero = genero;
	}

	public String getTitulo() {
		return titulo;
	}

	public String getGenero() {
		return genero;
	}

	public int getTemporadas() {
		return temporadas;
	}

	@Override
	public boolean prestar() {
		if (prestado == false) {
			prestado = true;
			recaudado += 2 * temporadas;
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

	@Override
	public boolean isEntregado() {
		return prestado;
	}

	public static double getRecaudado() {
		return recaudado;
	}

	@Override
	public String toString() {
		return "Serie [titulo=" + titulo + ", genero=" + genero + ", temporadas=" + temporadas + ", prestado="
				+ prestado + "]";
	}

}
