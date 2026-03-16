package trimestre_2.controlFicherosColeccionesIA;

public class Libro {
	private long ISBN;
	private int añoPublicacion;
	private String titulo, autor;

	public Libro() {
	}

	public Libro(long ISBN, String titulo, String autor, int añoPublicacion) {
		this.ISBN = ISBN;
		this.añoPublicacion = añoPublicacion;
		this.titulo = titulo;
		this.autor = autor;
	}

	public long getISBN() {
		return ISBN;
	}

	public int getAñoPublicacion() {
		return añoPublicacion;
	}

	public String getTitulo() {
		return titulo;
	}

	public String getAutor() {
		return autor;
	}

	@Override
	public String toString() {
		return "Libro [ISBN=" + ISBN + ", añoPublicacion=" + añoPublicacion + ", titulo=" + titulo + ", autor=" + autor
				+ "]";
	}

}
