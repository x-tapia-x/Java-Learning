package trimestre_2.controlFicherosColeccionesIA;

public class Libro {
	private int ISBN, añoPublicacion;
	private String titulo, autor;

	public Libro() {
	}

	public Libro(int ISBN, String titulo, String autor, int añoPublicacion) {
		ISBN = ISBN;
		this.añoPublicacion = añoPublicacion;
		this.titulo = titulo;
		this.autor = autor;
	}

	public int getISBN() {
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

}
