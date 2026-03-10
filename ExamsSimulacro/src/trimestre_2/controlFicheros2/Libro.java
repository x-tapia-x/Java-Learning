package trimestre_2.controlFicheros2;

public class Libro {
	private String titulo, autor;
	private double precio;

	public Libro(String titulo, String autor, double precio) {
		super();
		this.titulo = titulo;
		this.autor = autor;
		this.precio = precio;
	}

	public String getTitulo() {
		return titulo;
	}

	public String getAutor() {
		return autor;
	}

	public double getPrecio() {
		return precio;
	}
}
